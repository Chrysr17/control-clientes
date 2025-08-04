package com.example.cliente.service.impl;

import com.example.cliente.entity.Pago;
import com.example.cliente.repository.PagoRepository;
import com.example.cliente.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoServiceImpl implements PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Override
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    @Override
    public List<Pago> listarPagosPorCliente(Long clienteId) {
        return pagoRepository.findByClienteId(clienteId);
    }

    @Override
    public Pago guardarPago(Pago pago) {
        return pagoRepository.save(pago);
    }

    @Override
    public void eliminarPago(Long id) {
        pagoRepository.deleteById(id);
    }
}
