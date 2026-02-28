
package com.InfraestructuraMock;

import com.Interfaces.IAlumnoDatos;
import com.Modelo.AlumnoDom;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 *
 * @author Dórame
 */
public class AlumnoDatos implements IAlumnoDatos{

    private List<AlumnoDom> alumnos;

    public AlumnoDatos() {

        alumnos = new ArrayList<>();

        alumnos.add(new AlumnoDom("12345","Jessica Dorame","ISW","6to",32,8.5));
        alumnos.add(new AlumnoDom("12356","Juan Perez","ISW","6to",32,8.0));
        alumnos.add(new AlumnoDom("12378","Gerardo Martinez","LCC","4to",20,9.0));
        alumnos.add(new AlumnoDom("12390","Manuel Gradilas","ISW","7mo",41,9.5));
    }

    @Override
    public List<AlumnoDom> obtenerAlumno(String id) {

        if (id == null || id.isEmpty()) {
            return new ArrayList<>();
        }

        return alumnos.stream()
                .filter(a -> a.getId().startsWith(id))
                .collect(Collectors.toList());
    }
    
}
    

