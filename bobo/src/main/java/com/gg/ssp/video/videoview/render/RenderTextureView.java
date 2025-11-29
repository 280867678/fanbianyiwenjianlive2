package com.gg.ssp.video.videoview.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.gg.ssp.video.videoview.d.a;

public class RenderTextureView extends TextureView implements b {
    final String a;
    private c b;
    private e c;
    private SurfaceTexture d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private Surface i;

    @Override // com.gg.ssp.video.videoview.render.b
    public View getRenderView() {
        return this;
    }

    public RenderTextureView(Context context) {
        this(context, null);
    }

    public RenderTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "RenderTextureView";
        this.c = new e();
        setSurfaceTextureListener(new l(this));
    }

    public void setTakeOverSurfaceTexture(boolean z) {
        this.e = z;
    }

    public boolean c() {
        return this.e;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.c.a(i2, i3);
        setMeasuredDimension(this.c.a(), this.c.b());
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void setRenderCallback(c cVar) {
        this.b = cVar;
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void a(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            this.c.b(i2, i3);
            requestLayout();
        }
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void setVideoRotation(int i2) {
        this.c.a(i2);
        setRotation((float) i2);
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void a(a aVar) {
        this.c.a(aVar);
        requestLayout();
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void b(int i2, int i3) {
        a.a("RenderTextureView", "onUpdateVideoSize : videoWidth = " + i2 + " videoHeight = " + i3);
        int i4 = this.g;
        if (i4 == 0 || i2 == 0) {
            i4 = i2;
        } else {
            i3 = (int) ((((float) i4) / ((float) i2)) * ((float) i3));
            int i5 = this.h;
            if (i5 != 0 && i3 > i5) {
                i3 = i5;
            }
        }
        this.c.c(i4, i3);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a("RenderTextureView", "onTextureViewAttachedToWindow");
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a.a("RenderTextureView", "onTextureViewDetachedFromWindow");
        if (Build.VERSION.SDK_INT <= 19) {
            a();
        }
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void a() {
        SurfaceTexture surfaceTexture = this.d;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.d = null;
        }
        Surface surface = this.i;
        if (surface != null) {
            surface.release();
            this.i = null;
        }
        setSurfaceTextureListener(null);
        this.f = true;
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public boolean b() {
        return this.f;
    }

    /* access modifiers changed from: package-private */
    public void setSurface(Surface surface) {
        this.i = surface;
    }

    /* access modifiers changed from: package-private */
    public Surface getSurface() {
        return this.i;
    }

    /* access modifiers changed from: package-private */
    public SurfaceTexture getOwnSurfaceTexture() {
        return this.d;
    }
}
