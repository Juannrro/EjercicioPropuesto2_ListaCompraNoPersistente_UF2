package com.example.ejerciciopropuesto2_listacompranopersistente_uf2;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    protected TextView text1;
    protected EditText box1;
    protected Button button1;
    protected ListView list1;
    protected String content;
    protected CheckBox cbox1;
    protected ArrayList<String> buyList = new ArrayList<String>();
    protected ArrayAdapter<String> adapter;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        text1 = (TextView) findViewById(R.id.text1_main);
        box1 = (EditText) findViewById(R.id.box1_main);
        button1 = (Button) findViewById(R.id.button1_main);
        list1 = (ListView) findViewById(R.id.list1_main);
        cbox1 =(CheckBox)findViewById(R.id.cBox1_main);

        //BOTON PARA BLOQUEAR EL BOTON PARA AÑADIR MAS COSAS A LA LISTA
        cbox1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(cbox1.isChecked()){
                    button1.setEnabled(false);
                    Toast.makeText(MainActivity.this, "Lista BLOQUEADA.", Toast.LENGTH_SHORT).show();
                }
                else{
                    button1.setEnabled(true);
                }

            }
        });

        adapter = new ArrayAdapter<String>(MainActivity.this, android.R.layout.simple_list_item_1, buyList);
        list1.setAdapter(adapter);

        //AL PULSAR EL BOTON, COMPRUEBA QUE HAYA TEXTO
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                content = box1.getText().toString();
                if(content.isEmpty()){
                    Toast.makeText(MainActivity.this, "Error: No has escrito nada", Toast.LENGTH_SHORT).show();
                }
                else{
                    buyList.add(content);
                    box1.setText("");
                    adapter.notifyDataSetChanged();
                    Toast.makeText(MainActivity.this, "Se ha añadido a la lista: " + content, Toast.LENGTH_SHORT).show();
                }
            }
        });

        //PULSAR SOBRE UN ELEMENTO DE LA LISTA DURANTE UN RATO PARA ELIMINAR
        // Y CONFIRMACION DE SI QUIERE ELIMINAR UN ELEMENTO
        list1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                // Use the Builder class for convenient dialog construction.
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setMessage("¿¿Desea eliminar el elemento??")
                        .setPositiveButton("Si", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                //Cogemos el contenido de item en la posicion y lo convertimos en String
                                content = parent.getItemAtPosition(position).toString();
                                Toast.makeText(MainActivity.this, "Borrado de la lista de la compra: " + content, Toast.LENGTH_SHORT).show();

                                buyList.remove(position);
                                adapter.notifyDataSetChanged();

                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                            }
                        });
                // Create the AlertDialog object and return it.
                builder.create();
                builder.show();

                return true;
            }
        });

    }
}