package com.example.inventarioapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.Button;
import android.database.sqlite.SQLiteDatabase;
import android.content.ContentValues;






public class MainActivity extends AppCompatActivity {

    private EditText etCodigo, etDescripcion, etPrecio;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCodigo = findViewById(R.id.etCodigo);
        etDescripcion = findViewById(R.id.etDescription);
        etPrecio = findViewById(R.id.etPrecio);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registrarArticulo();
            }
        });
    }

    private void registrarArticulo() {
        String codigo = etCodigo.getText().toString();
        String descripcion = etDescripcion.getText().toString();
        String precio = etPrecio.getText().toString();

        if (!codigo.isEmpty() && !descripcion.isEmpty() && !precio.isEmpty()){

            AdminSQLiteOpenHelper adminSQLiteOpenHelper= new AdminSQLiteOpenHelper(this,"administracion.db", null, 1);
            SQLiteDatabase baseDeDatos = adminSQLiteOpenHelper.getWritableDatabase();

            ContentValues registro = new ContentValues();
            registro.put("codigo", codigo);
            registro.put("decripcion", descripcion);
            registro.put("precio", precio);

            //INSERT INTO articculos (codigo, descripcion, precio)
            baseDeDatos.insert("articulos", null, registro);

            baseDeDatos.close();

            etCodigo.setText("");
            etDescripcion.setText("");
            etPrecio.setText("");

            Toast.makeText(this,"articulo registrado exitosamente",Toast.LENGTH_SHORT).show();
        }else {
            Toast.makeText(this,"debes llenar todos los campos",Toast.LENGTH_SHORT).show();
        }
    }
    private void buscarArticulo(){
        String codigo = etCodigo.getText().toString();

        if(!codigo.isEmpty()){
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this,"administracion.bd",null,1);
            SQLiteDatabase baseDeDatos = admin.getWritableDatabase();

            android.database.Cursor fila = baseDeDatos.rawQuery("SELECT descrption, precio FROM articulos WHERE codigo =" + codigo, null);

            if (fila.moveToFirst()){
                etDescripcion.setText(fila.getString(0));
            }else {

                Toast.makeText(this,"No existe un articulo con ese codigo", Toast.LENGTH_SHORT).show();
                etDescripcion.setText("");
                etPrecio.setText("");

            }
            baseDeDatos.close();
            fila.close();
        }else  {
            Toast.makeText(this,"debes ingresar el codigo del articulo a buscra", Toast.LENGTH_SHORT).show();

        }
    }
    private void borrarArticulo(){
        String codigo = etCodigo.getText().toString();

        if (!codigo.isEmpty()){
            AdminSQLiteOpenHelper admin =new AdminSQLiteOpenHelper(this, "administracion.db",null,1);
            SQLiteDatabase baseDeDatos = admin.getWritableDatabase();

            int cantidadBorrados = baseDeDatos.delete("articulos","codigo="+ codigo, null);

            baseDeDatos.close();

            etCodigo.setText("");
            etDescripcion.setText("");
            etPrecio.setText("");

            if (cantidadBorrados ==1){
                Toast.makeText(this,"Articulo eliminado exitosamente", Toast.LENGTH_SHORT).show();
            }else {
                Toast.makeText(this,"El articulo no exitse",Toast.LENGTH_SHORT).show();
            }
        }else {
            Toast.makeText(this, "ingrese el codigo del articulo a eliminar",Toast.LENGTH_SHORT).show();
        }
    }
    private void modificarArticulo(){
        String codigo =etCodigo.getText().toString();
        String descricpion = etCodigo.getText().toString();
        String precio = etPrecio.getText().toString();

        if (!codigo.isEmpty() && !descricpion.isEmpty() && !precio.isEmpty()){
            AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion.bd",null,1);
            SQLiteDatabase baseDeDAtos = admin.getWritableDatabase();

            ContentValues registroNuevo = new ContentValues();
            registroNuevo.put("codigo",codigo);
            registroNuevo.put("descripcion", descricpion);
            registroNuevo.put("precio", precio);
            int cantidadActualizados = baseDeDAtos.update("articulos",registroNuevo,"codigo="+ codigo,null);

            baseDeDAtos.close();

            if(cantidadActualizados == 1){
                Toast.makeText(this, "articulo actualizado correctamente", Toast.LENGTH_SHORT).show();
            }else {
                Toast.makeText(this,"no se encontro articulo para actualizar",Toast.LENGTH_SHORT).show();
            }
        }
    }
}