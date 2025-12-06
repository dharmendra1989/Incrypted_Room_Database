package com.demo.myapplication.utils

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import net.sqlcipher.database.SQLiteDatabase
import java.util.UUID

object SecureDBKeyManager {

    fun getPassphrase(context: Context): ByteArray {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        val prefs = EncryptedSharedPreferences.create(
            context,
            "secure_room_key_store",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

        var key = prefs.getString("db_key", null)

        if (key == null) {
            key = UUID.randomUUID().toString()
            prefs.edit().putString("db_key", key).apply()
        }

        return SQLiteDatabase.getBytes(key.toCharArray())
    }
}
