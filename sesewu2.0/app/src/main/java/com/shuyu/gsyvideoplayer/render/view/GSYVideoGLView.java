package com.shuyu.gsyvideoplayer.render.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;
import java.util.Objects;
import tencent.p047ar.GSYRenderView;
import tencent.p078br.NoEffect;
import tencent.p110cr.AbstractC1438b;
import tencent.p110cr.GSYVideoGLViewSimpleRender;
import tencent.p142dr.IGSYRenderView;
import tencent.p174er.GLSurfaceListener;
import tencent.p174er.GSYVideoGLRenderErrorListener;
import tencent.p174er.IGSYSurfaceListener;
import tencent.p763xq.GSYVideoShotListener;
import tencent.p763xq.GSYVideoShotSaveListener;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class GSYVideoGLView extends GLSurfaceView implements GLSurfaceListener, IGSYRenderView, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    public AbstractC1438b f3388a;

    /* renamed from: c */
    public MeasureHelper.MeasureFormVideoParamsListener f3390c;

    /* renamed from: d */
    public MeasureHelper f3391d;

    /* renamed from: e */
    public GLSurfaceListener f3392e;

    /* renamed from: f */
    public IGSYSurfaceListener f3393f;

    /* renamed from: g */
    public float[] f3394g;

    /* renamed from: b */
    public AbstractC0564c f3389b = new NoEffect();

    /* renamed from: h */
    public int f3395h = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes.dex */
    public class C0562a implements GSYVideoShotListener {

        /* renamed from: a */
        public final /* synthetic */ GSYVideoShotSaveListener f3396a;

        /* renamed from: b */
        public final /* synthetic */ File f3397b;

        public C0562a(GSYVideoGLView gSYVideoGLView, GSYVideoShotSaveListener gVar, File file) {
            this.f3396a = gVar;
            this.f3397b = file;
        }

        /* renamed from: a */
        public void m11312a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f3396a.result(false, this.f3397b);
                return;
            }
            FileUtils.saveBitmap(bitmap, this.f3397b);
            this.f3396a.result(true, this.f3397b);
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$b */
    /* loaded from: classes.dex */
    public static class C0563b implements GSYVideoGLRenderErrorListener {

        /* renamed from: a */
        public final /* synthetic */ Context f3398a;

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f3399b;

        /* renamed from: c */
        public final /* synthetic */ int f3400c;

        /* renamed from: d */
        public final /* synthetic */ IGSYSurfaceListener f3401d;

        /* renamed from: e */
        public final /* synthetic */ MeasureHelper.MeasureFormVideoParamsListener f3402e;

        /* renamed from: f */
        public final /* synthetic */ int f3403f;

        public C0563b(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, int i2) {
            this.f3398a = context;
            this.f3399b = viewGroup;
            this.f3400c = i;
            this.f3401d = cVar;
            this.f3402e = measureFormVideoParamsListener;
            this.f3403f = i2;
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$c */
    /* loaded from: classes.dex */
    public interface AbstractC0564c {
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m11314f(context);
    }

    /* renamed from: e */
    public static GSYVideoGLView m11315e(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, AbstractC0564c cVar2, float[] fArr, AbstractC1438b bVar, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (bVar != null) {
            gSYVideoGLView.setCustomRenderer(bVar);
        }
        gSYVideoGLView.setEffect(cVar2);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(cVar);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.setRenderer(gSYVideoGLView.f3388a);
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new C0563b(context, viewGroup, i, cVar, measureFormVideoParamsListener, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        GSYRenderView.m9853a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo9026a() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: b */
    public void mo9025b(GSYVideoShotListener fVar, boolean z) {
        if (fVar != null) {
            GSYVideoGLViewSimpleRender cVar = (GSYVideoGLViewSimpleRender) this.f3388a;
            cVar.f7071w = fVar;
            cVar.f7047a = z;
            cVar.f7068t = true;
        }
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: c */
    public void mo9024c() {
        requestLayout();
        onResume();
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: d */
    public void mo9023d(File file, boolean z, GSYVideoShotSaveListener gVar) {
        C0562a aVar = new C0562a(this, gVar, file);
        GSYVideoGLViewSimpleRender cVar = (GSYVideoGLViewSimpleRender) this.f3388a;
        cVar.f7071w = aVar;
        cVar.f7047a = z;
        cVar.f7068t = true;
    }

    /* renamed from: f */
    public final void m11314f(Context context) {
        setEGLContextClientVersion(2);
        this.f3388a = new GSYVideoGLViewSimpleRender();
        this.f3391d = new MeasureHelper(this, this);
        this.f3388a.f7049c = this;
    }

    /* renamed from: g */
    public void m11313g() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3390c;
        if (measureFormVideoParamsListener != null && this.f3395h == 1) {
            try {
                measureFormVideoParamsListener.getCurrentVideoWidth();
                this.f3390c.getCurrentVideoHeight();
                AbstractC1438b bVar = this.f3388a;
                if (bVar != null) {
                    bVar.f7052f = this.f3391d.getMeasuredWidth();
                    this.f3388a.f7053g = this.f3391d.getMeasuredHeight();
                    Objects.requireNonNull(this.f3388a);
                    Objects.requireNonNull(this.f3388a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3390c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3390c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC0564c getEffect() {
        return this.f3389b;
    }

    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f3393f;
    }

    public float[] getMVPMatrix() {
        return this.f3394g;
    }

    public int getMode() {
        return this.f3395h;
    }

    @Override // tencent.p142dr.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public AbstractC1438b getRenderer() {
        return this.f3388a;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3390c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3390c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f3395h == 1) {
            super.onMeasure(i, i2);
            this.f3391d.prepareMeasure(i, i2, (int) getRotation());
            m11313g();
            return;
        }
        this.f3391d.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f3391d.getMeasuredWidth(), this.f3391d.getMeasuredHeight());
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        int i;
        super.onResume();
        AbstractC1438b bVar = this.f3388a;
        if (bVar != null && (i = bVar.f7052f) != 0 && bVar.f7053g != 0) {
            Matrix.scaleM(bVar.f7050d, 0, i / bVar.f7049c.getWidth(), bVar.f7053g / bVar.f7049c.getHeight(), 1.0f);
        }
    }

    public void setCustomRenderer(AbstractC1438b bVar) {
        this.f3388a = bVar;
        bVar.f7049c = this;
        m11313g();
    }

    public void setEffect(AbstractC0564c cVar) {
        if (cVar != null) {
            this.f3389b = cVar;
            GSYVideoGLViewSimpleRender cVar2 = (GSYVideoGLViewSimpleRender) this.f3388a;
            if (cVar != null) {
                cVar2.f7072x = cVar;
            }
            cVar2.f7054h = true;
            cVar2.f7055i = true;
        }
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setGLEffectFilter(AbstractC0564c cVar) {
        setEffect(cVar);
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setGLRenderer(AbstractC1438b bVar) {
        setCustomRenderer(bVar);
    }

    public void setGSYVideoGLRenderErrorListener(GSYVideoGLRenderErrorListener bVar) {
        this.f3388a.f7056j = bVar;
    }

    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setOnGSYSurfaceListener(this);
        this.f3393f = cVar;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f3394g = fArr;
            this.f3388a.f7050d = fArr;
        }
    }

    public void setMode(int i) {
        this.f3395h = i;
    }

    public void setOnGSYSurfaceListener(GLSurfaceListener aVar) {
        this.f3392e = aVar;
        this.f3388a.f7048b = aVar;
    }

    @Override // android.opengl.GLSurfaceView, tencent.p142dr.IGSYRenderView
    public void setRenderMode(int i) {
        setMode(i);
    }

    public void setRenderTransform(android.graphics.Matrix matrix) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f3390c = measureFormVideoParamsListener;
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11314f(context);
    }
}
