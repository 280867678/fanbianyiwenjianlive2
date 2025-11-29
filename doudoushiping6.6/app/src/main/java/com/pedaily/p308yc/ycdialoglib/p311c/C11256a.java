package com.pedaily.p308yc.ycdialoglib.p311c;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.pedaily.p308yc.ycdialoglib.C11235R;

/* renamed from: com.pedaily.yc.ycdialoglib.c.a */
/* loaded from: classes4.dex */
public class C11256a {

    /* renamed from: a */
    private static Toast f38505a;

    private C11256a() {
    }

    /* renamed from: a */
    public static void m34097a(Context context, int i) {
        View view;
        if (context != null) {
            Toast makeText = Toast.makeText(context, "", 0);
            if (i == 0) {
                view = LayoutInflater.from(context).inflate(C11235R.C11239layout.view_layout_toast_load, (ViewGroup) null, false);
            } else {
                view = LayoutInflater.from(context).inflate(i, (ViewGroup) null, false);
            }
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C11235R.C11238id.toast);
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            int width = defaultDisplay.getWidth();
            int height = defaultDisplay.getHeight();
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            double d = width;
            Double.isNaN(d);
            layoutParams.width = (int) (d * 0.411d);
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            double d2 = height;
            Double.isNaN(d2);
            layoutParams2.height = (int) (d2 * 0.18d);
            makeText.setGravity(17, 0, 0);
            makeText.setView(view);
            makeText.show();
        }
    }

    /* renamed from: b */
    public static void m34095b(Context context, int i) {
        View view;
        if (context != null) {
            Toast makeText = Toast.makeText(context, "", 0);
            if (i == 0) {
                view = LayoutInflater.from(context).inflate(C11235R.C11239layout.view_layout_toast_delete, (ViewGroup) null, false);
            } else {
                view = LayoutInflater.from(context).inflate(i, (ViewGroup) null, false);
            }
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C11235R.C11238id.toast);
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            int width = defaultDisplay.getWidth();
            int height = defaultDisplay.getHeight();
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            double d = width;
            Double.isNaN(d);
            layoutParams.width = (int) (d * 0.411d);
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            double d2 = height;
            Double.isNaN(d2);
            layoutParams2.height = (int) (d2 * 0.18d);
            makeText.setGravity(17, 0, 0);
            makeText.setView(view);
            makeText.show();
        }
    }

    @SuppressLint({"ShowToast"})
    /* renamed from: a */
    public static void m34096a(Context context, String str) {
        Toast toast = f38505a;
        if (toast == null) {
            f38505a = Toast.makeText(context.getApplicationContext(), str, 0);
        } else {
            toast.setText(str);
        }
        f38505a.show();
    }
}
