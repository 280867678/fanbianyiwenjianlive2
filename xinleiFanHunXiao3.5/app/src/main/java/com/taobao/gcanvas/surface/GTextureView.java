package com.taobao.gcanvas.surface;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import com.taobao.gcanvas.util.GLog;

/* loaded from: classes9.dex */
public class GTextureView extends TextureView {
    private GTextureViewCallback mCallback;

    public void pause() {
    }

    public void resume() {
    }

    public void sendEvent() {
    }

    public GTextureView(Context context, String str) {
        super(context);
        init(str);
    }

    public GTextureView(Context context, String str, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(str);
    }

    public GTextureView(Context context, String str, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(str);
    }

    @TargetApi(21)
    public GTextureView(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(str);
    }

    public void setBackgroundColor(String str) {
        GTextureViewCallback gTextureViewCallback = this.mCallback;
        if (gTextureViewCallback != null) {
            gTextureViewCallback.setBackgroundColor(str);
        }
    }

    public void addSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        GTextureViewCallback gTextureViewCallback;
        if (surfaceTextureListener != null && (gTextureViewCallback = this.mCallback) != null) {
            gTextureViewCallback.addSurfaceTextureListener(surfaceTextureListener);
        }
    }

    public void removeSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        GTextureViewCallback gTextureViewCallback;
        if (surfaceTextureListener != null && (gTextureViewCallback = this.mCallback) != null) {
            gTextureViewCallback.removeSurfaceTextureListener(surfaceTextureListener);
        }
    }

    private void init(String str) {
        this.mCallback = new GTextureViewCallback(this, str);
        setSurfaceTextureListener(this.mCallback);
        setOpaque(false);
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        GLog.m1074d("on window visibility changed.visibility=" + i);
    }

    public void requestExit() {
        GLog.m1074d("on request Exit in GSurfaceView.");
        if (this.mCallback != null) {
            GLog.m1074d("start to request Exit.");
            this.mCallback.onRequestExit();
        }
    }

    public String getCanvasKey() {
        GTextureViewCallback gTextureViewCallback = this.mCallback;
        return gTextureViewCallback != null ? gTextureViewCallback.getKey() : "";
    }
}
