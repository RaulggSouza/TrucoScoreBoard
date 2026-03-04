package br.edu.ifsp.scl.sc3045153.trucoscoreboard

import android.content.Context
import android.graphics.Color
import android.view.View
import android.widget.Toast
import br.edu.ifsp.scl.sc3045153.trucoscoreboard.databinding.TeamLayoutBinding

class ButtonsActions(
    private val teamLayoutBinding: TeamLayoutBinding,
    private var teamPoints: Int,
    private val scoreToWin: Int,
    private val context: Context,
    private val teamName: String,
    private val otherTeamLayoutBinding: TeamLayoutBinding) {
    private val defaultTextColor = teamLayoutBinding.pointsTv.currentTextColor

    fun addOnePoint() {
        if (teamPoints < scoreToWin) {
            teamPoints++
            teamLayoutBinding.pointsTv.text = teamPoints.toString()

            handOfEleven()

            if (verifyWinner()) {
                otherTeamLayoutBinding.addTrucoBtn.visibility = View.GONE
                otherTeamLayoutBinding.addPointBtn.visibility = View.GONE
            }
        }
    }

    fun addTrucoPoint() {
        if (teamPoints < scoreToWin) {
            teamPoints += 3
            teamLayoutBinding.pointsTv.text = teamPoints.toString()

            handOfEleven()

            if (verifyWinner()) {
                otherTeamLayoutBinding.addTrucoBtn.visibility = View.GONE
                otherTeamLayoutBinding.addPointBtn.visibility = View.GONE
            }
        }
    }

    private fun handOfEleven() {
        if (teamPoints == 11) {
            Toast.makeText(
                context,
                "MÃO DE ONZE!",
                Toast.LENGTH_SHORT
            ).show()

            teamLayoutBinding.pointsTv.setTextColor(Color.RED)
            teamLayoutBinding.addTrucoBtn.visibility = View.GONE
        }
    }

    private fun verifyWinner(): Boolean {
        if (teamPoints >= scoreToWin) {
            Toast.makeText(
                context,
                "TIME $teamName GANHOU!",
                Toast.LENGTH_SHORT
            ).show()

            teamLayoutBinding.pointsTv.setTextColor(Color.GREEN)
            teamLayoutBinding.addTrucoBtn.visibility = View.GONE
            teamLayoutBinding.addPointBtn.visibility = View.GONE
            return true
        }
        return false
    }

    fun reset() {
        teamPoints = 0

        teamLayoutBinding.pointsTv.text = teamPoints.toString()

        teamLayoutBinding.addTrucoBtn.visibility = View.VISIBLE
        teamLayoutBinding.addPointBtn.visibility = View.VISIBLE

        teamLayoutBinding.pointsTv.setTextColor(defaultTextColor)
    }
}