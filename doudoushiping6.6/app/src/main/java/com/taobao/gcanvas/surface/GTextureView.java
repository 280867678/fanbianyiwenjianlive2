package com.taobao.gcanvas.surface;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import com.taobao.gcanvas.p348b.C12118c;

/* loaded from: classes5.dex */
public class GTextureView extends TextureView {

    /* renamed from: a */
    private GTextureViewCallback f41191a;

    /* renamed from: a */
    public void m31189a() {
    }

    /* renamed from: b */
    public void m31186b() {
    }

    /* renamed from: d */
    public void m31183d() {
    }

    public GTextureView(Context context, String str) {
        super(context);
        m31187a(str);
    }

    public GTextureView(Context context, String str, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31187a(str);
    }

    public GTextureView(Context context, String str, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m31187a(str);
    }

    @TargetApi(21)
    public GTextureView(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m31187a(str);
    }

    public void setBackgroundColor(String str) {
        GTextureViewCallback gTextureViewCallback = this.f41191a;
        if (gTextureViewCallback != null) {
            gTextureViewCallback.m31180a(str);
        }
    }

    /* renamed from: a */
    public void m31188a(TextureView.SurfaceTextureListener surfaceTextureListener) {
        GTextureViewCallback gTextureViewCallback;
        if (surfaceTextureListener != null && (gTextureViewCallback = this.f41191a) != null) {
            gTextureViewCallback.m31181a(surfaceTextureListener);
        }
    }

    /* renamed from: b */
    public void m31185b(TextureView.SurfaceTextureListener surfaceTextureListener) {
        GTextureViewCallback gTextureViewCallback;
        if (surfaceTextureListener != null && (gTextureViewCallback = this.f41191a) != null) {
            gTextureViewCallback.m31178b(surfaceTextureListener);
        }
    }

    /* renamed from: a */
    private void m31187a(String str) {
        this.f41191a = new GTextureViewCallback(this, str);
        setSurfaceTextureListener(this.f41191a);
        setOpaque(false);
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        C12118c.m31270c("on window visibility changed.visibility=" + i);
    }

    /* renamed from: c */
    public void m31184c() {
        C12118c.m31270c("on request Exit in GSurfaceView.");
        if (this.f41191a != null) {
            C12118c.m31270c("start to request Exit.");
            this.f41191a.m31182a();
        }
    }

    public String getCanvasKey() {
        GTextureViewCallback gTextureViewCallback = this.f41191a;
        return gTextureViewCallback != null ? gTextureViewCallback.m31179b() : "";
    }
}
