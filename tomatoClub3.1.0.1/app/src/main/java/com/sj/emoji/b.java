package com.sj.emoji;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: EmojiDisplay.java */
/* loaded from: classes2.dex */
public class b {
    public static final Pattern a = Pattern.compile("[\\u20a0-\\u32ff\\ud83c\\udc00-\\ud83d\\udeff\\udbb9\\udce5-\\udbb9\\udcee]");

    public static Matcher a(CharSequence charSequence) {
        return a.matcher(charSequence);
    }

    public static Spannable a(Context context, Spannable spannable, CharSequence charSequence, int i) {
        a(context, spannable, charSequence, i, null);
        return spannable;
    }

    public static Spannable a(Context context, Spannable spannable, CharSequence charSequence, int i, c cVar) {
        Matcher a2 = a(charSequence);
        if (a2 != null) {
            while (a2.find()) {
                String hexString = Integer.toHexString(Character.codePointAt(a2.group(), 0));
                if (cVar == null) {
                    a(context, spannable, hexString, i, a2.start(), a2.end());
                } else {
                    cVar.a(context, spannable, hexString, i, a2.start(), a2.end());
                }
            }
        }
        return spannable;
    }

    public static void a(Context context, Spannable spannable, String str, int i, int i2, int i3) {
        int i4;
        Drawable a2 = a(context, "emoji_0x" + str);
        if (a2 != null) {
            if (i == -1) {
                i = a2.getIntrinsicHeight();
                i4 = a2.getIntrinsicWidth();
            } else {
                i4 = i;
            }
            a2.setBounds(0, 0, i, i4);
            spannable.setSpan(new d(a2), i2, i3, 17);
        }
    }

    public static Drawable a(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "mipmap", context.getPackageName());
        if (identifier <= 0) {
            identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        }
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                return context.getResources().getDrawable(identifier, null);
            }
            return context.getResources().getDrawable(identifier);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
