package mx.uaemex.etl;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Cargador {
    public void cargarCuarentena(List<String> errores){
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("cuarentena.log"))){
            for (String error : errores){
                escritor.write(error);
                escritor.newLine();
            }
            System.out.println("Archivo de cuarentena generado correctamente");
        }catch (IOException e){
            System.out.println("Eror al crear el archivo " + e.getMessage());
        }
    }
}
