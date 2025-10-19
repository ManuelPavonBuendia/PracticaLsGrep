package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ls {
      public String ejecutarLs(String ruta) throws IOException, InterruptedException {
         Process p = Runtime.getRuntime().exec(new String[]{"ls", ruta});
        BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = r.readLine()) != null) {
            sb.append(line).append("\n");
        }
        r.close();
        p.waitFor();
        return sb.toString();
    }

}
