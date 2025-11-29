package com.hex.wanshiwu.v2.util;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.fanchen.imovie.AbstractMovieApplication;

/* renamed from: com.hex.wanshiwu.v2.util.ResUtil */
/* loaded from: classes2.dex */
public class ResUtil {
    /* renamed from: a */
    public static int m8910a(@ColorRes int i) {
        return AbstractMovieApplication.getContext().getResources().getColor(i);
    }

    /* renamed from: b */
    public static Drawable m8909b(@DrawableRes int i) {
        return AbstractMovieApplication.getContext().getResources().getDrawable(i);
    }

    /* renamed from: c */
    public static String m8908c(@StringRes int i) {
        return AbstractMovieApplication.getContext().getResources().getString(i);
    }
}
