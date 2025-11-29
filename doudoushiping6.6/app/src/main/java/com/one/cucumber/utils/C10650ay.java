package com.one.cucumber.utils;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseApplication;

/* renamed from: com.one.cucumber.utils.ay */
/* loaded from: classes3.dex */
public class C10650ay {

    /* renamed from: a */
    private static Toast f36176a;

    /* renamed from: b */
    private static TextView f36177b;

    /* renamed from: c */
    private static Context f36178c = BaseApplication.application();

    /* renamed from: a */
    public static void m36470a(Activity activity, String str) {
        if (activity != null) {
            LinearLayout linearLayout = (LinearLayout) activity.getLayoutInflater().inflate(C8607R.C8611layout.layout_custom_toast, (ViewGroup) null);
            ((TextView) linearLayout.findViewById(C8607R.C8610id.tv_message)).setText(str);
            ((ViewGroup) activity.findViewById(16908290)).addView(linearLayout);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f = 0 - displayMetrics.widthPixels;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(linearLayout, "translationX", f, 0.0f, 0.0f, 0.0f, 0.0f, f);
            ofFloat.setDuration(C6676a.f21793f);
            ofFloat.start();
        }
    }

    /* renamed from: a */
    public static void m36466a(String str, int i) {
        if (f36176a == null) {
            f36176a = new Toast(f36178c);
            f36176a.setView(LayoutInflater.from(f36178c).inflate(C8607R.C8611layout.layout_toast, (ViewGroup) null, false));
        }
        if (f36177b == null) {
            f36177b = (TextView) f36176a.getView().findViewById(C8607R.C8610id.toast_text);
        }
        f36177b.setText(str);
        f36176a.setDuration(i);
        f36176a.setGravity(17, 0, 0);
        f36176a.show();
    }

    /* renamed from: a */
    public static void m36471a(int i, int i2) {
        m36466a(C10680c.m36346a(i), i2);
    }

    /* renamed from: a */
    public static void m36472a(int i) {
        m36466a(C10680c.m36346a(i), 0);
    }

    /* renamed from: a */
    public static void m36467a(String str) {
        m36466a(str, 0);
    }

    /* renamed from: b */
    public static void m36465b(int i, int i2) {
        m36464b(C10680c.m36346a(i), i2);
    }

    /* renamed from: b */
    public static void m36464b(String str, int i) {
        if (f36176a == null) {
            f36176a = new Toast(f36178c);
            f36176a.setView(LayoutInflater.from(f36178c).inflate(C8607R.C8611layout.layout_toast, (ViewGroup) null, false));
        }
        if (f36177b == null) {
            f36177b = (TextView) f36176a.getView().findViewById(C8607R.C8610id.toast_text);
        }
        f36177b.setText(str);
        f36176a.setDuration(i);
        f36176a.setGravity(80, 0, 200);
        f36176a.show();
    }

    /* renamed from: a */
    public static void m36469a(Context context, int i, int i2) {
        m36468a(context, C10680c.m36346a(i), i2);
    }

    /* renamed from: a */
    public static void m36468a(Context context, String str, int i) {
        Toast.makeText(context, str, i).show();
    }
}
