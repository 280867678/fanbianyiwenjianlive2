package com.slzhibo.library.utils;

import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import com.blankj.utilcode.util.ScreenUtils;

public class ReSizeUtils {
    public static void reSizeAudienceViewSmall(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        layoutParams.width = ScreenUtils.getScreenWidth();
        layoutParams.height = getPKVideoViewHeight();
        layoutParams.topMargin = i;
        view.setLayoutParams(layoutParams);
    }

    public static void reAudienceSizeViewBig(View view) {
        view.setLayoutParams(new LayoutParams(-1, -1));
    }

    public static int getPKVideoViewHeight() {
        return (int) (((float) (ScreenUtils.getScreenWidth() * 2)) / 3.0f);
    }
}
