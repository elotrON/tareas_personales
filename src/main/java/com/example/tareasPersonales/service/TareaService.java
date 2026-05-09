package com.example.tareasPersonales.service;

import com.example.tareasPersonales.database.Database;
import com.example.tareasPersonales.entity.TareaPersonal;
import com.example.tareasPersonales.model.Request;
import com.example.tareasPersonales.model.Response;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class TareaService {

    Database data;

    public TareaService(Database data) {
        this.data = data;
    }

    public Response crearTarea(Request request){
        TareaPersonal tarea = new TareaPersonal();

        tarea.setTitulo(request.getTitulo());
        tarea.setContenido(request.getContenido());
        tarea.setArchivada(false);
        tarea.setFechaCreacion(LocalDate.now());

        data.save(tarea);
        return toResponse(tarea);
    }

    private Response toResponse(TareaPersonal tarea){
        Response response = new Response();

        response.setId(tarea.getId());
        response.setTitulo(tarea.getTitulo());
        response.setContenido(tarea.getContenido());
        response.setArchivada(tarea.isArchivada());
        response.setFechaCreacion(tarea.getFechaCreacion());

        return response;
    }




}
