package com.seven.movie.commonres.utils;

import android.content.Context;
import android.text.Html;
import android.widget.TextView;

public class AVNumUtils {
    public static void setTitle(Context context, TextView textView, String str, String str2) {
        context = new StringBuilder();
        context.append("<font color='#488EE8'>");
        context.append(str);
        context.append("</font> ");
        context.append(str2);
        textView.setText(Html.fromHtml(context.toString()));
    }
}
