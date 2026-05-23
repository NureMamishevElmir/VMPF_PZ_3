package ua.nure.pz3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ua.nure.pz3.databinding.ActivityCalculatorBinding

/**
 * Екран калькулятора.
 *
 * Рівень 2, завдання 1: створити простий калькулятор, який дозволяє
 * вводити два числа та виконувати операції +, -, *, /.
 *
 * Числа вводяться у два текстові поля, операція обирається натисканням
 * відповідної кнопки, результат виводиться у нижній текстовий елемент.
 * Підтримуються дробові числа (тип Double) та обробляються типові
 * помилки: порожні поля й ділення на нуль.
 */
class CalculatorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculatorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Кожна кнопка передає у calculate() свій символ операції.
        binding.buttonAdd.setOnClickListener { calculate('+') }
        binding.buttonSubtract.setOnClickListener { calculate('-') }
        binding.buttonMultiply.setOnClickListener { calculate('*') }
        binding.buttonDivide.setOnClickListener { calculate('/') }
    }

    /**
     * Зчитує два числа з полів вводу, виконує задану операцію
     * та виводить результат або повідомлення про помилку.
     *
     * @param operation символ арифметичної операції: '+', '-', '*' або '/'.
     */
    private fun calculate(operation: Char) {
        // toDoubleOrNull() повертає null, якщо поле порожнє або містить
        // не число — так ми безпечно перевіряємо коректність вводу.
        val a = binding.editFirst.text.toString().toDoubleOrNull()
        val b = binding.editSecond.text.toString().toDoubleOrNull()

        if (a == null || b == null) {
            showResult(getString(R.string.error_empty))
            return
        }

        val result: Double = when (operation) {
            '+' -> a + b
            '-' -> a - b
            '*' -> a * b
            '/' -> {
                if (b == 0.0) {
                    showResult(getString(R.string.error_divide_zero))
                    return
                }
                a / b
            }
            else -> return
        }

        showResult(
            getString(
                R.string.result_format,
                format(a), operation.toString(), format(b), format(result)
            )
        )
    }

    /**
     * Форматує число: ціле — без дробової частини (4 замість 4.0),
     * дробове — як є.
     */
    private fun format(value: Double): String =
        if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()

    /** Виводить текст у нижній TextView результату. */
    private fun showResult(text: String) {
        binding.textResult.text = text
    }
}
