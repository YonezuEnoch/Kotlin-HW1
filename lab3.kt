package com.example.lab3

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    companion object {
        private const val SCISSORS = 0
        private const val ROCK = 1
        private const val PAPER = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // ✅ 安全設定邊界間距
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ✅ 初始化 UI 元件
        val nameInput = findViewById<EditText>(R.id.edName)
        val resultText = findViewById<TextView>(R.id.tvText)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val playButton = findViewById<Button>(R.id.btnMora)
        val nameView = findViewById<TextView>(R.id.tvName)
        val winnerView = findViewById<TextView>(R.id.tvWinner)
        val myMoraView = findViewById<TextView>(R.id.tvMyMora)
        val cpuMoraView = findViewById<TextView>(R.id.tvTargetMora)

        // ✅ 點擊事件邏輯
        playButton.setOnClickListener {
            val playerName = nameInput.text.toString().trim()

            if (playerName.isEmpty()) {
                resultText.text = "請輸入玩家姓名"
                return@setOnClickListener
            }

            val myMora = getSelectedMora(radioGroup.checkedRadioButtonId)
            val cpuMora = (SCISSORS..PAPER).random()

            // 顯示出拳結果
            nameView.text = "名字\n$playerName"
            myMoraView.text = "我方出拳\n${getMoraName(myMora)}"
            cpuMoraView.text = "電腦出拳\n${getMoraName(cpuMora)}"

            // 顯示勝負結果
            val (winner, message) = getResult(playerName, myMora, cpuMora)
            winnerView.text = "勝利者\n$winner"
            resultText.text = message
        }
    }

    /** 根據按鈕 ID 回傳對應出拳 */
    private fun getSelectedMora(id: Int): Int = when (id) {
        R.id.btnScissor -> SCISSORS
        R.id.btnStone -> ROCK
        else -> PAPER
    }

    /** 傳回剪刀、石頭、布的中文名稱 */
    private fun getMoraName(mora: Int): String = when (mora) {
        SCISSORS -> "剪刀"
        ROCK -> "石頭"
        else -> "布"
    }

    /** 根據玩家與電腦的出拳結果，回傳勝利者與訊息 */
    private fun getResult(playerName: String, myMora: Int, cpuMora: Int): Pair<String, String> {
        return when {
            myMora == cpuMora ->
                "平手" to "平局，請再試一次！"

            (myMora == SCISSORS && cpuMora == PAPER) ||
            (myMora == ROCK && cpuMora == SCISSORS) ||
            (myMora == PAPER && cpuMora == ROCK) ->
                playerName to "恭喜你獲勝了！！！"

            else ->
                "電腦" to "可惜，電腦獲勝了！"
        }
    }
}
