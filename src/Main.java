import java.time.LocalDate;

import dominio.Bootcamp;
import dominio.Curso;
import dominio.Dev;
import dominio.Mentoria;

public class Main {
  public static void main(String[] args) {

    Curso curso1 = new Curso();
    curso1.setTitulo("curso Java");
    curso1.setDescricao("descricao curso Java");
    curso1.setCargaHoraria(71);

    Curso curso2 = new Curso();
    curso2.setTitulo("curso Js");
    curso2.setDescricao("descricao curso Js");
    curso2.setCargaHoraria(68);

    Mentoria mentoria = new Mentoria();
    mentoria.setTitulo("mentoria de Java");
    mentoria.setDescricao("descricao mentoria Java");
    mentoria.setData(LocalDate.now());

    // System.out.println(curso1);
    // System.out.println(curso2);
    // System.out.println(mentoria);

    Bootcamp bootcamp1 = new Bootcamp();
    bootcamp1.setNome("Bootcamp Java Developer");
    bootcamp1.setDescricao("Descricao Bootcamp Java Developer");
    bootcamp1.getConteudos().add(curso1);
    bootcamp1.getConteudos().add(mentoria);

    Bootcamp bootcamp2 = new Bootcamp();
    bootcamp2.setNome("Bootcamp Java Developer");
    bootcamp2.setDescricao("Descricao Bootcamp Java Developer");
    bootcamp2.getConteudos().add(curso2);
    bootcamp2.getConteudos().add(mentoria);

    Dev devAriel = new Dev();
    devAriel.setNome("Ariel");
    devAriel.inscreverBootcamp(bootcamp1);
    System.out.println(devAriel.getNome() + " - Conteudos Incritos: " + devAriel.getConteudosInscritos());

    devAriel.progredir();
    System.out.println("-");
    System.out.println("Conteudos Incritos: " + devAriel.getConteudosInscritos());
    System.out.println("Conteudos Concluidos: " + devAriel.getConteudosConcluidos());
    System.out.println("XP: " + devAriel.calcularTotalXp());

    System.out.println("=========================");

    Dev devVitoria = new Dev();
    devVitoria.setNome("Vitoria");
    devVitoria.inscreverBootcamp(bootcamp2);
    System.out.println(devVitoria.getNome() + " - Conteudos Incritos: " + devVitoria.getConteudosInscritos());

    devVitoria.progredir();
    System.out.println("-");
    System.out.println("Conteudos Incritos: " + devVitoria.getConteudosInscritos());
    System.out.println("Conteudos Concluidos: " + devVitoria.getConteudosConcluidos());
    System.out.println("XP: " + devVitoria.calcularTotalXp());

  }
}
