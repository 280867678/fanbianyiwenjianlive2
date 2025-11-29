package com.gen.mh.webapps.utils;

import android.view.View;
import android.widget.LinearLayout;

public class ConvertUtils {
    /* access modifiers changed from: package-private */
    public void getParentLayoutLayoutParams(View view) {
        if (view != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        }
    }
}
