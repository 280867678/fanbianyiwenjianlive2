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
import e.s.a.f.e;
import e.s.a.f.f;
import e.s.a.i.d.a;
import e.s.a.i.d.b.c;
import java.io.File;

/* loaded from: classes2.dex */
public class GSYSurfaceView extends SurfaceView implements SurfaceHolder.Callback2, a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: b  reason: collision with root package name */
    public c f3039b;

    /* renamed from: c  reason: collision with root package name */
    public MeasureHelper.MeasureFormVideoParamsListener f3040c;

    /* renamed from: d  reason: collision with root package name */
    public MeasureHelper f3041d;

    public GSYSurfaceView(Context context) {
        super(context);
        c();
    }

    @Override // e.s.a.i.d.a
    public Bitmap a() {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // e.s.a.i.d.a
    public void b() {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support onRenderResume now");
    }

    public final void c() {
        this.f3041d = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3040c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3040c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public c getIGSYSurfaceListener() {
        return this.f3039b;
    }

    @Override // e.s.a.i.d.a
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3040c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3040c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i2, int i3) {
        this.f3041d.prepareMeasure(i2, i3, (int) getRotation());
        setMeasuredDimension(this.f3041d.getMeasuredWidth(), this.f3041d.getMeasuredHeight());
    }

    @Override // e.s.a.i.d.a
    public void setGLEffectFilter(GSYVideoGLView.c cVar) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // e.s.a.i.d.a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // e.s.a.i.d.a
    public void setGLRenderer(e.s.a.i.c.a aVar) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(c cVar) {
        getHolder().addCallback(this);
        this.f3039b = cVar;
    }

    @Override // e.s.a.i.d.a
    public void setRenderMode(int i2) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f3040c = measureFormVideoParamsListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        c cVar = this.f3039b;
        if (cVar != null) {
            cVar.onSurfaceSizeChanged(surfaceHolder.getSurface(), i3, i4);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        c cVar = this.f3039b;
        if (cVar != null) {
            cVar.onSurfaceAvailable(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        c cVar = this.f3039b;
        if (cVar != null) {
            cVar.onSurfaceDestroyed(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // e.s.a.i.d.a
    public void a(e eVar, boolean z) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support taskShotPic now");
    }

    public GSYSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    @Override // e.s.a.i.d.a
    public void a(File file, boolean z, f fVar) {
        Debuger.printfLog(GSYSurfaceView.class.getSimpleName() + " not support saveFrame now");
    }

    public static GSYSurfaceView a(Context context, ViewGroup viewGroup, int i2, c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYSurfaceView gSYSurfaceView = new GSYSurfaceView(context);
        gSYSurfaceView.setIGSYSurfaceListener(cVar);
        gSYSurfaceView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYSurfaceView.setRotation(i2);
        e.s.a.i.a.a(viewGroup, gSYSurfaceView);
        return gSYSurfaceView;
    }
}
