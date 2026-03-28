import javafx.application.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.collections.*;
// javac --module-path lib\javafx-sdk-22.0.1\lib --add-modules javafx.controls Main.java
// java --module-path lib\javafx-sdk-22.0.1\lib --add-modules javafx.controls Main.java
public class Main extends Application {
   /* private void grind(GridPane grid){
        grid.setStyle(
        "-fx-border-color: black;" +
        "-fx-border-width: 2;" +
        "-fx-padding: 10;");
    }*/

    private Label criarCelula(String texto){
        Label label = new Label(texto);
        label.setStyle("-fx-border-color: black; -fx-padding: 5;");
        label.setAlignment(Pos.CENTER);
        label.setMinWidth(125);

        return label;
    }

    @Override
    public void start(Stage palco){
        // Tabela IMC
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);

        Label titulo1 = criarCelula("IMC");
        titulo1.setStyle("-fx-border-color: black; -fx-padding: 5;-fx-font-weight: bold;");
        grid.add(titulo1, 0,1);

        Label titulo2 = criarCelula("Classificação");
        titulo2.setStyle("-fx-border-color: black; -fx-padding: 5;-fx-font-weight: bold;");
        grid.add(titulo2, 1,1);

        grid.add( criarCelula("Abaixo de 18.5"), 0,2);
        grid.add( criarCelula("Abaixo do peso"), 1,2);

        grid.add( criarCelula("18.5 - 24.9"), 0, 3);
        grid.add( criarCelula("Peso normal"), 1, 3);

        grid.add( criarCelula("25 - 29.9"), 0, 4);
        grid.add( criarCelula("Sobrepeso"), 1, 4);

        grid.add(criarCelula("30 ou mais"), 0, 5);
        grid.add(criarCelula("Obesidade"), 1, 5);

        grid.setHgap(0); // espaço horizontal
        grid.setVgap(0);  // espaço verticals

        // Etiqueta para os acampos de entrada
        Label etiquetaPeso = new Label("Peso (kg):");
        Label etiquetaAltura = new Label("Altura (m):");
    
        // Campos de texto para entrada de dados
        TextField campoPeso = new TextField();
        campoPeso.setPromptText("Digite seu peso em kg");
        TextField campoAltura = new TextField();
        campoAltura.setPromptText("Digite sua altura em metros");

        // Label para mostrar o resultado do IMC
        Label etiquetaResultado = new Label();

        // Botão para calcular o IMC
        Button botaoCalcular = new Button("Calcular IMC");
        botaoCalcular.setOnAction(e -> {
            try{
                double peso = Double.parseDouble(campoPeso.getText().replace(',', '.'));
                double altura = Double.parseDouble(campoAltura.getText().replace(',', '.'));
                double imc = peso / (altura * altura);
        
            etiquetaResultado.setText(String.format("Seu IMC é: %.2f", imc));
        }catch(NumberFormatException ex){
            etiquetaResultado.setText("Por favor, insira números válidos para peso e altura");
        }
    });

    // layout vertical
    VBox layout = new VBox(10,grid, etiquetaPeso, campoPeso, etiquetaAltura, campoAltura, botaoCalcular, etiquetaResultado);
    layout.setPadding(new Insets(20));
    layout.setAlignment(Pos.CENTER);

    // cena e palco
    Scene cena = new Scene(layout, 350, 400);
    palco.setTitle("Calculadora de IMC");
    palco.setScene(cena);
    palco.show();
}   
    public static void main(String[] args) {
        launch(args);
    }
}

