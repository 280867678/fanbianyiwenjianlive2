package com.mh.webappStart.util;

import android.util.Log;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;

public class CZViewUtil {
    public static void measureViewWrapWrap(View view) {
        LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        view.setLayoutParams(layoutParams);
        int makeMeasureSpec = MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = MeasureSpec.makeMeasureSpec(0, 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("measureView: w = ");
        stringBuilder.append(makeMeasureSpec);
        stringBuilder.append(",h = ");
        stringBuilder.append(makeMeasureSpec2);
        String str = "CZViewUtil";
        Log.d(str, stringBuilder.toString());
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        makeMeasureSpec2 = view.getMeasuredWidth();
        makeMeasureSpec = view.getMeasuredHeight();
        stringBuilder = new StringBuilder();
        stringBuilder.append("measureViewWrapWrap: mWidth = ");
        stringBuilder.append(makeMeasureSpec2);
        stringBuilder.append(",mHeight = ");
        stringBuilder.append(makeMeasureSpec);
        Log.e(str, stringBuilder.toString());
        LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.width = makeMeasureSpec2;
        layoutParams2.height = makeMeasureSpec;
        view.setLayoutParams(layoutParams2);
    }
}
