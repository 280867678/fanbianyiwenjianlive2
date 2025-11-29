package com.gen.p172mh.webapp_extensions.utils;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.gen.p172mh.webapp_extensions.WebApplication;

/* renamed from: com.gen.mh.webapp_extensions.utils.i */
/* loaded from: classes4.dex */
public final class C5462i {

    /* renamed from: a */
    private static int f15906a;

    /* renamed from: a */
    public static void m52077a(Activity activity) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        m52076a(currentFocus);
    }

    /* renamed from: a */
    public static void m52076a(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) WebApplication.getInstance().getApplication().getSystemService("input_method");
        if (inputMethodManager != null) {
            IBinder windowToken = view.getWindowToken();
            final Handler handler = new Handler();
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0, new ResultReceiver(handler) { // from class: com.gen.mh.webapp_extensions.utils.SoftKeyboardUtils$2
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i, Bundle bundle) {
                    if (i == 0 || i == 2) {
                        C5462i.m52078a();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m52078a() {
        ((InputMethodManager) WebApplication.getInstance().getApplication().getSystemService("input_method")).toggleSoftInput(2, 0);
    }
}
