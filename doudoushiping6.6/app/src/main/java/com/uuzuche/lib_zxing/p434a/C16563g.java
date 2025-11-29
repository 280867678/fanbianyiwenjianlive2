package com.uuzuche.lib_zxing.p434a;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;

/* renamed from: com.uuzuche.lib_zxing.a.g */
/* loaded from: classes5.dex */
public final class C16563g implements Camera.PreviewCallback {

    /* renamed from: a */
    private static final String f52021a = "g";

    /* renamed from: b */
    private final C16559c f52022b;

    /* renamed from: c */
    private final boolean f52023c;

    /* renamed from: d */
    private Handler f52024d;

    /* renamed from: e */
    private int f52025e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16563g(C16559c cVar, boolean z) {
        this.f52022b = cVar;
        this.f52023c = z;
    }

    /* renamed from: a */
    public void m22351a(Handler handler, int i) {
        this.f52024d = handler;
        this.f52025e = i;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Point a = this.f52022b.m22395a();
        if (!this.f52023c) {
            camera.setPreviewCallback(null);
        }
        Handler handler = this.f52024d;
        if (handler != null) {
            handler.obtainMessage(this.f52025e, a.x, a.y, bArr).sendToTarget();
            this.f52024d = null;
            return;
        }
        Log.d(f52021a, "Got preview callback, but no handler for it");
    }
}
