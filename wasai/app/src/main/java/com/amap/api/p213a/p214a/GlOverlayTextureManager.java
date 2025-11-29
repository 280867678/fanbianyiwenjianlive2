package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;

/* renamed from: com.amap.api.a.a.ll */
/* loaded from: classes.dex */
public class GlOverlayTextureManager {

    /* renamed from: a */
    private int f10810a = -1;

    /* renamed from: b */
    private int f10811b = -1;

    /* renamed from: c */
    private int f10812c = -1;

    /* renamed from: d */
    private int f10813d = 0;

    /* renamed from: e */
    private Bitmap f10814e = null;

    /* renamed from: f */
    private Bitmap f10815f = null;

    /* renamed from: g */
    private Bitmap f10816g = null;

    /* renamed from: a */
    public void m13960a(Context context) {
        Bitmap bitmap = this.f10814e;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f10814e = C2044en.m15433a(context, "amap_sdk_lineTexture.png");
        }
        Bitmap bitmap2 = this.f10815f;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            this.f10815f = C2044en.m15433a(context, "amap_sdk_lineDashTexture_square.png");
        }
        Bitmap bitmap3 = this.f10816g;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            this.f10816g = C2044en.m15433a(context, "amap_sdk_lineDashTexture_circle.png");
        }
        this.f10810a = C2044en.m15432a(this.f10814e);
        this.f10811b = C2044en.m15430a(this.f10815f, true);
        this.f10812c = C2044en.m15430a(this.f10816g, true);
        this.f10813d = C2044en.m15440a(512, 1024);
    }

    /* renamed from: a */
    public int m13962a() {
        return this.f10810a;
    }

    /* renamed from: a */
    public int m13961a(int i) {
        if (i == 0) {
            return this.f10811b;
        }
        if (i == 1) {
            return this.f10812c;
        }
        return -1;
    }

    /* renamed from: b */
    public int m13959b() {
        return this.f10813d;
    }

    /* renamed from: c */
    public void m13958c() {
        GLES20.glDeleteTextures(3, new int[]{this.f10810a, this.f10811b, this.f10812c, this.f10813d}, 0);
    }

    /* renamed from: d */
    public void m13957d() {
        Bitmap bitmap = this.f10815f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f10815f = null;
        }
        Bitmap bitmap2 = this.f10816g;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f10816g = null;
        }
        Bitmap bitmap3 = this.f10814e;
        if (bitmap3 != null) {
            bitmap3.recycle();
            this.f10814e = null;
        }
    }
}
