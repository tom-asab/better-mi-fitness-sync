package com.bettermifitness.sync.health

import androidx.health.connect.client.records.metadata.Device
import androidx.health.connect.client.records.metadata.Metadata

/**
 * Shared Health Connect metadata helpers so records originating from the
 * wearable are attributed as sensor-recorded rather than manual entries.
 */
internal object WatchMetadata {
    val watchDevice: Device = Device(
        type = Device.TYPE_WATCH,
        manufacturer = "Xiaomi",
        model = "Watch S1",
    )

    val scaleDevice: Device = Device(
        type = Device.TYPE_SCALE,
    )

    fun autoRecorded(
        clientRecordId: String,
        clientRecordVersion: Long = 0L,
        device: Device = watchDevice,
    ): Metadata = Metadata.autoRecorded(
        device = device,
        clientRecordId = clientRecordId,
        clientRecordVersion = clientRecordVersion,
    )

    fun activelyRecorded(
        clientRecordId: String,
        clientRecordVersion: Long = 0L,
        device: Device = watchDevice,
    ): Metadata = Metadata.activelyRecorded(
        device = device,
        clientRecordId = clientRecordId,
        clientRecordVersion = clientRecordVersion,
    )
}
