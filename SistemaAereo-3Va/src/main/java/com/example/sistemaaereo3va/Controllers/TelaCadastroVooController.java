package com.example.sistemaaereo3va.Controllers;

import com.example.sistemaaereo3va.Negocio.Fachada;

public class TelaCadastroVooController {

    @FXML ChoiceBox<Cidade> chBoxOrigem;
    @FXML ChoiceBox<Cidade> chBoxDestino;

    @FXML DatePicker dtPickerOrigem;
    @FXML DatePicker dtPickerDestino;

    @FXML TextField txtHoraOrigem;
    @FXML TextField txtHoraDestino;
    @FXML TextField txtNumAssentos;

    @FXML TextField txtMinutoOrigem;
    @FXML TextField txtMinutoDestino;

    @FXML ChoiceBox<GmtZoneId> chBoxGmtOrigem;
    @FXML ChoiceBox<GmtZoneId> chBoxGmtDestino;

    @FXML Button btnCancelarSalvarVoo;
    @FXML Button btnSalvarVoo;

    @FXML
    public void initialize() {
        this.chBoxOrigem.getItems().addAll(Cidade.values());
        this.chBoxDestino.getItems().addAll(Cidade.values());

        this.chBoxGmtOrigem.getItems().addAll(GmtZoneId.values());
        this.chBoxGmtDestino.getItems().addAll(GmtZoneId.values());
    }

    @FXML
    public void btnCancelarClicked(ActionEvent event) {
        ((Stage) this.btnCancelarSalvarVoo.getScene().getWindow()).close();
        this.limparCampos();
    }

    @FXML
    public void btnSalvarClicked(ActionEvent event) throws ElementoJaExisteException {
        if (!this.validarCampos()) {
            Alert a = new Alert(AlertType.ERROR);
            a.setHeaderText("");
            a.setTitle("Erro");
            a.setContentText("Formul�rio apresenta campos inv�lidos");
            a.show();
            return;
        }
        Voo v = new Voo(Integer.parseInt(this.txtNumAssentos.getText()));
        v.setOrigem(this.chBoxOrigem.getValue());
        v.setDestino(this.chBoxDestino.getValue());
        v.setHorarioSaida(
                ZonedDateTime.of(this.dtPickerOrigem.getValue(),
                        LocalTime.of(Integer.parseInt(this.txtHoraOrigem.getText()), Integer.parseInt(this.txtMinutoOrigem.getText())),
                        ZoneId.of(this.chBoxGmtOrigem.getValue().toString())));

        v.setHorarioEstimadoChegada(
                ZonedDateTime.of(this.dtPickerDestino.getValue(),
                        LocalTime.of(Integer.parseInt(this.txtHoraDestino.getText()), Integer.parseInt(this.txtMinutoDestino.getText())),
                        ZoneId.of(this.chBoxGmtDestino.getValue().toString())));
        Fachada.getInstance().inserir(v);
        ((Stage) this.btnCancelarSalvarVoo.getScene().getWindow()).close();
        this.limparCampos();

        ScreenManager.getInstance().getMainScreenController().updateListaVoos();
    }

    private boolean validarCampos() {
        // TODO Escrever c�digo de valida��o para inser��o de novos voos verificando se todos os campos do formul�rio s�o v�lidos
        // 1 - nenhum campo pode estar em branco
        // 2 - valores n�mericos n�o podem conter texto
        // 3 - os campos de hora n�o podem conter valores diferentes de 0 - 23 para hora e 0 - 59 para minutos
        // 4 - a data e hora de chegada n�o pode ser anterior � data/hora de sa�da
        // 5 - o m�todo deve retornar true se o formul�rio estiver v�lido
        return false;
    }

    public void limparCampos() {
        this.chBoxOrigem.getSelectionModel().clearSelection();
        this.chBoxDestino.getSelectionModel().clearSelection();
        this.chBoxGmtOrigem.getSelectionModel().clearSelection();
        this.chBoxGmtDestino.getSelectionModel().clearSelection();

        this.txtHoraOrigem.setText("");
        this.txtMinutoOrigem.setText("");
        this.txtHoraDestino.setText("");
        this.txtMinutoDestino.setText("");

        this.dtPickerOrigem.setValue(null);
        this.dtPickerDestino.setValue(null);

        this.txtNumAssentos.setText("");
    }
}
}
