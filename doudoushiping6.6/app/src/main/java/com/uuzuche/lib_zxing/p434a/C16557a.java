package com.uuzuche.lib_zxing.p434a;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;

/* renamed from: com.uuzuche.lib_zxing.a.a */
/* loaded from: classes5.dex */
public final class C16557a implements Camera.AutoFocusCallback {

    /* renamed from: a */
    private static final String f51983a = "a";

    /* renamed from: b */
    private static final long f51984b = 1500;

    /* renamed from: c */
    private Handler f51985c;

    /* renamed from: d */
    private int f51986d;

    /* renamed from: a */
    public void m22396a(Handler handler, int i) {
        this.f51985c = handler;
        this.f51986d = i;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        Handler handler = this.f51985c;
        if (handler != null) {
            this.f51985c.sendMessageDelayed(handler.obtainMessage(this.f51986d, Boolean.valueOf(z)), f51984b);
            this.f51985c = null;
            return;
        }
        Log.d(f51983a, "Got auto-focus callback, but no handler for it");
    }
}
