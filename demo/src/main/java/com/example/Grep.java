package com.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Grep {
    public String ejecutarGrep(String texto, String filtro) throws IOException, InterruptedException {
         Process p = Runtime.getRuntime().exec(new String[]{"grep", filtro});
        BufferedWriter w = new BufferedWriter(new OutputStreamWriter(p.getOutputStream()));
        w.write(texto);
        w.flush();
        w.close();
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
