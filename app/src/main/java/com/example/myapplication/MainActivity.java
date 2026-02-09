// ERROR FIX 4: Make sure this package name matches your folder structure.
// If your folder is .../com/example/myapplication, this should be "package com.example.myapplication;".
package com.example.myapplication;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // ERROR FIX 2 & 3: Declare ALL the variables you will use.
    // 'etExpenseCost' was missing.
    EditText etExpenseName, etExpenseCost;
    Button btnUpdate;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ERROR FIX 1: This line will only work after you fix any errors in your XML files
        // and rebuild the project.
        setContentView(R.layout.activity_main);

        // Find views by their ID from the XML layout
        etExpenseName = findViewById(R.id.etExpenseName);
        etExpenseCost = findViewById(R.id.etExpenseCost);
        btnUpdate = findViewById(R.id.btnUpdate);

        // Correct syntax for openOrCreateDatabase method call
        db = openOrCreateDatabase("ExpensesDB", MODE_PRIVATE, null);

        // Create the table if it doesn't already exist
        db.execSQL("CREATE TABLE IF NOT EXISTS Expenses (EXPENSE TEXT, COST REAL)");

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Declare and get the text from the EditText fields
                String expenseName = etExpenseName.getText().toString();
                String expenseCostStr = etExpenseCost.getText().toString();

                // Validation to prevent saving empty data
                if (expenseName.isEmpty() || expenseCostStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // Convert cost to a number to store in the database
                    double expenseCost = Double.parseDouble(expenseCostStr);

                    // Insert data into the database
                    // Use placeholders (?) for security (SQL injection prevention)
                    String sql = "INSERT INTO Expenses (EXPENSE, COST) VALUES (?, ?)";
                    Object[] bindArgs = {expenseName, expenseCost};
                    db.execSQL(sql, bindArgs);

                    // Confirm to the user and clear fields
                    Toast.makeText(MainActivity.this, "Expense Saved", Toast.LENGTH_SHORT).show();
                    etExpenseName.setText("");
                    etExpenseCost.setText("");
                    etExpenseName.requestFocus(); // Set focus back to the first field

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Please enter a valid cost", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
