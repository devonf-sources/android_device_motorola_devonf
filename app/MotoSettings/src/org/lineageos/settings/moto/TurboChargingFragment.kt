/*
 * SPDX-FileCopyrightText: 2016 The CyanogenMod Project
 * SPDX-FileCopyrightText: 2017-2024 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.moto

import android.os.Bundle
import android.util.Log
import androidx.preference.ListPreference
import androidx.preference.PreferenceManager
import com.android.settingslib.widget.MainSwitchPreference
import com.android.settingslib.widget.SettingsBasePreferenceFragment
import java.io.BufferedWriter
import java.io.FileWriter
import java.io.IOException

class TurboChargingFragment : SettingsBasePreferenceFragment() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.charging_panel, rootKey)

        val prefs = PreferenceManager.getDefaultSharedPreferences(requireContext())

        findPreference<MainSwitchPreference>("turbo_enable")?.setOnPreferenceChangeListener {
            _,
            newValue ->
            prefs.edit().putBoolean("turbo_enable", newValue as Boolean).apply()
            updateChargeCurrent()
            true
        }

        findPreference<ListPreference>("turbo_current")?.setOnPreferenceChangeListener {
            _,
            newValue ->
            prefs.edit().putString("turbo_current", newValue as String).apply()
            updateChargeCurrent()
            true
        }
    }

    private fun updateChargeCurrent() {
        val prefs = PreferenceManager.getDefaultSharedPreferences(requireContext())
        val turboEnabled = prefs.getBoolean("turbo_enable", false)
        Log.i(TAG, "isTurbo=$turboEnabled")
        val value =
            if (turboEnabled) {
                (prefs.getString("turbo_current", DEFAULT_TURBO_CURRENT) ?: DEFAULT_TURBO_CURRENT)
                    .also { Log.i(TAG, "currentValue=$it") }
            } else {
                DEFAULT_NORMAL_CURRENT
            }
        writeChargeCurrent(value)
    }

    private fun writeChargeCurrent(value: String) {
        try {
            value.toInt()
            BufferedWriter(FileWriter(CHARGE_CURRENT_FILE)).use { writer ->
                writer.write(value)
                Log.i(TAG, "Updated Charging current to $value")
            }
        } catch (e: NumberFormatException) {
            Log.e(TAG, "Invalid charge current value: $value", e)
        } catch (e: IOException) {
            Log.e(TAG, "Failed to update charge current", e)
        }
    }

    companion object {
        private const val TAG = "TurboChargingFragment"
        private const val CHARGE_CURRENT_FILE =
            "/sys/devices/platform/charger/power_supply/mtk-master-charger/constant_charge_current_max"
        private const val DEFAULT_NORMAL_CURRENT = "3000000"
        private const val DEFAULT_TURBO_CURRENT = "5000000"
    }
}
