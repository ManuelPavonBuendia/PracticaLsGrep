<!--Enlace Repositorio:https://github.com/ManuelPavonBuendia/PracticaLsGrep.git-->

# Ejercicio Proceso LS y GREP

El programa ejecuta primero un ls sobre una ruta del sístema, recoge la salida y posteriormente aplica un filtrado para obtener únicamente las líneas que contienen la letra a.

Para ello, se han creado dos clases principales:

- **Ls.java**: que se encarga de ejecutar el comando ls y devolver su salida en forma de texto.

- **Grep.java**: que recibe ese texto y aplica un filtrado equivalente al comando grep, devolviendo únicamente las líneas que contienen el patrón indicado (en este caso, la letra a).

- **Main**: Llama a EjecutorLS, obtiene el resultado, lo pasa a EjecutorGREP, y finalmente muestra por pantalla las coincidencias filtradas.

## 1.Ls.java
```java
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
```
Dentro de la clase Ls.java, tenemos el método `èjecutarLs()`, al que se la pasado la ruta donde vamos hacer ls, el metodo empieza ejecutando el procesos ls con la ruta, una vez ejecutamos, leemos la salida del proceso con un bufferedReader y con StringBuilder vamos almacenando la salida del proceso para después devolver la salida como un String.

## 2.Grep.java
```java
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
```
La clase Grep contiene el método `ejecutarGrep()`, este método recibe del main la salida del proceso Ls y recibe tambien por lo que vamos a filtrar que en este caso sea por la letra "a", el metodo ejecuta el proceso, donde nosotros al principio le esribiremos la salida del ls con BufferedWriter, una vez hecho sacaremos la salida del proceso con BufferedReader y con StringBuilder vamos almacenando la salida para devolverla como un String.

## 3.Main
```java
public static void main(String[] args) throws IOException, InterruptedException {
        String ruta="/home/usuario";
        Ls ls = new Ls();
        Grep grep = new Grep();
        String salidaLS = ls.ejecutarLs(ruta);
        String salidaGrep = grep.ejecutarGrep(salidaLS,"a");
        System.out.println(salidaGrep);
    }
```
La clase main se encarga de coordinar el flujo del programa, primero ejecuta el método `ejecutarLs()`, al que le pasa la ruta del que hara el ls, el método le enviara la salida como String y el **Main**, le pasara la salida y por lo que vamos a filtrar al metodo `ejecutarGrep()`,  el método le devulve la salida del ls filtrada y el **Main** , la muestra por el terminal.

## TestJUnit

### `testGrepFiltraCorrectamente()`
```java
@Test
    public void testGrepFiltraCorrectamente() throws Exception {
        String entrada = "Hola\nMundo\nCasa\nPerro";
        String salida = grep.ejecutarGrep(entrada, "a");
        String esperado = "Hola\n" + //
                "Casa\n";
        assertEquals(esperado, salida);
    }
```
El test coprueba que el método `ejecutarGrep()` filtra corectamente un texto.

### `testLsDevuelveContenido()`
```java
    @Test
    public void testLsDevuelveContenido() throws Exception {
        final String ruta="/home/usuario";
        final String verificar ="Verificar salida de LS";
        final String salidanula="La salida no debería ser null";
        final String salidavacia ="La salida no debería estar vacía";
        String listado= ls.ejecutarLs(ruta);


        assertAll(verificar,
                () -> assertNotNull(listado, salidanula),
                () -> assertFalse(listado.isEmpty(), salidavacia));
    }
```
El test comprueba que el metodo ejecutarLs ejecuta correctamente el comando ls con la ruta que le pasamos, comprobando que salida no sea nula y que haya contenido en la salida.