package com.shuyu.gsyvideoplayer.render.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6243g;
import com.shuyu.gsyvideoplayer.p361p.C6255a;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* loaded from: classes.dex */
public class GSYSurfaceView extends SurfaceView implements SurfaceHolder.Callback2, AbstractC6266a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6269c f25357a;

    /* renamed from: b */
    private MeasureHelper.MeasureFormVideoParamsListener f25358b;

    /* renamed from: c */
    private MeasureHelper f25359c;

    public GSYSurfaceView(Context context) {
        super(context);
        m4912f();
    }

    public GSYSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4912f();
    }

    /* renamed from: e */
    public static GSYSurfaceView m4913e(Context context, ViewGroup viewGroup, int i, AbstractC6269c abstractC6269c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYSurfaceView gSYSurfaceView = new GSYSurfaceView(context);
        gSYSurfaceView.setIGSYSurfaceListener(abstractC6269c);
        gSYSurfaceView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYSurfaceView.setRotation(i);
        C6255a.m4956a(viewGroup, gSYSurfaceView);
        return gSYSurfaceView;
    }

    /* renamed from: f */
    private void m4912f() {
        this.f25359c = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: a */
    public Bitmap mo4899a() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: b */
    public void mo4898b(AbstractC6242f abstractC6242f, boolean z) {
        Debuger.printfLog(getClass().getSimpleName() + " not support taskShotPic now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: c */
    public void mo4897c() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: d */
    public void mo4896d(File file, boolean z, AbstractC6243g abstractC6243g) {
        Debuger.printfLog(getClass().getSimpleName() + " not support saveFrame now");
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25358b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25358b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6269c getIGSYSurfaceListener() {
        return this.f25357a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public View getRenderView() {
        return this;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25358b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25358b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f25359c.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f25359c.getMeasuredWidth(), this.f25359c.getMeasuredHeight());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6265c abstractC6265c) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLRenderer(AbstractC6257a abstractC6257a) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(AbstractC6269c abstractC6269c) {
        getHolder().addCallback(this);
        this.f25357a = abstractC6269c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setRenderMode(int i) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f25358b = measureFormVideoParamsListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        AbstractC6269c abstractC6269c = this.f25357a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceSizeChanged(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        AbstractC6269c abstractC6269c = this.f25357a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        AbstractC6269c abstractC6269c = this.f25357a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
