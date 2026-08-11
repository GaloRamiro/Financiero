package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {
    private int ultimoCodigo;

    // Constructor vacío que inicializa ultimoCodigo en 1000
    public Banco() {
        this.ultimoCodigo = 1000;
    }

    // Getters y Setters
    public int getUltimoCodigo() {
        return ultimoCodigo;
    }

    public void setUltimoCodigo(int ultimoCodigo) {
        this.ultimoCodigo = ultimoCodigo;
    }

    // Método para crear cuenta de tipo Ahorros ("A") con código único
    public Cuenta crearCuenta(Cliente cliente) {
        String codigoStr = ultimoCodigo + "";
        ultimoCodigo++;
        
        Cuenta cuenta = new Cuenta(codigoStr);
        cuenta.setTipo("A");
        cuenta.setPropietario(cliente);
        
        return cuenta;
    }

    // Método para depositar dinero (monto debe ser mayor a 0)
    public boolean depositar(double monto, Cuenta cuenta) {
        if (monto > 0) {
            cuenta.setSaldoActual(cuenta.getSaldoActual() + monto);
            return true;
        }
        return false;
    }

    // Método para retirar dinero (monto > 0 y no debe superar el saldo disponible)
    public boolean retirar(double monto, Cuenta cuenta) {
        if (monto > 0 && cuenta.getSaldoActual() >= monto) {
            cuenta.setSaldoActual(cuenta.getSaldoActual() - monto);
            return true;
        }
        return false;
    }

    // Método para transferir dinero entre cuentas
    public boolean transferir(Cuenta origen, Cuenta destino, double monto) {
        if (origen != null && destino != null && monto > 0) {
            if (origen.getSaldoActual() >= monto) {
                origen.setSaldoActual(origen.getSaldoActual() - monto);
                destino.setSaldoActual(destino.getSaldoActual() + monto);
                return true;
            }
        }
        return false;
    }
}