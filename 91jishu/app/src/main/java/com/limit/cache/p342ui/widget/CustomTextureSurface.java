package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.blankj.utilcode.util.C3422u;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6243g;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC6266a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.limit.cache.ui.widget.CustomTextureSurface */
/* loaded from: classes.dex */
public class CustomTextureSurface extends SurfaceView implements AbstractC6266a, SurfaceHolder.Callback2, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6269c f24522a;

    /* renamed from: b */
    private MeasureHelper f24523b;

    /* renamed from: c */
    private MeasureHelper.MeasureFormVideoParamsListener f24524c;

    public CustomTextureSurface(Context context) {
        super(context);
        m5278e();
    }

    public CustomTextureSurface(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5278e();
    }

    public CustomTextureSurface(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5278e();
    }

    /* renamed from: e */
    private void m5278e() {
        this.f24523b = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: a */
    public Bitmap mo4899a() {
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: b */
    public void mo4898b(AbstractC6242f abstractC6242f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: c */
    public void mo4897c() {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: d */
    public void mo4896d(File file, boolean z, AbstractC6243g abstractC6243g) {
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f24524c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f24524c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6269c getIGSYSurfaceListener() {
        return this.f24522a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public View getRenderView() {
        return this;
    }

    public int getSizeH() {
        return this.f24523b.getMeasuredHeight();
    }

    public int getSizeW() {
        return this.f24523b.getMeasuredWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f24524c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f24524c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f24523b.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(C3422u.m14219b(), this.f24523b.getMeasuredHeight());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6265c abstractC6265c) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLMVPMatrix(float[] fArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLRenderer(AbstractC6257a abstractC6257a) {
    }

    public void setIGSYSurfaceListener(AbstractC6269c abstractC6269c) {
        getHolder().addCallback(this);
        this.f24522a = abstractC6269c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setRenderMode(int i) {
    }

    public void setRenderTransform(Matrix matrix) {
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f24524c = measureFormVideoParamsListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        AbstractC6269c abstractC6269c = this.f24522a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceSizeChanged(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        AbstractC6269c abstractC6269c = this.f24522a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        AbstractC6269c abstractC6269c = this.f24522a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
