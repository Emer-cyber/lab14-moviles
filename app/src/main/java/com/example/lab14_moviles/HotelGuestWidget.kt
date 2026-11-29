package com.example.lab14_moviles

import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class HotelGuestWidget : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = HotelGuestWidgetContent()
}
