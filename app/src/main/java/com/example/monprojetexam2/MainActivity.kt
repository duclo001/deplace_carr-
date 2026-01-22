package com.example.monprojetexam2

import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import android.widget.TextView
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    var carreRougeTouche = false
    var carreBleuTouche = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val ecran : ConstraintLayout = findViewById(R.id.main)

        ecran.setOnTouchListener { view, motionEvent ->

            afficherInfo(motionEvent)

            return@setOnTouchListener true
        }
    }

    private fun afficherInfo(motionEvent: MotionEvent) {
        val affiche : TextView = findViewById(R.id.id_affiche)
        val carreRouge: View = findViewById(R.id.id_carreRouge)
        val carreBleu: View = findViewById(R.id.id_carreBleu)

        val xTouch = motionEvent.x
        val yTouch = motionEvent.y
        var str = ""

        when(motionEvent.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                if(siToucheSurCarre(carreRouge, xTouch, yTouch)){
                    this.carreRougeTouche = true
                } else if(siToucheSurCarre(carreBleu, xTouch, yTouch)){
                    this.carreBleuTouche = true
                }
                str += "Action : DOWN, "
            }
            MotionEvent.ACTION_MOVE -> {
                if (this.carreRougeTouche)
                    bougerCarre(carreRouge, xTouch, yTouch)
                if(this.carreBleuTouche)
                    bougerCarre(carreBleu, xTouch, yTouch)
                str += "Action: MOVE, "
            }
            MotionEvent.ACTION_UP -> {
                this.carreRougeTouche = false
                this.carreBleuTouche = false
                str += "Action: UP"
            }
            else -> str += "???"
        }
        str += "Action : DOWN, X: $xTouch, Y: $yTouch"
        affiche.text = str
    }

    private fun siToucheSurCarre(carre: View, xTouch: Float, yTouch: Float): Boolean {
        return (xTouch >= carre.x && xTouch <= carre.x + carre.width
                && yTouch >=carre.y && yTouch <= carre.y + carre.height)
    }

    private fun bougerCarre(carre: View, xTouch: Float, yTouch: Float) {
        carre.x = xTouch - carre.width/ 2
        carre.y = yTouch - carre.height/ 2
    }
}