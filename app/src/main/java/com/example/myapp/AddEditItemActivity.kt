package com.example.myapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddEditItemActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private var itemId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_item)

        val editTextName = findViewById<EditText>(R.id.editTextName)
        val btnSave = findViewById<Button>(R.id.btnSave)

        db = DatabaseHelper(this)

        itemId = intent.getIntExtra("id", -1)
        val itemName = intent.getStringExtra("name")
        if (itemId != -1 && itemName != null) {
            editTextName.setText(itemName)
            btnSave.text = "Modifier"
        }

        btnSave.setOnClickListener {
            val name = editTextName.text.toString().trim()
            if (name.isNotEmpty()) {
                if (itemId != -1) {
                    db.updateItem(itemId, name)
                } else {
                    db.addItem(name)
                }
                finish()
            } else {
                editTextName.error = "Veuillez entrer un nom"
            }
        }
    }
}
