package com.one.tomato.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.one.fq.ad.R;
import com.one.tomato.mvp.base.BaseApplication;

/* compiled from: ToastUtil.java */
/* loaded from: classes2.dex */
public class c0 {
    private static Toast a;
    private static RelativeLayout b;
    private static TextView c;
    private static Context d = BaseApplication.g();

    public static void a(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            if (a == null) {
                a = new Toast(d);
                a.setView(LayoutInflater.from(d).inflate(R.layout.layout_toast, (ViewGroup) null, false));
            }
            if (b == null) {
                b = (RelativeLayout) a.getView().findViewById(R.id.rl_toast_bg);
            }
            b.setBackground(d.getResources().getDrawable(R.drawable.common_shape_solid_corner5_black));
            if (c == null) {
                c = (TextView) a.getView().findViewById(R.id.toast_text);
            }
            c.setText(str);
            a.setDuration(i);
            a.setGravity(17, 0, 0);
            a.show();
        }
    }

    public static void b(String str, int i) {
        if (a == null) {
            a = new Toast(d);
            a.setView(LayoutInflater.from(d).inflate(R.layout.layout_toast, (ViewGroup) null, false));
        }
        if (b == null) {
            b = (RelativeLayout) a.getView().findViewById(R.id.rl_toast_bg);
        }
        b.setBackgroundResource(R.drawable.common_shape_solid_corner30_coloraccent_gradient);
        if (c == null) {
            c = (TextView) a.getView().findViewById(R.id.toast_text);
        }
        c.setText(str);
        a.setDuration(i);
        a.setGravity(49, 0, (int) k.a(60.0f));
        a.show();
    }

    public static void b(int i) {
        b(d.a(i), 0);
    }

    public static void a(int i) {
        a(d.a(i), 0);
    }

    public static void b(String str) {
        b(str, 0);
    }

    public static void a(String str) {
        a(str, 0);
    }

    public static void a() {
        if (a != null) {
            a = null;
        }
        if (b != null) {
            b = null;
        }
        if (c != null) {
            c = null;
        }
    }
}
