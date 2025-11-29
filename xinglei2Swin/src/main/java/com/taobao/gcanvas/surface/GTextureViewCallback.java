package com.taobao.gcanvas.surface;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.TextureView.SurfaceTextureListener;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.util.GLog;
import java.util.ArrayList;
import java.util.Iterator;

public class GTextureViewCallback implements SurfaceTextureListener {
    private String mBackgroundColor = "#ffffff";
    private ArrayList<SurfaceTextureListener> mDelegateLists;
    private final String mKey;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView mTextureview;

    private native void onRenderExit(String str);

    private native void onSurfaceChanged(String str, Surface surface, int i, int i2, int i3, String str2);

    private native void onSurfaceCreated(String str, Surface surface);

    private native void onSurfaceDestroyed(String str, Surface surface);

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    static {
        GCanvasJNI.load();
    }

    public GTextureViewCallback(TextureView textureView, String str) {
        this.mKey = str;
        this.mTextureview = textureView;
    }

    public void addSurfaceTextureListener(SurfaceTextureListener surfaceTextureListener) {
        if (this.mDelegateLists == null) {
            this.mDelegateLists = new ArrayList(1);
        }
        if (!this.mDelegateLists.contains(surfaceTextureListener)) {
            this.mDelegateLists.add(surfaceTextureListener);
        }
    }

    public void removeSurfaceTextureListener(SurfaceTextureListener surfaceTextureListener) {
        ArrayList arrayList = this.mDelegateLists;
        if (arrayList != null) {
            arrayList.remove(surfaceTextureListener);
        }
    }

    public void setBackgroundColor(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mBackgroundColor = str;
        }
    }

    @TargetApi(16)
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        GLog.d("on surfaceTexture Available.");
        SurfaceTexture surfaceTexture2 = this.mSurfaceTexture;
        if (surfaceTexture2 == null) {
            this.mSurface = new Surface(surfaceTexture);
            this.mSurfaceTexture = surfaceTexture;
        } else {
            this.mTextureview.setSurfaceTexture(surfaceTexture2);
        }
        onSurfaceChanged(this.mKey, this.mSurface, 0, i, i2, this.mBackgroundColor);
        GCanvasJNI.refreshArguments(this.mKey);
        if (GCanvasJNI.sendEvent(this.mKey) && (this.mTextureview instanceof GTextureView)) {
            GLog.d("start to send event in GSurfaceCallback.");
            ((GTextureView) this.mTextureview).sendEvent();
        }
        ArrayList arrayList = this.mDelegateLists;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((SurfaceTextureListener) it.next()).onSurfaceTextureAvailable(surfaceTexture, i, i2);
            }
        }
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        GLog.d("on surfaceTexture changed.");
        if (this.mSurface == null) {
            this.mSurface = new Surface(surfaceTexture);
            this.mSurfaceTexture = surfaceTexture;
        }
        onSurfaceChanged(this.mKey, this.mSurface, 0, i, i2, this.mBackgroundColor);
        ArrayList arrayList = this.mDelegateLists;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((SurfaceTextureListener) it.next()).onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
            }
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        GLog.d("on surfaceTexture destroyed.");
        if (this.mSurfaceTexture != null) {
            if (this.mSurface != null) {
                ArrayList arrayList = this.mDelegateLists;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((SurfaceTextureListener) it.next()).onSurfaceTextureDestroyed(surfaceTexture);
                    }
                }
                onSurfaceDestroyed(this.mKey, this.mSurface);
            }
        }
        return true;
    }

    public void onRequestExit() {
        GLog.d("on RequestExit");
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        if (VERSION.SDK_INT >= 21) {
            GLog.d("start to release surface textureview and surface in onRequestExit");
            SurfaceTexture surfaceTexture = this.mSurfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.mSurfaceTexture = null;
            }
        }
        onRenderExit(this.mKey);
        ArrayList arrayList = this.mDelegateLists;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public String getKey() {
        return this.mKey;
    }
}
