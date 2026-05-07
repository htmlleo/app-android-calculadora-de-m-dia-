package com.equipe.appcalculadora

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import com.equipe.appcalculadora.databinding.FragmentCalculatorBinding
import java.util.Locale

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonCalculate.setOnClickListener { calculateAverage() }
        binding.buttonReset.setOnClickListener { resetFields() }
    }

    private fun calculateAverage() {
        val grade1Str = binding.editTextGrade1.text.toString().replace(',', '.')
        val grade2Str = binding.editTextGrade2.text.toString().replace(',', '.')
        val grade3Str = binding.editTextGrade3.text.toString().replace(',', '.')

        if (grade1Str.isEmpty() || grade2Str.isEmpty() || grade3Str.isEmpty()) {
            Snackbar.make(binding.root, getString(R.string.fill_all_grades), Snackbar.LENGTH_SHORT).show()
            return
        }

        try {
            val grade1 = grade1Str.toDouble()
            val grade2 = grade2Str.toDouble()
            val grade3 = grade3Str.toDouble()

            // Validação simples de notas (0 a 10)
            if (grade1 > 10 || grade2 > 10 || grade3 > 10) {
                Snackbar.make(binding.root, "As notas devem ser entre 0 e 10.", Snackbar.LENGTH_SHORT).show()
                return
            }

            val average = (grade1 + grade2 + grade3) / 3
            val result = when {
                average < 4 -> "Reprovado direto"
                average >= 4 && average < 6 -> "Recuperação"
                else -> "Aprovado"
            }

            val message = String.format(Locale.getDefault(), "Média: %.2f - %s", average, result)
            Snackbar.make(binding.root, message, Snackbar.LENGTH_INDEFINITE)
                .setAction("OK") {}
                .show()

        } catch (e: NumberFormatException) {
            Snackbar.make(binding.root, getString(R.string.invalid_grades), Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun resetFields() {
        binding.editTextGrade1.setText("")
        binding.editTextGrade2.setText("")
        binding.editTextGrade3.setText("")
        
        binding.editTextGrade1.requestFocus()
        
        Snackbar.make(binding.root, getString(R.string.fields_reset), Snackbar.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
