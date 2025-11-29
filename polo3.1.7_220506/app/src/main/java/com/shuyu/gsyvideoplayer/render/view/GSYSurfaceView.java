package com.shuyu.gsyvideoplayer.render.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p295f.GSYVideoShotSaveListener;
import p067e.p291s.p292a.p298i.GSYRenderView;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender;
import p067e.p291s.p292a.p298i.p301d.IGSYRenderView;
import p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener;

/* loaded from: classes2.dex */
public class GSYSurfaceView extends SurfaceView implements SurfaceHolder.Callback2, IGSYRenderView, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: b */
    public IGSYSurfaceListener f4515b;

    /* renamed from: c */
    public MeasureHelper.MeasureFormVideoParamsListener f4516c;

    /* renamed from: d */
    public MeasureHelper f4517d;

    public GSYSurfaceView(Context context) {
        super(context);
        m18480c();
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo4587a() {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: b */
    public void mo4584b() {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support onRenderResume now");
    }

    /* renamed from: c */
    public final void m18480c() {
        this.f4517d = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4516c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4516c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f4515b;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4516c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4516c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        this.f4517d.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f4517d.getMeasuredWidth(), this.f4517d.getMeasuredHeight());
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLEffectFilter(GSYVideoGLView.AbstractC1838c cVar) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender aVar) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        getHolder().addCallback(this);
        this.f4515b = cVar;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setRenderMode(int i) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f4516c = measureFormVideoParamsListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        IGSYSurfaceListener cVar = this.f4515b;
        if (cVar != null) {
            cVar.onSurfaceSizeChanged(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        IGSYSurfaceListener cVar = this.f4515b;
        if (cVar != null) {
            cVar.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        IGSYSurfaceListener cVar = this.f4515b;
        if (cVar != null) {
            cVar.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public void mo4586a(GSYVideoShotListener eVar, boolean z) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support taskShotPic now");
    }

    public GSYSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18480c();
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public void mo4585a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support saveFrame now");
    }

    /* renamed from: a */
    public static GSYSurfaceView m18481a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYSurfaceView gSYSurfaceView = new GSYSurfaceView(context);
        gSYSurfaceView.setIGSYSurfaceListener(cVar);
        gSYSurfaceView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYSurfaceView.setRotation(i);
        GSYRenderView.m4626a(viewGroup, gSYSurfaceView);
        return gSYSurfaceView;
    }
}
