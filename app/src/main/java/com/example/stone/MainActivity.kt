package com.example.stone

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 宣告元件變數
    private lateinit var edName: EditText
    private lateinit var tvText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnScissor: RadioButton
    private lateinit var btnStone: RadioButton
    private lateinit var btnPaper: RadioButton
    private lateinit var btnStart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 綁定元件
        initViews()

        // 設定監聽事件
        setupListeners()
    }

    /**
     * 初始化所有視圖元件
     */
    private fun initViews() {
        edName = findViewById(R.id.ed_name)
        tvText = findViewById(R.id.tv_text)
        radioGroup = findViewById(R.id.radioGroup)
        btnScissor = findViewById(R.id.btn_scissor)
        btnStone = findViewById(R.id.btn_stone)
        btnPaper = findViewById(R.id.btn_paper)
        btnStart = findViewById(R.id.btn_start)
    }

    /**
     * 設定所有監聽器
     */
    private fun setupListeners() {
        // 按鈕點擊監聽
        btnStart.setOnClickListener {
            startGame()
        }
    }

    /**
     * 開始遊戲邏輯
     */
    private fun startGame() {
        // 1. 檢查姓名是否輸入
        val playerName = edName.text.toString().trim()
        if (playerName.isEmpty()) {
            Toast.makeText(this, "請輸入姓名！", Toast.LENGTH_SHORT).show()
            return
        }

        // 2. 檢查是否選擇出拳
        val selectedId = radioGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "請選擇剪刀、石頭或布！", Toast.LENGTH_SHORT).show()
            return
        }

        // 3. 取得玩家選擇
        val player = when (selectedId) {
            R.id.btn_scissor -> "scissor"  // 剪刀
            R.id.btn_stone -> "stone"      // 石頭
            R.id.btn_paper -> "paper"      // 布
            else -> "unknown"
        }

        // 4. 電腦隨機出拳 (0:剪刀, 1:石頭, 2:布)
        val options = listOf("scissor", "stone", "paper")
        val computerChoice = options.random()

        // 5. 判斷勝負
        val result = determineWinner(player, computerChoice)

        // 6. 顯示結果
        displayResult(playerName, player, computerChoice, result)
    }

    /**
     * 判斷勝負
     * @param player 玩家選擇 (0:剪刀, 1:石頭, 2:布)
     * @param computer 電腦選擇 (0:剪刀, 1:石頭, 2:布)
     * @return 0:平手, 1:玩家勝, 2:電腦勝
     */

    private fun determineWinner(player: String, computer: String): String {
        return when {
            player == computer -> "both"  // 平手
            (player == "scissor" && computer == "paper") ||   // 剪刀贏布
                    (player == "stone" && computer == "scissor") ||   // 石頭贏剪刀
                    (player == "paper" && computer == "stone") -> "player"  // 布贏石頭
            else -> "computer"  // 其他情況為電腦勝
        }
    }



    /**
     * 顯示遊戲結果
     */
    private fun displayResult(playerName: String, player: String, computerChoice: String, result: String) {
        // 將數字轉換為文字
        val choiceToText = { choice: String ->
            when (choice) {
                "scissor" -> "剪刀"
                "stone" -> "石頭"
                "paper" -> "布"
                else -> "未知"
            }
        }


        val playerChoiceText = choiceToText(player)
        val computerChoiceText = choiceToText(computerChoice)

        // 組合結果文字
        val resultText = when (result) {
            "both" -> "平手！再來一局吧！"
            "player" -> "恭喜 $playerName 獲勝！"
            "computer" -> "電腦獲勝！再接再厲！"
            else -> "結果發生錯誤，請再試一次。"
        }


        // 完整顯示文字
        val fullText = """
            玩家：$playerName
            $playerName 出：$playerChoiceText
            電腦出：$computerChoiceText
            
            結果：$resultText
        """.trimIndent()

        tvText.text = fullText
    }
}