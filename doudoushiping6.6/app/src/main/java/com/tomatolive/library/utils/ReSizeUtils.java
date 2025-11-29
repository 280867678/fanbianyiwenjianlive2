package com.tomatolive.library.utils;

import android.view.View;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.C3640as;

/* loaded from: classes5.dex */
public class ReSizeUtils {
    public static void reSizeAudienceViewSmall(View view, int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = C3640as.m59061a();
        layoutParams.height = getPKVideoViewHeight();
        layoutParams.topMargin = i;
        view.setLayoutParams(layoutParams);
    }

    public static void reAudienceSizeViewBig(View view) {
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public static int getPKVideoViewHeight() {
        return (int) ((C3640as.m59061a() * 2) / 3.0f);
    }
}
