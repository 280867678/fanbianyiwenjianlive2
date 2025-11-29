package com.gg.ssp.video.videoview.render;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import com.gg.ssp.video.videoview.d.a;

public class RenderSurfaceView extends SurfaceView implements b {
    final String a;
    private c b;
    private e c;
    private boolean d;

    @Override // com.gg.ssp.video.videoview.render.b
    public View getRenderView() {
        return this;
    }

    public RenderSurfaceView(Context context) {
        this(context, null);
    }

    public RenderSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "RenderSurfaceView";
        this.c = new e();
        getHolder().addCallback(new i(this));
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.a(i, i2);
        setMeasuredDimension(this.c.a(), this.c.b());
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void setRenderCallback(c cVar) {
        this.b = cVar;
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void a(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.c.b(i, i2);
            requestLayout();
        }
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void setVideoRotation(int i) {
        a.c("RenderSurfaceView", "surface view not support rotation ... ");
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void a(a aVar) {
        this.c.a(aVar);
        requestLayout();
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void b(int i, int i2) {
        this.c.c(i, i2);
        c(i, i2);
        requestLayout();
    }

    /* access modifiers changed from: package-private */
    public void c(int i, int i2) {
        if (i != 0 && i2 != 0) {
            getHolder().setFixedSize(i, i2);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a.a("RenderSurfaceView", "onSurfaceViewDetachedFromWindow");
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a("RenderSurfaceView", "onSurfaceViewAttachedToWindow");
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public void a() {
        this.d = true;
    }

    @Override // com.gg.ssp.video.videoview.render.b
    public boolean b() {
        return this.d;
    }
}
