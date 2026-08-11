package com.krakedev.financiero.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBancoJUnit {

    @Test
    public void testCrearCuentaYDepositar() {
        Banco banco = new Banco();
        Cliente cliente = new Cliente("1722965892", "Galo", "Cisneros");
        
        Cuenta cuenta = banco.crearCuenta(cliente);
        banco.depositar(500.0, cuenta);
        
        assertEquals("1000", cuenta.getId());
        assertEquals(500.0, cuenta.getSaldoActual(), 0.0001);
    }

    @Test
    public void testTransferencia() {
        Banco banco = new Banco();
        Cliente c1 = new Cliente("1722965892", "Galo", "Cisneros");
        Cliente c2 = new Cliente("1733333333", "Mario", "Perez");
        
        Cuenta origen = banco.crearCuenta(c1);
        Cuenta destino = banco.crearCuenta(c2);
        
        banco.depositar(500.0, origen);
        boolean resultado = banco.transferir(origen, destino, 200.0);
        
        assertTrue(resultado);
        assertEquals(300.0, origen.getSaldoActual(), 0.0001);
        assertEquals(200.0, destino.getSaldoActual(), 0.0001);
    }
}