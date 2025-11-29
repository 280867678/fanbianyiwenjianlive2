package com.taobao.gcanvas.surface;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.TextureView.SurfaceTextureListener;
import com.taobao.gcanvas.util.GLog;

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

    public void addSurfaceTextureListener(SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener != null) {
            GTextureViewCallback gTextureViewCallback = this.mCallback;
            if (gTextureViewCallback != null) {
                gTextureViewCallback.addSurfaceTextureListener(surfaceTextureListener);
            }
        }
    }

    public void removeSurfaceTextureListener(SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener != null) {
            GTextureViewCallback gTextureViewCallback = this.mCallback;
            if (gTextureViewCallback != null) {
                gTextureViewCallback.removeSurfaceTextureListener(surfaceTextureListener);
            }
        }
    }

    private void init(String str) {
        this.mCallback = new GTextureViewCallback(this, str);
        setSurfaceTextureListener(this.mCallback);
        setOpaque(null);
        setLayerType(2, null);
    }

    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("on window visibility changed.visibility=");
        stringBuilder.append(i);
        GLog.d(stringBuilder.toString());
    }

    public void requestExit() {
        GLog.d("on request Exit in GSurfaceView.");
        if (this.mCallback != null) {
            GLog.d("start to request Exit.");
            this.mCallback.onRequestExit();
        }
    }

    public String getCanvasKey() {
        GTextureViewCallback gTextureViewCallback = this.mCallback;
        return gTextureViewCallback != null ? gTextureViewCallback.getKey() : "";
    }
}
