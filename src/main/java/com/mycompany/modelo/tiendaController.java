package com.mycompany.modelo;

import java.io.BufferedWriter;
import modelo.Producto;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class tiendaController {

    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, Double> colPrecio;
    @FXML
    private TableColumn<Producto, Number> colStock;
    @FXML
    private TableView<Producto> tabla;
    @FXML
    private TextField txtCantidad;
    @FXML
    private Label lblMensaje;
    @FXML
    private ListView lista;

    @FXML
    private void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("Stock"));
        ArrayList<Producto> leido = null;

        File archivo = new File("productos.dat");
        if (archivo.exists()) {
            ObjectInputStream ois = null;

            try {
                FileInputStream fis = new FileInputStream("productos.dat");
                ois = new ObjectInputStream(fis);
                leido = (ArrayList<Producto>) ois.readObject();

                tabla.getItems().setAll(leido);

            } catch (FileNotFoundException e) {
                System.out.println("Error. no se encuentra el archivo: " + e.getMessage());// no encuentra el archivo
            } catch (IOException | ClassNotFoundException e) {	 // error al leer el archivo
                System.out.println("Error al leer: " + e.getMessage());
            } finally {
                try {
                    if (ois != null) {			// solo cierro si se llegó a abrir
                        ois.close();			// libera el archivo
                    }
                } catch (IOException e) {
                    System.out.println("Error al cerrar: " + e.getMessage());// error al cerrar
                }
            }
        }
    }

    @FXML
    private void agregar() {
        if (txtCantidad.getText().isEmpty()) {
            lblMensaje.setText("Seleccione una cantidad");
        } else if (tabla.getSelectionModel().getSelectedItem() == null) {
            lblMensaje.setText("Seleccione una un item");

        } else if (Integer.parseInt(txtCantidad.getText()) < 0 || Integer.parseInt(txtCantidad.getText()) < tabla.getSelectionModel().getSelectedItem().getStock()) {
            int cant = Integer.parseInt(txtCantidad.getText());
            String nombre = tabla.getSelectionModel().getSelectedItem().getNombre();
            double precio = tabla.getSelectionModel().getSelectedItem().getPrecio();
            lista.getItems().add(nombre + "---" + cant);
            tabla.getSelectionModel().getSelectedItem().setStock(tabla.getSelectionModel().getSelectedItem().getStock() - cant);

        }
    }

    @FXML
    private void guardar() {
        ArrayList<Producto> lista = new ArrayList<>();
        for (int i = 0; i < tabla.getItems().size(); i++) {
            lista.add(tabla.getItems().get(i));
        }

        ObjectOutputStream oos = null;                      // afuera del try para poder cerrarlo en el finally
        try {
            FileOutputStream fos = new FileOutputStream("nombre.dat");  // camino al archivo (lo crea o lo pisa)
            oos = new ObjectOutputStream(fos);                          // convierte el objeto en bytes

            oos.writeObject(lista);                                  // escribe el objeto en el archivo

        } catch (IOException e) {
            // error al guardar
        } finally {
            try {
                if (oos != null) {                          // solo cierro si se llegó a abrir
                    oos.close();                            // cierra y asegura que se guardó
                }
            } catch (IOException e) {
                // error al cerrar
            }
        }

    }

    @FXML
    private void confirmar() {

        if (lista.getItems().isEmpty()) {
            lblMensaje.setText("Ingrese productos al carrito");
        } else {
            BufferedWriter bw = null;
            try {
                for (int i = 0; i < lista.getItems().size(); i++) {
                    FileWriter fw = new FileWriter("ticket.txt", true);
                    bw = new BufferedWriter(fw);

                    bw.write(nomre + "-" + cant + "-" + sub);
                    bw.newLine();
                }
                bw.write("Total a pagar $" + total);
                bw.newLine();
            } catch (IOException e) {
                lblMensaje.setText("Error al guardar");
            } finally {
                try {
                    if (bw != null) {
                        bw.close();
                    }
                } catch (IOException e) {
                    lblMensaje.setText("Error al cerrar");
                }
            }

        }
        tabla.refresh();
    }
}
