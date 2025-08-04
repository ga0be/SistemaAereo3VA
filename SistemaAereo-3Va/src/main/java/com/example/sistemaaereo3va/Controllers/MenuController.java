package com.example.sistemaaereo3va.Controllers;

import com.example.sistemaaereo3va.Negocio.ClassesBasicas.Passageiro;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MenuController {


    private Passageiro cadastro;


    public Passageiro getCadastro(){
        return cadastro;
    }

    public void setCadastro(Passageiro cadastro){
        this.cadastro = cadastro;
    }



    @FXML
    public void vooClicked() {
        SceneManager sceneManager = SceneManager.getInstance();
        sceneManager.changeScreen("TelaCadastroVoo.fxml",
                "Cadsastrar voo");
    }

    @FXML
    public void passageiroClicked() {
        SceneManager sceneManager = SceneManager.getInstance();
        sceneManager.changeScreen("TelaCadastroPassageiro.fml",
                "Cadastro de passageiros");
    }

    @FXML
    public void passagemClicked() {
        SceneManager sceneManager = SceneManager.getInstance();
        sceneManager.changeScreen("TelaComprarPassagem.fxml",
                "Comprar passagem");
    }

    @FXML
    public void listClicked() {
        SceneManager sceneManager = SceneManager.getInstance();
        sceneManager.changeScreen("TelaReservas.fxml",
                "Visualização de reservas");
    }


    @FXML
    public void sair() {
        this.setCadastro(null);
      System.exit(0);
    }


}
