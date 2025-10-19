package com.example;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        String ruta="/home/usuario";
        Ls ls = new Ls();
        Grep grep = new Grep();
        String salidaLS = ls.ejecutarLs(ruta);
        String salidaGrep = grep.ejecutarGrep(salidaLS,"a");
        System.out.println(salidaGrep);
    }
}
