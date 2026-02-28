
package com.mycompany.examen_109326;
import com.Controlador.ControladorGenerarConstancia;
import com.InfraestructuraMock.AlumnoDatos;
import com.Modelo.ModeloGenerarConstancia;
import com.Vista.VistaGenerarConstancia;
import javax.swing.SwingUtilities;

/**
 *
 * @author Dórame
 */
public class Examen_109326 {

    public static void main(String[] args) {
     SwingUtilities.invokeLater(() -> {

        AlumnoDatos datos = new AlumnoDatos();
        ModeloGenerarConstancia modelo =
                new ModeloGenerarConstancia(datos);
        VistaGenerarConstancia vista =
                new VistaGenerarConstancia();
        ControladorGenerarConstancia controlador =
                new ControladorGenerarConstancia(modelo, vista);

        vista.setVisible(true);
    });
    
   }
}
