/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.bibliotecajpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import models.Autor;
import models.Categoria;
import models.Credencial;
import models.Libro;
import models.Usuario;

/**
 *
 * @author daya
 */
public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BibliotecaPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Autor autor = new Autor(1,"Gabriel Garcia Marquez", "Colombiana");

            Categoria categoria1 = new Categoria(1,"Novela");
            Categoria categoria2 = new Categoria(2,"Literatura");

            Libro libro = new Libro(16,"Cien años de soledad", 1967, autor);
            libro.getCategorias().add(categoria1);
            libro.getCategorias().add(categoria2);

            Usuario usuario = new Usuario("Carla", "carla@gmail.com");
            Credencial credencial = new Credencial(1,"carla123", "12345", usuario);
            usuario.setCredencial(credencial);
            em.persist(categoria1);
            em.persist(categoria2);
            em.persist(autor);
            em.persist(libro);
            em.persist(usuario);
            em.persist(credencial);
            em.getTransaction().commit();

            System.out.println("Tablas y datos generados correctamente");

        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
    
}
