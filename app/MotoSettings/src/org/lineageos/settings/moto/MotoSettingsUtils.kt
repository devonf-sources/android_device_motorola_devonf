/*
 * SPDX-FileCopyrightText: 2015 The CyanogenMod Project
 * SPDX-FileCopyrightText: 2017-2022 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.moto

import android.content.Context
import android.os.SystemProperties

object MotoSettingsUtils {
    const val MODEL_NUMBER_KEY = "model_number"
    const val MODEL_NUMBER_PROP = "ro.boot.hardware.sku"
    const val CARRIER_KEY = "carrier"
    const val CARRIER_PROP = "ro.boot.carrier"

    private fun getStringProperty(context: Context, key: String): String =
        SystemProperties.get(key, context.getString(R.string.unknown))

    fun getModelNumberString(context: Context): String =
        getStringProperty(context, MODEL_NUMBER_PROP)

    fun getCarrierString(context: Context): String =
        getStringProperty(context, CARRIER_PROP)
}
