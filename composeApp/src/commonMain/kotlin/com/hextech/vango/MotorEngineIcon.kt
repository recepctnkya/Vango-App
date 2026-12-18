package com.hextech.vango

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Filled electric-motor glyph used by the dashboard and motor controls.
 */
val MotorEngineIcon: ImageVector
    get() {
        _motorEngineIcon?.let { return it }
        _motorEngineIcon = ImageVector.Builder(
            name = "ElectricMotor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            val fill = SolidColor(Color.White)
            path(fill = fill) {
                // Feet and mounting base.
                moveTo(6.0f, 16.8f)
                horizontalLineTo(8.2f)
                verticalLineTo(19.0f)
                horizontalLineTo(6.0f)
                close()
                moveTo(16.0f, 16.8f)
                horizontalLineTo(18.2f)
                verticalLineTo(19.0f)
                horizontalLineTo(16.0f)
                close()
                moveTo(4.0f, 18.2f)
                horizontalLineTo(20.0f)
                verticalLineTo(19.6f)
                horizontalLineTo(4.0f)
                close()
                moveTo(2.8f, 20.0f)
                horizontalLineTo(21.2f)
                verticalLineTo(21.4f)
                horizontalLineTo(2.8f)
                close()

                // Finned motor body with open gaps between cooling ribs.
                moveTo(7.0f, 7.2f)
                horizontalLineTo(16.8f)
                verticalLineTo(8.1f)
                horizontalLineTo(7.0f)
                close()
                moveTo(7.0f, 8.8f)
                horizontalLineTo(17.2f)
                verticalLineTo(9.7f)
                horizontalLineTo(7.0f)
                close()
                moveTo(7.0f, 10.4f)
                horizontalLineTo(17.2f)
                verticalLineTo(11.3f)
                horizontalLineTo(7.0f)
                close()
                moveTo(7.0f, 12.0f)
                horizontalLineTo(17.2f)
                verticalLineTo(12.9f)
                horizontalLineTo(7.0f)
                close()
                moveTo(7.0f, 13.6f)
                horizontalLineTo(17.2f)
                verticalLineTo(14.5f)
                horizontalLineTo(7.0f)
                close()
                moveTo(7.0f, 15.2f)
                horizontalLineTo(16.8f)
                verticalLineTo(16.1f)
                horizontalLineTo(7.0f)
                close()

                // Rounded fan housing.
                moveTo(16.0f, 6.6f)
                horizontalLineTo(18.0f)
                curveTo(19.5f, 6.6f, 20.6f, 7.8f, 20.6f, 9.2f)
                verticalLineTo(14.9f)
                curveTo(20.6f, 16.4f, 19.5f, 17.5f, 18.0f, 17.5f)
                horizontalLineTo(16.0f)
                close()

                // Terminal box.
                moveTo(9.7f, 4.0f)
                horizontalLineTo(14.0f)
                verticalLineTo(7.4f)
                horizontalLineTo(9.7f)
                close()
                moveTo(10.6f, 3.0f)
                horizontalLineTo(13.1f)
                verticalLineTo(4.2f)
                horizontalLineTo(10.6f)
                close()

                // Stepped drive shaft.
                moveTo(5.0f, 10.2f)
                horizontalLineTo(7.2f)
                verticalLineTo(14.2f)
                horizontalLineTo(5.0f)
                close()
                moveTo(3.2f, 11.0f)
                horizontalLineTo(5.3f)
                verticalLineTo(13.4f)
                horizontalLineTo(3.2f)
                close()
            }
        }.build()
        return _motorEngineIcon!!
    }

private var _motorEngineIcon: ImageVector? = null
