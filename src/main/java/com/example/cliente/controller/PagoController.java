package com.example.cliente.controller;

import com.example.cliente.entity.Pago;
import com.example.cliente.service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @GetMapping
    public ResponseEntity<List<Pago>> listarPagos(){
        return ResponseEntity.ok(pagoService.listarPagos());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Pago>> listarPorCliente(@PathVariable Long clienteId){
        return ResponseEntity.ok(pagoService.listarPagosPorCliente(clienteId));
    }

    @PostMapping
    public ResponseEntity<Pago> guardar(@RequestBody Pago pago){
        return ResponseEntity.ok(pagoService.guardarPago(pago));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        pagoService.eliminarPago(id);
        return ResponseEntity.noContent().build();
    }

}
