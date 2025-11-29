package com.limit.cache.p340h;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import p063c.p089d.p090a.p093l.C1459g;

/* renamed from: com.limit.cache.h.w */
/* loaded from: classes.dex */
public class C5550w {
    /* renamed from: a */
    public static void m6939a(Activity activity, View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            inputMethodManager.showSoftInput(view, 2);
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        } catch (Exception e) {
            C1459g.m20687a(e.toString());
        }
    }
}
