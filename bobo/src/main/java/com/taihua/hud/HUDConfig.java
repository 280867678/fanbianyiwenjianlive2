package com.taihua.hud;

import android.graphics.Color;
import android.support.annotation.ColorInt;

public class HUDConfig {
    static int DEFAULT_BACKGROUND_COLOR = Color.parseColor("#b1000000");
    static float DEFAULT_CORNER_RADIUS = 5.0f;
    static int DEFAULT_DURATION = 2000;
    static int DEFAULT_GRACE_TIME = 300;
    static String DEFAULT_LOADING_TEXT = null;
    static int DEFAULT_MIN_SHOW_TIME = 800;
    @ColorInt
    static int DEFAULT_TINT_COLOR = -1;
    public static int backgroundColor = DEFAULT_BACKGROUND_COLOR;
    public static float cornerRadius = DEFAULT_CORNER_RADIUS;
    public static int duration = DEFAULT_DURATION;
    public static int graceTime = DEFAULT_GRACE_TIME;
    public static String loadingText = DEFAULT_LOADING_TEXT;
    public static int minShowTime = DEFAULT_MIN_SHOW_TIME;
    @ColorInt
    public static int tintColor = DEFAULT_TINT_COLOR;
}
