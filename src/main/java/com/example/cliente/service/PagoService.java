package com.example.cliente.service;

import com.example.cliente.entity.Pago;

import java.util.List;

public interface PagoService {
    public List<Pago> listarPagos();
    public List<Pago> listarPagosPorCliente(Long clienteId);
    public Pago guardarPago(Pago pago);
    public void eliminarPago(Long id);
}
