package unlar.edu.ar.final_prog3.service;

import org.springframework.stereotype.Service;
import unlar.edu.ar.final_prog3.dto.DevolucionRequestDTO;
import unlar.edu.ar.final_prog3.dto.MaterialResponseDTO;
import unlar.edu.ar.final_prog3.dto.PrestamoRequestDTO;
import unlar.edu.ar.final_prog3.model.*;
import unlar.edu.ar.final_prog3.repository.MaterialRepository;
import unlar.edu.ar.final_prog3.strategy.MultaStrategy;

import java.util.*;

@Service
public class PrestamoService {

    private final MaterialRepository materialRepository;
    private final Map<String, MultaStrategy> estrategiasMulta;

    public PrestamoService(MaterialRepository materialRepository, Map<String, MultaStrategy> estrategiasMulta) {
        this.materialRepository = materialRepository;
        this.estrategiasMulta = estrategiasMulta;
    }

    public String prestarMaterial(PrestamoRequestDTO request) {
        Socio socio = materialRepository.buscarSocioPorId(request.getIdSocio());
        if (socio == null) {
            throw new IllegalArgumentException("Socio no encontrado con ID: " + request.getIdSocio());
        }

        Material material = materialRepository.buscarMaterialPorCodigo(request.getCodigoMaterial());
        if (material == null) {
            throw new IllegalArgumentException("Material no encontrado: " + request.getCodigoMaterial());
        }

        if (!material.isDisponible()) {
            throw new IllegalStateException("El material no está disponible para préstamo.");
        }

        material.setDisponible(false);
        materialRepository.registrarPrestamo(material.getCodigo(), socio.getId());
        return "Préstamo realizado correctamente";
    }

    public String devolverMaterial(DevolucionRequestDTO request) {
        Material material = materialRepository.buscarMaterialPorCodigo(request.getCodigoMaterial());
        if (material == null) {
            throw new IllegalArgumentException("Material no encontrado: " + request.getCodigoMaterial());
        }

        if (material.isDisponible()) {
            throw new IllegalStateException("El material ya se encuentra disponible (no estaba prestado).");
        }

        if (request.getDiasAtraso() < 0) {
            throw new IllegalArgumentException("Los días de atraso no pueden ser negativos.");
        }

        Integer idSocio = materialRepository.obtenerSocioDePrestamo(material.getCodigo());
        Socio socio = (idSocio != null) ? materialRepository.buscarSocioPorId(idSocio) : new SocioRegular(0, "Invitado");

        String tipo = (request.getTipoMulta() != null) ? request.getTipoMulta().toUpperCase() : "NORMAL";
        MultaStrategy estrategia = estrategiasMulta.get(tipo);
        if (estrategia == null) {
            throw new IllegalArgumentException("Tipo de multa inválido: " + request.getTipoMulta());
        }

        double multaBase = (request.getDiasAtraso() > 0) ? estrategia.calcular(request.getDiasAtraso()) : 0.0;
        double multaFinal = socio.aplicarBeneficio(multaBase);

        material.setDisponible(true);
        materialRepository.eliminarPrestamo(material.getCodigo());

        return "Multa final: $" + multaFinal;
    }

    public List<MaterialResponseDTO> listarDisponibles() {
        List<MaterialResponseDTO> disponibles = new ArrayList<>();
        for (Material m : materialRepository.obtenerTodosMateriales()) {
            if (m.isDisponible()) {
                if (m instanceof Libro libro) {
                    disponibles.add(new MaterialResponseDTO(
                            libro.getCodigo(), libro.getTitulo(), libro.isDisponible(), libro.getAutor(), null));
                } else if (m instanceof Revista revista) {
                    disponibles.add(new MaterialResponseDTO(
                            revista.getCodigo(), revista.getTitulo(), revista.isDisponible(), null, revista.getNumeroEdicion()));
                }
            }
        }
        return disponibles;
    }

    public Set<String> depurarDuplicados(List<String> dnis) {
        if (dnis == null) {
            return new HashSet<>();
        }
        // HashSet elimina duplicados en una sola pasada O(n)
        return new HashSet<>(dnis);
    }
}