package com.amazonaws.mobile.auth.core.signin.ui;

import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.DisplayMetrics;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

public class DisplayUtils {
    private static int dpMultiplier = (metrics.densityDpi / ErrorCode.STARTDOWNLOAD_1);
    private static final DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();

    public static int dp(int i) {
        return i * dpMultiplier;
    }

    public static Shape getRoundedRectangleShape(int i) {
        r1 = new float[8];
        i = (float) i;
        r1[0] = i;
        r1[1] = i;
        r1[2] = i;
        r1[3] = i;
        r1[4] = i;
        r1[5] = i;
        r1[6] = i;
        r1[7] = i;
        return new RoundRectShape(r1, null, null);
    }

    public static ShapeDrawable getRoundedRectangleBackground(int i, int i2) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(getRoundedRectangleShape(i));
        shapeDrawable.getPaint().setColor(i2);
        return shapeDrawable;
    }
}
