package Sessoin11.Bai1Hopital;

import Sessoin11.Bai1Hopital.dao.PatientDAO;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== DANH SÁCH BỆNH NHÂN ===");

        PatientDAO dao = new PatientDAO();
        dao.getPatients();
    }
}