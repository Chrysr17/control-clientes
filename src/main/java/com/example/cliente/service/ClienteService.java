package com.example.cliente.service;

import com.example.cliente.entity.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    public List<Cliente> listarClientes();
    public Cliente guardarCliente(Cliente cliente);
    public Optional <Cliente> obtenerClientePorId(Long id);
    public void eliminarCliente(Long id);
    public Cliente actualizarCliente(Long id, Cliente clienteActualizado);
}
