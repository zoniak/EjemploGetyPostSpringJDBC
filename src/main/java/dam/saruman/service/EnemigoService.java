package dam.saruman.service;

import dam.saruman.entity.Enemigo;
import dam.saruman.repository.EnemigoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnemigoService {
    @Autowired
    private EnemigoRepository enemigoRepository;

    public List<Enemigo> obtenerTodos(){
        List<Enemigo> enemigos = enemigoRepository.findAll();
        if(enemigos.isEmpty()){
            System.out.println("Acho que esto ta to triste");
        }else{
            System.out.println("Jefe esto va como una maquina");
            enemigos.forEach(enemigo -> {
                System.out.println("ID: "+enemigo.getId() + " Nombre "+enemigo.getNombre()+" pais "+enemigo.getPais()+" afiliacion "+enemigo.getAfiliacion());
            });
        }
        return enemigos;
    }//Fin get

    public Enemigo guardar(Enemigo enemigo){
        return enemigoRepository.save(enemigo);
    }//fin post


}
