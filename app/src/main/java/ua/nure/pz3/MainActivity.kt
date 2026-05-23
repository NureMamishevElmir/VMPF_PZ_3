package ua.nure.pz3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ua.nure.pz3.databinding.ActivityMainBinding

/**
 * Головний екран застосунку.
 *
 * Рівень 1, завдання 1: вивести привітання на екран за допомогою
 * текстового елемента (TextView). Привітання задається у ресурсах
 * рядків (`strings.xml`) і відображається у розмітці `activity_main.xml`.
 *
 * Додатково тут є кнопка переходу до екрана калькулятора
 * (Рівень 2, завдання 1).
 */
class MainActivity : AppCompatActivity() {

    // ViewBinding — типобезпечний доступ до елементів розмітки
    // без використання findViewById.
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // "Надуваємо" розмітку та робимо її вмістом активності.
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Привітання вже задане у TextView через атрибут android:text,
        // але продемонструємо також встановлення тексту з коду.
        binding.textGreeting.text = getString(R.string.greeting)

        // Кнопка "Вітаємо" — показує повідомлення першого додатку.
        binding.buttonWelcome.setOnClickListener {
            binding.textGreeting.text = getString(R.string.welcome_message)
        }

        // Кнопка переходу на екран калькулятора.
        binding.buttonOpenCalculator.setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }
    }
}
