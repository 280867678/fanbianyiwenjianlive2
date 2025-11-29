package com.seven.movie.commonres.utils;

import android.content.Context;
import android.text.Html;
import android.widget.TextView;

/* loaded from: classes10.dex */
public class AVNumUtils {
    public static void setTitle(Context context, TextView textView, String str, String str2) {
        textView.setText(Html.fromHtml("<font color='#488EE8'>" + str + "</font> " + str2));
    }
}
