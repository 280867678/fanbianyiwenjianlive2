package com.limit.cache.p346h;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import p063c.p089d.p090a.p093l.C1474g;

/* renamed from: com.limit.cache.h.b0 */
/* loaded from: classes.dex */
public class C5651b0 {
    /* renamed from: a */
    public static void m7694a(Activity activity, View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            inputMethodManager.showSoftInput(view, 2);
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e) {
            C1474g.m21708a(e.toString());
        }
    }

    /* renamed from: b */
    public static void m7693b(Activity activity, View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }
}
