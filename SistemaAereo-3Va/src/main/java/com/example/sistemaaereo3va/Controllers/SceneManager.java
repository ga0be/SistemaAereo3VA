package com.example.sistemaaereo3va.Controllers;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static SceneManager instance;
    private static Stage stage;


    private Scene mainScene;
    private MenuController mainScreenController;
    
    private Scene addVooScene;
    private TelaCadastroVooController addVooScreenController;
    
    private Scene listaReservasScene;
    private TelaReservasController listaReservasController;
    
    private Scene addPassageirosScene;
    private TelaCadastroPassageiroController addPassageiroScreenController;
    
    private Scene comprarPassagemScene;
    private TelaComprarPassagemController comprarPassagemSceneController;

    private SceneManager(){
        this.screenLoader();
    }

    public static SceneManager getInstance(){
        if(instance == null){
            instance = new SceneManager();
        }

        return instance;
    }

    public static void setStage(Stage stage){ SceneManager.stage = stage; }

    public static Stage getStage(){ return stage; }
    
    private void screenLoader() {
        try {

            FXMLLoader fxmlLoader = null;

            fxmlLoader = new FXMLLoader(getClass().getResource("com/example/sistemaaereo3va/Menu.fxml"));
            this.mainScene = new Scene(fxmlLoader.load());
            this.mainScreenController = fxmlLoader.getController();
            
            fxmlLoader = new FXMLLoader(getClass().getResource("com/example/sistemaaereo3va/TelaCadastroVoo.fxml"));
            this.addVooScene =  new Scene(fxmlLoader.load());
            this.addVooScreenController =  fxmlLoader.getController();
            
            fxmlLoader = new FXMLLoader(getClass().getResource("/br/ufrpe/flight_system/gui/TelaReservas.fxml"));
            this.listaReservasScene =  new Scene(fxmlLoader.load());
            this.listaReservasController = fxmlLoader.getController();
            
            fxmlLoader = new FXMLLoader(getClass().getResource("com/example/sistemaaereo3va/TelaCadastroPassageiro.fxml"));
            this.addPassageirosScene =  new Scene(fxmlLoader.load());
            this.addPassageiroScreenController =  fxmlLoader.getController();
            
            fxmlLoader = new FXMLLoader(getClass().getResource("/br/ufrpe/flight_system/gui/TelaComprarPassagem.fxml"));
            this.comprarPassagemScene =  new Scene(fxmlLoader.load());
            this.comprarPassagemSceneController = fxmlLoader.getController();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Scene getMainScene() {
        return mainScene;
    }

    public MenuController getMainScreenController() {
        return mainScreenController;
    }
    
    public Scene getAddVooScene() {
        return addVooScene;
    }

    public TelaCadastroVooController getAddVooScreenController() {
        return addVooScreenController;
    }
    
    public Scene getListaReservasScene() {
        return listaReservasScene;
    }

    public Scene getAddPassageirosScene() {
        return addPassageirosScene;
    }

    public TelaCadastroPassageiroController getAddPassageiroScreenController() {
        return addPassageiroScreenController;
    }
    
    public Scene getPassagemComprada() {
        return comprarPassagemScene;
    }

    public TelaComprarPassagemController getComprarPassagemSceneController() {
        return comprarPassagemSceneController;
    }

    public Stage getPrimaryStage() {
        return stage;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.stage = primaryStage;
    }

    public void changeScreen(String fileNameFxml, String titleScreen){
        boolean max = stage.isMaximized();
        if(max){ stage.setMaximized(false); }

        switch(fileNameFxml){
            case "Menu.fxml" -> stage.setScene(this.mainScene);
            case "TelaCadastroPassageiro.fxml" -> stage.setScene(this.addPassageirosScene);
            case "TelaCadastroVoo.fxml" -> stage.setScene(this.addVooScene);
            case "TelaComprarPassagem.fxml" -> stage.setScene(this.comprarPassagemScene);
            case "TelaReservas.fxml" -> stage.setScene(this.listaReservasScene);
            default -> {
                System.out.println("Erro ao trocar de tela");
                System.exit(0);
            }
        }
        stage.setTitle(titleScreen);

        if(max){ stage.setMaximized(true);}
    }
}
