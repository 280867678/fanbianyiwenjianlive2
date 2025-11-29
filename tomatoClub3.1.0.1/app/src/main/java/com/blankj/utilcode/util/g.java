package com.blankj.utilcode.util;

import android.view.inputmethod.InputMethodManager;

/* compiled from: KeyboardUtils.java */
/* loaded from: classes.dex */
public final class g {
    public static void a() {
        ((InputMethodManager) Utils.b().getSystemService("input_method")).toggleSoftInput(2, 0);
    }
}
