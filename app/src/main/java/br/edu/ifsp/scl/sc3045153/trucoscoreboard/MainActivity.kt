package br.edu.ifsp.scl.sc3045153.trucoscoreboard

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.sc3045153.trucoscoreboard.databinding.ActivityMainBinding
import kotlin.Unit


class MainActivity : AppCompatActivity() {
    private val amb: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val scoreToWin = 12
    private var teamAPoints = 0
    private var teamBPoints = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(amb.root)

        with(amb) {
            val actionsA = ButtonsActions(
                teamALayout,
                teamAPoints,
                scoreToWin,
                this@MainActivity,
                "NÓS",
                teamBLayout)

            teamALayout.addPointBtn.setOnClickListener {
                actionsA.addOnePoint()
            }

            teamALayout.addTrucoBtn.setOnClickListener {
                actionsA.addTrucoPoint()
            }
            val actionsB = ButtonsActions(
                teamBLayout,
                teamBPoints,
                scoreToWin,
                this@MainActivity,
                "ELES",
                teamALayout
            )

            teamBLayout.addPointBtn.setOnClickListener {
                actionsB.addOnePoint()
            }

            teamBLayout.addTrucoBtn.setOnClickListener {
                actionsB.addTrucoPoint()
            }

            resetBtn.setOnClickListener {
                actionsA.reset()
                actionsB.reset()
            }
        }
    }
}