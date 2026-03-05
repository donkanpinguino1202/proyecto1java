package Modelo;

import java.util.HashMap;
import java.util.Collection;
import Entidades.Estudiante;

public class Datos {

    private HashMap<String, Estudiante> mapa;

    public Datos() {
        mapa = new HashMap<>();
    }

    public boolean registrar(Estudiante e){
        if(mapa.containsKey(e.getDocumento())){
            return false;
        }
        mapa.put(e.getDocumento(), e);
        return true;
    }

    public Collection<Estudiante> getLista(){
        return mapa.values();
    }

    public Estudiante buscar(String documento){
        return mapa.get(documento);
    }

    public boolean eliminar(String documento){
        if(mapa.containsKey(documento)){
            mapa.remove(documento);
            return true;
        }
        return false;
    }
}