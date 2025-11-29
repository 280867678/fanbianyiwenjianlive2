package com.flyco.tablayout.c;

import android.util.DisplayMetrics;
import android.widget.RelativeLayout;
import com.flyco.tablayout.widget.MsgView;

/* compiled from: UnreadMsgUtils.java */
/* loaded from: classes.dex */
public class b {
    public static void a(MsgView msgView, int i) {
        if (msgView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) msgView.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i;
            msgView.setLayoutParams(layoutParams);
        }
    }

    public static void b(MsgView msgView, int i) {
        if (msgView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) msgView.getLayoutParams();
            DisplayMetrics displayMetrics = msgView.getResources().getDisplayMetrics();
            msgView.setVisibility(0);
            if (i <= 0) {
                msgView.setStrokeWidth(0);
                msgView.setText("");
                float f = displayMetrics.density;
                layoutParams.width = (int) (f * 5.0f);
                layoutParams.height = (int) (f * 5.0f);
                msgView.setLayoutParams(layoutParams);
                return;
            }
            float f2 = displayMetrics.density;
            layoutParams.height = (int) (f2 * 18.0f);
            if (i > 0 && i < 10) {
                layoutParams.width = (int) (f2 * 18.0f);
                msgView.setText(i + "");
            } else if (i <= 9 || i >= 100) {
                layoutParams.width = -2;
                float f3 = displayMetrics.density;
                msgView.setPadding((int) (f3 * 6.0f), 0, (int) (f3 * 6.0f), 0);
                msgView.setText("99+");
            } else {
                layoutParams.width = -2;
                float f4 = displayMetrics.density;
                msgView.setPadding((int) (f4 * 6.0f), 0, (int) (f4 * 6.0f), 0);
                msgView.setText(i + "");
            }
            msgView.setLayoutParams(layoutParams);
        }
    }
}
