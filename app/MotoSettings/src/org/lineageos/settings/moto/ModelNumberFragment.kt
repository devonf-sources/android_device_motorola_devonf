/*
 * SPDX-FileCopyrightText: 2023 ArrowOS
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.moto

import android.os.Bundle
import androidx.preference.Preference
import com.android.settingslib.widget.SettingsBasePreferenceFragment

class ModelNumberFragment : SettingsBasePreferenceFragment() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.model_number_panel, rootKey)

        val context = requireContext()
        findPreference<Preference>(MotoSettingsUtils.MODEL_NUMBER_KEY)?.summary =
            MotoSettingsUtils.getModelNumberString(context)

        findPreference<Preference>(MotoSettingsUtils.CARRIER_KEY)?.summary =
            MotoSettingsUtils.getCarrierString(context)
    }
}
