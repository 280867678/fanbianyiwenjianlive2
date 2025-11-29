package com.navigationhybrid;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import me.listenzz.navigation.DrawableUtils;

public class Utils {
    private static final String TAG = "Navigation";

    public static Drawable createTabBarShadow(Context context, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(TtmlNode.TAG_IMAGE);
        String string = bundle.getString("color");
        ColorDrawable colorDrawable = new ColorDrawable();
        if (bundle2 == null) {
            return string != null ? new ColorDrawable(Color.parseColor(string)) : colorDrawable;
        }
        String string2 = bundle2.getString("uri");
        if (string2 == null) {
            return colorDrawable;
        }
        Drawable fromUri = DrawableUtils.fromUri(context, string2);
        if (fromUri instanceof BitmapDrawable) {
            ((BitmapDrawable) fromUri).setTileModeX(Shader.TileMode.REPEAT);
        }
        return fromUri;
    }

    public static String getIconUri(Context context, String str) {
        return (str == null || !str.startsWith("font://")) ? str : DrawableUtils.filepathFromFont(context, str);
    }
}
