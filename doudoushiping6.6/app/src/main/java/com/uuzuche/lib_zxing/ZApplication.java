package com.uuzuche.lib_zxing;

import android.app.Application;
import android.util.DisplayMetrics;

/* loaded from: classes3.dex */
public class ZApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        initDisplayOpinion();
    }

    private void initDisplayOpinion() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        C16571b.f52056c = displayMetrics.density;
        C16571b.f52057d = displayMetrics.densityDpi;
        C16571b.f52054a = displayMetrics.widthPixels;
        C16571b.f52055b = displayMetrics.heightPixels;
        C16571b.f52058e = C16571b.m22331b(getApplicationContext(), displayMetrics.widthPixels);
        C16571b.f52059f = C16571b.m22331b(getApplicationContext(), displayMetrics.heightPixels);
    }
}
