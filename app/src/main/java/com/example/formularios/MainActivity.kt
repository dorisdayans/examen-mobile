package com.example.formularios

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.formularios.databinding.ActivityMainBinding
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val countries = arrayOf("Argentina", "Brasil", "Costa Rica", "Colombia", "España", "Panamá", "Nicaragua")
        val  adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item,
            countries)

        binding.actvCountries.setAdapter(adapter)
        binding.actvCountries.setOnItemClickListener { /*parent, view, position, id ->*/ _, _, _, _ ->
        binding.etPlaceBirth.requestFocus() }

        binding.etDateBirth.setOnClickListener {
            val picker = MaterialDatePicker.Builder.datePicker().build()

            picker.addOnPositiveButtonClickListener { selection ->
                val dateString = SimpleDateFormat(
                    "dd/MM/yyyy",
                    Locale.getDefault()
                ).format(selection)

                binding.etDateBirth.setText(dateString)
            }

            picker.show(supportFragmentManager, "DATE_PICKER")
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                view.paddingLeft,
                bars.top,
                view.paddingRight,
                view.paddingBottom
            )
            insets
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_send){
            if (validFields()) {
                //val name: String = findViewById<TextInputEditText>(R.id.etName).text.toString().trim()
                val name = binding.etName.text.toString().trim()
                val surname = binding.etSurname.text.toString().trim()
                //Toast.makeText(this, "$name $surname", Toast.LENGTH_SHORT).show()

                val builder: AlertDialog.Builder = AlertDialog.Builder(this)
                builder.setTitle(getString(R.string.dialog_title))
                builder.setMessage("$name $surname")
                builder.setPositiveButton(getString(R.string.dialog_ok))
                { dialogInterface, i ->
                    //Toast.makeText(this, "Aceptar", Toast.LENGTH_SHORT).show()
                    with(binding){
                        etName.text?.clear()
                        etSurname.text?.clear()
                        etHeight.text?.clear()
                        etDateBirth.text?.clear()
                        actvCountries.text?.clear()
                        etPlaceBirth.text?.clear()
                        etNotes.text?.clear()
                    }
                }

                builder.setNegativeButton(getString(R.string.dialog_cancel), null)

                val dialog: AlertDialog = builder.create()
                dialog.show()
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun validFields(): Boolean {
        var isValid = true

        // Validar nombre
        if (binding.etName.text.isNullOrEmpty()) {
            binding.tilName.run {
                error = getString(R.string.error_name_required)
                requestFocus()
            }
            isValid = false
        } else {
            binding.tilName.error = null
        }

        // Validar estatura
        if (binding.etHeight.text.isNullOrEmpty()) {
            binding.tilHeight.run {
                error = getString(R.string.help_requerid)
                requestFocus()
            }
            isValid = false
        } else if (binding.etHeight.text.toString().toInt() < 50) {
            binding.tilHeight.run {
                error = getString(R.string.help_min_height_valid)
                requestFocus()
            }
            isValid = false
        } else {
            binding.tilHeight.error = null
        }
        return isValid
    }
}
