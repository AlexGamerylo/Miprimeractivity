package com.example.miprimeractivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.provider.BaseColumns;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.miprimeractivity.conexiondb.DynamicTable;
import com.example.miprimeractivity.conexiondb.FeedReaderContract;
import com.example.miprimeractivity.conexiondb.FeedReaderDbHelper;

import java.util.ArrayList;

/** Pantalla que muestra en una tabla todas las personas guardadas. */
public class ATlistaso extends AppCompatActivity {
    private final String[] cabecera = {"Id", "Nombre", "Apellido"};
    private final ArrayList<String[]> datos = new ArrayList<>();
    private FeedReaderDbHelper dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atlistaso);
        dbHelper = new FeedReaderDbHelper(this);
        TableLayout tblistado = findViewById(R.id.tblistado);
        TextView txtvacio = findViewById(R.id.txtvacio);
        TraerDatos();
        if (datos.isEmpty()) {
            txtvacio.setVisibility(View.VISIBLE);
        } else {
            DynamicTable creaTabla = new DynamicTable(tblistado, this);
            creaTabla.setCabecera(cabecera);
            creaTabla.setDatos(datos);
            creaTabla.crearCabecera();
            creaTabla.crearFilas();
        }
    }
    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
    /** Lee todas las filas de la tabla, ordenadas por apellido, y las guarda en "datos". */
    private void TraerDatos() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String[] projection = {
                BaseColumns._ID,
                FeedReaderContract.FeedEntry.column1,
                FeedReaderContract.FeedEntry.column2
        };
        String sortOrder = FeedReaderContract.FeedEntry.column2 + " ASC";
        try (Cursor cursor = db.query(
                FeedReaderContract.FeedEntry.nameTable, // tabla
                projection,                             // columnas a devolver
                null,                                   // sin WHERE: todas las filas
                null,                                   // sin argumentos del WHERE
                null,                                   // sin GROUP BY
                null,                                   // sin HAVING
                sortOrder                               // ORDER BY apellido ASC
        )) {
            while (cursor.moveToNext()) {
                String[] fila = new String[3];
                fila[0] = String.valueOf(cursor.getLong(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry._ID)));
                fila[1] = cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column1));
                fila[2] = cursor.getString(
                        cursor.getColumnIndexOrThrow(FeedReaderContract.FeedEntry.column2));
                datos.add(fila);
            }
        }
    }
    /** Vuelve a la pantalla principal (botón Regresar). */
    public void Regresar(View vista){finish();}
}
