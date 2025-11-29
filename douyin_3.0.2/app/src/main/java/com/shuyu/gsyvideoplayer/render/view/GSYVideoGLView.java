package com.shuyu.gsyvideoplayer.render.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p296f.C5649d;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p298a.NoEffect;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewSimpleRender;
import com.shuyu.gsyvideoplayer.render.view.p300a.GLSurfaceListener;
import com.shuyu.gsyvideoplayer.render.view.p300a.GSYVideoGLRenderErrorListener;
import com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLView extends GLSurfaceView implements MeasureHelper.AbstractC5669a, IGSYRenderView, GLSurfaceListener {

    /* renamed from: a */
    public static final int f30423a = 0;

    /* renamed from: b */
    public static final int f30424b = 1;

    /* renamed from: c */
    private static final String f30425c = "com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView";

    /* renamed from: d */
    private GSYVideoGLViewBaseRender f30426d;

    /* renamed from: e */
    private Context f30427e;

    /* renamed from: g */
    private MeasureHelper.AbstractC5669a f30429g;

    /* renamed from: h */
    private MeasureHelper f30430h;

    /* renamed from: i */
    private GLSurfaceListener f30431i;

    /* renamed from: j */
    private IGSYSurfaceListener f30432j;

    /* renamed from: k */
    private float[] f30433k;

    /* renamed from: f */
    private AbstractC5681a f30428f = new NoEffect();

    /* renamed from: l */
    private int f30434l = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5681a {
        /* renamed from: a */
        String mo5212a(GLSurfaceView gLSurfaceView);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m5220a(context);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5220a(context);
    }

    /* renamed from: a */
    private void m5220a(Context context) {
        this.f30427e = context;
        setEGLContextClientVersion(2);
        this.f30426d = new GSYVideoGLViewSimpleRender();
        this.f30430h = new MeasureHelper(this, this);
        this.f30426d.m5257a((GLSurfaceView) this);
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        GSYVideoGLViewBaseRender aVar = this.f30426d;
        if (aVar != null) {
            aVar.mo5261a();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f30434l == 1) {
            super.onMeasure(i, i2);
            this.f30430h.m5366a(i, i2, (int) getRotation());
            m5217f();
            return;
        }
        this.f30430h.m5366a(i, i2, (int) getRotation());
        setMeasuredDimension(this.f30430h.m5365b(), this.f30430h.m5362c());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f30432j;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setOnGSYSurfaceListener(this);
        this.f30432j = cVar;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p300a.GLSurfaceListener
    /* renamed from: a */
    public void mo5204a(Surface surface) {
        IGSYSurfaceListener cVar = this.f30432j;
        if (cVar != null) {
            cVar.mo5144b(surface);
        }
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
    public Bitmap mo5211a() {
        Debuger.m5578a(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: b */
    public Bitmap mo5208b() {
        Debuger.m5578a(getClass().getSimpleName() + " not support initCoverHigh now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5210a(GSYVideoShotListener eVar, boolean z) {
        if (eVar != null) {
            m5218b(eVar, z);
            m5215h();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5209a(final File file, boolean z, final GSYVideoShotSaveListener fVar) {
        m5218b(new GSYVideoShotListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.1
            @Override // com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener
            /* renamed from: a */
            public void mo5213a(Bitmap bitmap) {
                if (bitmap == null) {
                    fVar.mo5453a(false, file);
                    return;
                }
                C5649d.m5568a(bitmap, file);
                fVar.mo5453a(true, file);
            }
        }, z);
        m5215h();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: c */
    public void mo5207c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: d */
    public void mo5206d() {
        requestLayout();
        onPause();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: e */
    public void mo5205e() {
        requestLayout();
        m5214i();
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderMode(int i) {
        setMode(i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderTransform(Matrix matrix) {
        Debuger.m5578a(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender aVar) {
        setCustomRenderer(aVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLEffectFilter(AbstractC5681a aVar) {
        setEffect(aVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setVideoParamsListener(MeasureHelper.AbstractC5669a aVar) {
        this.f30429g = aVar;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoWidth() {
        MeasureHelper.AbstractC5669a aVar = this.f30429g;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoHeight() {
        MeasureHelper.AbstractC5669a aVar = this.f30429g;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getVideoSarNum() {
        MeasureHelper.AbstractC5669a aVar = this.f30429g;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getVideoSarDen() {
        MeasureHelper.AbstractC5669a aVar = this.f30429g;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: f */
    protected void m5217f() {
        MeasureHelper.AbstractC5669a aVar = this.f30429g;
        if (aVar != null && this.f30434l == 1) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.f30429g.getCurrentVideoHeight();
                if (this.f30426d != null) {
                    this.f30426d.m5260a(this.f30430h.m5365b());
                    this.f30426d.m5250b(this.f30430h.m5362c());
                    this.f30426d.m5248c(currentVideoWidth);
                    this.f30426d.m5247d(currentVideoHeight);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public void m5216g() {
        setRenderer(this.f30426d);
    }

    public void setGSYVideoGLRenderErrorListener(GSYVideoGLRenderErrorListener bVar) {
        this.f30426d.m5254a(bVar);
    }

    public void setCustomRenderer(GSYVideoGLViewBaseRender aVar) {
        this.f30426d = aVar;
        this.f30426d.m5257a((GLSurfaceView) this);
        m5217f();
    }

    public void setOnGSYSurfaceListener(GLSurfaceListener aVar) {
        this.f30431i = aVar;
        this.f30426d.m5255a(this.f30431i);
    }

    public void setEffect(AbstractC5681a aVar) {
        if (aVar != null) {
            this.f30428f = aVar;
            this.f30426d.mo5241a(this.f30428f);
        }
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f30433k = fArr;
            this.f30426d.m5251a(fArr);
        }
    }

    /* renamed from: h */
    public void m5215h() {
        this.f30426d.mo5238d();
    }

    /* renamed from: b */
    public void m5218b(GSYVideoShotListener eVar, boolean z) {
        this.f30426d.mo5242a(eVar, z);
    }

    public int getMode() {
        return this.f30434l;
    }

    public void setMode(int i) {
        this.f30434l = i;
    }

    /* renamed from: i */
    public void m5214i() {
        GSYVideoGLViewBaseRender aVar = this.f30426d;
        if (aVar != null) {
            aVar.mo5239b();
        }
    }

    public GSYVideoGLViewBaseRender getRenderer() {
        return this.f30426d;
    }

    public AbstractC5681a getEffect() {
        return this.f30428f;
    }

    public float[] getMVPMatrix() {
        return this.f30433k;
    }

    /* renamed from: a */
    public static GSYVideoGLView m5219a(final Context context, final ViewGroup viewGroup, final int i, final IGSYSurfaceListener cVar, final MeasureHelper.AbstractC5669a aVar, AbstractC5681a aVar2, float[] fArr, GSYVideoGLViewBaseRender aVar3, final int i2) {
        AbstractC5681a aVar4;
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (aVar3 != null) {
            gSYVideoGLView.setCustomRenderer(aVar3);
            aVar4 = aVar2;
        } else {
            aVar4 = aVar2;
        }
        gSYVideoGLView.setEffect(aVar4);
        gSYVideoGLView.setVideoParamsListener(aVar);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(cVar);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m5216g();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new GSYVideoGLRenderErrorListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.2
            @Override // com.shuyu.gsyvideoplayer.render.view.p300a.GSYVideoGLRenderErrorListener
            /* renamed from: a */
            public void mo5203a(GSYVideoGLViewBaseRender aVar5, String str, int i3, boolean z) {
                if (z) {
                    GSYVideoGLView.m5219a(context, viewGroup, i, cVar, aVar, aVar5.mo5237e(), aVar5.m5249c(), aVar5, i2);
                }
            }
        });
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        GSYRenderView.m5287a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
