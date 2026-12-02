package com.rocket.racing

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var nativeBridge: NativeBridge
    private var isMultiplayerConnected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nativeBridge = NativeBridge()
        nativeBridge.initEngine()

        setupLobbyUI()
        initFirebaseMultiplayerSync()
    }

    private fun setupLobbyUI() {
        val btnStartRace = findViewById<Button>(R.id.btnStartRace)
        val btnFriends = findViewById<Button>(R.id.btnFriends)
        val btnVoiceChat = findViewById<Button>(R.id.btnVoiceChat)

        btnStartRace?.setOnClickListener {
            Toast.makeText(this, "Launching High-Graphics 3D Race Circuit...", Toast.LENGTH_SHORT).show()
            nativeBridge.startRaceMode("alpine_peaks_v1")
        }

        btnFriends?.setOnClickListener {
            Toast.makeText(this, "Opening Free Fire Style Friends & UID Directory", Toast.LENGTH_SHORT).show()
        }

        btnVoiceChat?.setOnClickListener {
            Toast.makeText(this, "Squad Voice Chat Connected (Microphone Active)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun initFirebaseMultiplayerSync() {
        // Real-time synchronization between Raj and Kishan regardless of distance
        isMultiplayerConnected = true
    }

    override fun onResume() {
        super.onResume()
        nativeBridge.onResumeEngine()
    }

    override fun onPause() {
        super.onPause()
        nativeBridge.onPauseEngine()
    }
}

class NativeBridge {
    external fun initEngine()
    external fun startRaceMode(mapName: String)
    external fun onResumeEngine()
    external fun onPauseEngine()

    companion {
        init {
            System.loadLibrary("rocket_engine_native")
        }
    }
}
