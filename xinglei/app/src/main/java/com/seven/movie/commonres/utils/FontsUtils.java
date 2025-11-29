package com.seven.movie.commonres.utils;

import android.graphics.Typeface;
import com.jess.arms.integration.AppManager;

/* loaded from: classes10.dex */
public class FontsUtils {
    public static Typeface getTypeFace() {
        return Typeface.createFromAsset(AppManager.getAppManager().getTopActivity().getAssets(), "fonts/HYZhuZiMeiXinTiW.ttf");
    }
}
