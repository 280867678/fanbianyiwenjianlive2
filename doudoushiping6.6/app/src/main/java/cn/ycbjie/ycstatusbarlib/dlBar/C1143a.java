package cn.ycbjie.ycstatusbarlib.dlBar;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.AbstractC0237k;
import android.support.p019v4.widget.DrawerLayout;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import cn.ycbjie.ycstatusbarlib.C1142b;

/* renamed from: cn.ycbjie.ycstatusbarlib.dlBar.a */
/* loaded from: classes2.dex */
public class C1143a {
    /* renamed from: a */
    public static void m68612a(Activity activity, DrawerLayout drawerLayout, @AbstractC0237k int i) {
        m68611a(activity, drawerLayout, i, 0);
    }

    /* renamed from: a */
    public static void m68611a(Activity activity, DrawerLayout drawerLayout, @AbstractC0237k int i, int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            if (viewGroup.getChildCount() <= 0 || !(viewGroup.getChildAt(0) instanceof StatusBarView)) {
                viewGroup.addView(m68613a(activity, i), 0);
            } else {
                viewGroup.getChildAt(0).setBackgroundColor(m68614a(i, i2));
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(viewGroup.getPaddingLeft(), C1142b.m68617a((Context) activity) + viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            drawerLayout.setFitsSystemWindows(false);
            viewGroup.setFitsSystemWindows(false);
            viewGroup.setClipToPadding(true);
            ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
            m68610b(activity, i2);
        }
    }

    /* renamed from: a */
    private static StatusBarView m68613a(Activity activity, @AbstractC0237k int i) {
        StatusBarView statusBarView = new StatusBarView(activity);
        statusBarView.setLayoutParams(new LinearLayout.LayoutParams(-1, C1142b.m68617a((Context) activity)));
        statusBarView.setBackgroundColor(i);
        return statusBarView;
    }

    /* renamed from: b */
    private static void m68610b(Activity activity, int i) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        if (viewGroup.getChildCount() > 1) {
            viewGroup.getChildAt(1).setBackgroundColor(Color.argb(i, 0, 0, 0));
        } else {
            viewGroup.addView(m68609c(activity, i));
        }
    }

    /* renamed from: c */
    private static StatusBarView m68609c(Activity activity, int i) {
        StatusBarView statusBarView = new StatusBarView(activity);
        statusBarView.setLayoutParams(new LinearLayout.LayoutParams(-1, C1142b.m68617a((Context) activity)));
        statusBarView.setBackgroundColor(Color.argb(i, 0, 0, 0));
        return statusBarView;
    }

    /* renamed from: a */
    private static int m68614a(@AbstractC0237k int i, int i2) {
        float f = 1.0f - (i2 / 255.0f);
        double d = ((i >> 16) & 255) * f;
        Double.isNaN(d);
        int i3 = (int) (d + 0.5d);
        double d2 = ((i >> 8) & 255) * f;
        Double.isNaN(d2);
        double d3 = (i & 255) * f;
        Double.isNaN(d3);
        return ((int) (d3 + 0.5d)) | (i3 << 16) | (-16777216) | (((int) (d2 + 0.5d)) << 8);
    }
}
