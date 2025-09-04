package com.example.AdmCuentaPersonal.Service;

import com.example.AdmCuentaPersonal.Entity.Pago.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagoService extends JpaRepository<Pago, Integer> {
    List<Pago> finAllPagoByMonth(String month);
}
