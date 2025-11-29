package com.shuyu.gsyvideoplayer.render.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener;
import java.io.File;

/* loaded from: classes2.dex */
public class GSYSurfaceView extends SurfaceView implements SurfaceHolder.Callback2, MeasureHelper.AbstractC6741a, IGSYRenderView {

    /* renamed from: a */
    private IGSYSurfaceListener f34046a;

    /* renamed from: b */
    private MeasureHelper.AbstractC6741a f34047b;

    /* renamed from: c */
    private MeasureHelper f34048c;

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    public GSYSurfaceView(Context context) {
        super(context);
        m5144f();
    }

    public GSYSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5144f();
    }

    /* renamed from: f */
    private void m5144f() {
        this.f34048c = new MeasureHelper(this, this);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f34048c.m5287a(i, i2, (int) getRotation());
        setMeasuredDimension(this.f34048c.m5286b(), this.f34048c.m5283c());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        IGSYSurfaceListener cVar = this.f34046a;
        if (cVar != null) {
            cVar.mo5063b(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        IGSYSurfaceListener cVar = this.f34046a;
        if (cVar != null) {
            cVar.mo5067a(surfaceHolder.getSurface(), i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        IGSYSurfaceListener cVar = this.f34046a;
        if (cVar != null) {
            cVar.mo5062c(surfaceHolder.getSurface());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f34046a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        getHolder().addCallback(this);
        this.f34046a = cVar;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public int getSizeH() {
        return getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo5132a() {
        Debuger.m5499a(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: b */
    public Bitmap mo5129b() {
        Debuger.m5499a(getClass().getSimpleName() + " not support initCoverHigh now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5131a(GSYVideoShotListener eVar, boolean z) {
        Debuger.m5499a(getClass().getSimpleName() + " not support taskShotPic now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5130a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        Debuger.m5499a(getClass().getSimpleName() + " not support saveFrame now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: c */
    public void mo5128c() {
        Debuger.m5499a(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: d */
    public void mo5127d() {
        Debuger.m5499a(getClass().getSimpleName() + " not support onRenderPause now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: e */
    public void mo5126e() {
        Debuger.m5499a(getClass().getSimpleName() + " not support releaseRenderAll now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderMode(int i) {
        Debuger.m5499a(getClass().getSimpleName() + " not support setRenderMode now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderTransform(Matrix matrix) {
        Debuger.m5499a(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender aVar) {
        Debuger.m5499a(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.m5499a(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6753a aVar) {
        Debuger.m5499a(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setVideoParamsListener(MeasureHelper.AbstractC6741a aVar) {
        this.f34047b = aVar;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoWidth() {
        MeasureHelper.AbstractC6741a aVar = this.f34047b;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoHeight() {
        MeasureHelper.AbstractC6741a aVar = this.f34047b;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarNum() {
        MeasureHelper.AbstractC6741a aVar = this.f34047b;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarDen() {
        MeasureHelper.AbstractC6741a aVar = this.f34047b;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: a */
    public static GSYSurfaceView m5145a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.AbstractC6741a aVar) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYSurfaceView gSYSurfaceView = new GSYSurfaceView(context);
        gSYSurfaceView.setIGSYSurfaceListener(cVar);
        gSYSurfaceView.setVideoParamsListener(aVar);
        gSYSurfaceView.setRotation(i);
        GSYRenderView.m5208a(viewGroup, gSYSurfaceView);
        return gSYSurfaceView;
    }
}
