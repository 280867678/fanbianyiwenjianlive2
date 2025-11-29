package com.limit.cache.p341h;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import p063c.p089d.p090a.p093l.C1441g;

/* renamed from: com.limit.cache.h.w */
/* loaded from: classes.dex */
public class C5524w {
    /* renamed from: a */
    public static void m24505a(Activity activity, View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            inputMethodManager.showSoftInput(view, 2);
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e) {
            C1441g.m7353a(e.toString());
        }
    }
}
