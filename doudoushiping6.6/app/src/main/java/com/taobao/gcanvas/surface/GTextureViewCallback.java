package com.taobao.gcanvas.surface;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import com.taobao.gcanvas.GCanvasJNI;
import com.taobao.gcanvas.p348b.C12118c;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class GTextureViewCallback implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    private final String f41192a;

    /* renamed from: b */
    private String f41193b = "#ffffff";

    /* renamed from: c */
    private Surface f41194c;

    /* renamed from: d */
    private SurfaceTexture f41195d;

    /* renamed from: e */
    private TextureView f41196e;

    /* renamed from: f */
    private ArrayList<TextureView.SurfaceTextureListener> f41197f;

    private native void onRenderExit(String str);

    private native void onSurfaceChanged(String str, Surface surface, int i, int i2, int i3, String str2);

    private native void onSurfaceCreated(String str, Surface surface);

    private native void onSurfaceDestroyed(String str, Surface surface);

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    static {
        GCanvasJNI.m31371a();
    }

    public GTextureViewCallback(TextureView textureView, String str) {
        this.f41192a = str;
        this.f41196e = textureView;
    }

    /* renamed from: a */
    public void m31181a(TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (this.f41197f == null) {
            this.f41197f = new ArrayList<>(1);
        }
        if (!this.f41197f.contains(surfaceTextureListener)) {
            this.f41197f.add(surfaceTextureListener);
        }
    }

    /* renamed from: b */
    public void m31178b(TextureView.SurfaceTextureListener surfaceTextureListener) {
        ArrayList<TextureView.SurfaceTextureListener> arrayList = this.f41197f;
        if (arrayList != null) {
            arrayList.remove(surfaceTextureListener);
        }
    }

    /* renamed from: a */
    public void m31180a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f41193b = str;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @TargetApi(16)
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C12118c.m31270c("on surfaceTexture Available.");
        SurfaceTexture surfaceTexture2 = this.f41195d;
        if (surfaceTexture2 == null) {
            this.f41194c = new Surface(surfaceTexture);
            this.f41195d = surfaceTexture;
        } else {
            this.f41196e.setSurfaceTexture(surfaceTexture2);
        }
        onSurfaceChanged(this.f41192a, this.f41194c, 0, i, i2, this.f41193b);
        GCanvasJNI.m31369a(this.f41192a);
        if (GCanvasJNI.sendEvent(this.f41192a) && (this.f41196e instanceof GTextureView)) {
            C12118c.m31270c("start to send event in GSurfaceCallback.");
            ((GTextureView) this.f41196e).m31183d();
        }
        ArrayList<TextureView.SurfaceTextureListener> arrayList = this.f41197f;
        if (arrayList != null) {
            Iterator<TextureView.SurfaceTextureListener> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().onSurfaceTextureAvailable(surfaceTexture, i, i2);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C12118c.m31270c("on surfaceTexture changed.");
        if (this.f41194c == null) {
            this.f41194c = new Surface(surfaceTexture);
            this.f41195d = surfaceTexture;
        }
        onSurfaceChanged(this.f41192a, this.f41194c, 0, i, i2, this.f41193b);
        ArrayList<TextureView.SurfaceTextureListener> arrayList = this.f41197f;
        if (arrayList != null) {
            Iterator<TextureView.SurfaceTextureListener> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C12118c.m31270c("on surfaceTexture destroyed.");
        if (!(this.f41195d == null || this.f41194c == null)) {
            ArrayList<TextureView.SurfaceTextureListener> arrayList = this.f41197f;
            if (arrayList != null) {
                Iterator<TextureView.SurfaceTextureListener> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().onSurfaceTextureDestroyed(surfaceTexture);
                }
            }
            onSurfaceDestroyed(this.f41192a, this.f41194c);
        }
        return true;
    }

    /* renamed from: a */
    public void m31182a() {
        C12118c.m31270c("on RequestExit");
        Surface surface = this.f41194c;
        if (surface != null) {
            surface.release();
            this.f41194c = null;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            C12118c.m31270c("start to release surface textureview and surface in onRequestExit");
            SurfaceTexture surfaceTexture = this.f41195d;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.f41195d = null;
            }
        }
        onRenderExit(this.f41192a);
        ArrayList<TextureView.SurfaceTextureListener> arrayList = this.f41197f;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* renamed from: b */
    public String m31179b() {
        return this.f41192a;
    }
}
