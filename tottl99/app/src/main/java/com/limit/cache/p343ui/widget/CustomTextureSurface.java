package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.blankj.utilcode.util.C3404u;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6216g;
import com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC6239a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.limit.cache.ui.widget.CustomTextureSurface */
/* loaded from: classes.dex */
public class CustomTextureSurface extends SurfaceView implements AbstractC6239a, SurfaceHolder.Callback2, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6242c f22370a;

    /* renamed from: b */
    private MeasureHelper f22371b;

    /* renamed from: c */
    private MeasureHelper.MeasureFormVideoParamsListener f22372c;

    public CustomTextureSurface(Context context) {
        super(context);
        m26661e();
    }

    public CustomTextureSurface(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m26661e();
    }

    public CustomTextureSurface(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m26661e();
    }

    /* renamed from: e */
    private void m26661e() {
        this.f22371b = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: a */
    public Bitmap mo21836a() {
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: b */
    public void mo21837b(AbstractC6215f abstractC6215f, boolean z) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: c */
    public void mo21838c() {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: d */
    public void mo21839d(File file, boolean z, AbstractC6216g abstractC6216g) {
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f22372c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f22372c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6242c getIGSYSurfaceListener() {
        return this.f22370a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public View getRenderView() {
        return this;
    }

    public int getSizeH() {
        return this.f22371b.getMeasuredHeight();
    }

    public int getSizeW() {
        return this.f22371b.getMeasuredWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f22372c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f22372c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f22371b.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(C3404u.m15607b(), this.f22371b.getMeasuredHeight());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6238c abstractC6238c) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLMVPMatrix(float[] fArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLRenderer(AbstractC6230a abstractC6230a) {
    }

    public void setIGSYSurfaceListener(AbstractC6242c abstractC6242c) {
        getHolder().addCallback(this);
        this.f22370a = abstractC6242c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setRenderMode(int i) {
    }

    public void setRenderTransform(Matrix matrix) {
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f22372c = measureFormVideoParamsListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        AbstractC6242c abstractC6242c = this.f22370a;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceSizeChanged(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        AbstractC6242c abstractC6242c = this.f22370a;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        AbstractC6242c abstractC6242c = this.f22370a;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
