package com.limit.cache.p348ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.blankj.utilcode.util.C3495u;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6585g;
import com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC6608a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.limit.cache.ui.widget.CustomTextureSurface */
/* loaded from: classes.dex */
public class CustomTextureSurface extends SurfaceView implements AbstractC6608a, SurfaceHolder.Callback2, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6611c f25268a;

    /* renamed from: b */
    private MeasureHelper f25269b;

    /* renamed from: c */
    private MeasureHelper.MeasureFormVideoParamsListener f25270c;

    public CustomTextureSurface(Context context) {
        super(context);
        m5408e();
    }

    public CustomTextureSurface(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5408e();
    }

    public CustomTextureSurface(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5408e();
    }

    /* renamed from: e */
    private void m5408e() {
        this.f25269b = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: a */
    public Bitmap mo5026a() {
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: b */
    public void mo5025b(AbstractC6584f abstractC6584f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: c */
    public void mo5024c() {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: d */
    public void mo5023d(File file, boolean z, AbstractC6585g abstractC6585g) {
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25270c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25270c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6611c getIGSYSurfaceListener() {
        return this.f25268a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public View getRenderView() {
        return this;
    }

    public int getSizeH() {
        return this.f25269b.getMeasuredHeight();
    }

    public int getSizeW() {
        return this.f25269b.getMeasuredWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25270c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25270c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f25269b.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(C3495u.m15130b(), this.f25269b.getMeasuredHeight());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6607c abstractC6607c) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLMVPMatrix(float[] fArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLRenderer(AbstractC6599a abstractC6599a) {
    }

    public void setIGSYSurfaceListener(AbstractC6611c abstractC6611c) {
        getHolder().addCallback(this);
        this.f25268a = abstractC6611c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setRenderMode(int i) {
    }

    public void setRenderTransform(Matrix matrix) {
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f25270c = measureFormVideoParamsListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        AbstractC6611c abstractC6611c = this.f25268a;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceSizeChanged(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        AbstractC6611c abstractC6611c = this.f25268a;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        AbstractC6611c abstractC6611c = this.f25268a;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
