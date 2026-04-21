/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modul1202557201026;

import javax.swing.JOptionPane;

/**
 *
 * @author user
 */
public class Modul1202557201026 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int data[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10},
            {4, 6, 4, 2, 8, 4, 2, 10}
        };
        System.out.println("\n===Array Awal===");
        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[a].length; b++) {
                System.out.print(data[a][b] + " ");
            }
            System.out.print("\n");
        }
        int totalSemuaElemen = 0;
        int jumlahElemen = 0;
        int totalIndeksGanjilAwal = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                totalSemuaElemen += data[i][j];
                jumlahElemen++;
                if (j % 2 != 0) {
                    totalIndeksGanjilAwal += data[i][j];
                }
            }
        }
        System.out.println("Total Semua Elemen: " + totalSemuaElemen);
        System.out.println("Jumlah Elemen: " + jumlahElemen);
        System.out.println("Rata-Rata: " + ((double) totalSemuaElemen / jumlahElemen));
        System.out.println("Total Elemen Indeks Kolom Ganjil : " + totalIndeksGanjilAwal);
        
        String cariNilai = JOptionPane.showInputDialog("Input Nilai Yang Dicari:");
        int target = Integer.parseInt(cariNilai);
        String letakIndeks = "";
        int ditemukan = 0;
        
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] == target) {
                    letakIndeks += i + "," + j + "  ";
                    ditemukan++;
                }
            }
        }
        if (ditemukan > 0) {
            JOptionPane.showMessageDialog(null, "Angka " + target + " Ditemukan Pada " + ditemukan + " Index\n\t" + letakIndeks);
            
            String inBaru = JOptionPane.showInputDialog("Input Angka Ganti " + target + ":");
            int nBaru = Integer.parseInt(inBaru);

            for (int i = 0; i < data.length; i++) {
                for (int j = 0; j < data[i].length; j++) {
                    if (data[i][j] == target) {
                        data[i][j] = nBaru;
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "ANGKA TIDAK ADA");
        }
        System.out.println("\n\n===Arrat Baru Setelah Diubah===");
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + " ");
            }
            System.out.print("\n");
        }
         int totalBaru = 0;
        int jumlahBaru = 0;
        int totalGanjilBaru = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                totalBaru += data[i][j];
                jumlahBaru++;
                if (j % 2 != 0) {
                    totalGanjilBaru += data[i][j];
                }
            }
        }
        System.out.println("Total Semua Elemen : " + totalBaru);
        System.out.println("Jumlah Elemen : " + jumlahBaru);
        System.out.println("Rata-Rata : " + ((double) totalBaru / jumlahBaru));
        System.out.println("Total Elemen Indeks Kolom Ganjil : " + totalGanjilBaru);
    }
    
}
