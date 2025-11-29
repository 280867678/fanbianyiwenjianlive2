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
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.C6721d;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p327a.NoEffect;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewSimpleRender;
import com.shuyu.gsyvideoplayer.render.view.p329a.GLSurfaceListener;
import com.shuyu.gsyvideoplayer.render.view.p329a.GSYVideoGLRenderErrorListener;
import com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLView extends GLSurfaceView implements MeasureHelper.AbstractC6741a, IGSYRenderView, GLSurfaceListener {

    /* renamed from: a */
    public static final int f34056a = 0;

    /* renamed from: b */
    public static final int f34057b = 1;

    /* renamed from: c */
    private static final String f34058c = "com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView";

    /* renamed from: d */
    private GSYVideoGLViewBaseRender f34059d;

    /* renamed from: e */
    private Context f34060e;

    /* renamed from: g */
    private MeasureHelper.AbstractC6741a f34062g;

    /* renamed from: h */
    private MeasureHelper f34063h;

    /* renamed from: i */
    private GLSurfaceListener f34064i;

    /* renamed from: j */
    private IGSYSurfaceListener f34065j;

    /* renamed from: k */
    private float[] f34066k;

    /* renamed from: f */
    private AbstractC6753a f34061f = new NoEffect();

    /* renamed from: l */
    private int f34067l = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6753a {
        /* renamed from: a */
        String mo5133a(GLSurfaceView gLSurfaceView);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m5141a(context);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5141a(context);
    }

    /* renamed from: a */
    private void m5141a(Context context) {
        this.f34060e = context;
        setEGLContextClientVersion(2);
        this.f34059d = new GSYVideoGLViewSimpleRender();
        this.f34063h = new MeasureHelper(this, this);
        this.f34059d.m5178a((GLSurfaceView) this);
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        GSYVideoGLViewBaseRender aVar = this.f34059d;
        if (aVar != null) {
            aVar.mo5182a();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f34067l == 1) {
            super.onMeasure(i, i2);
            this.f34063h.m5287a(i, i2, (int) getRotation());
            m5138f();
            return;
        }
        this.f34063h.m5287a(i, i2, (int) getRotation());
        setMeasuredDimension(this.f34063h.m5286b(), this.f34063h.m5283c());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f34065j;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setOnGSYSurfaceListener(this);
        this.f34065j = cVar;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p329a.GLSurfaceListener
    /* renamed from: a */
    public void mo5125a(Surface surface) {
        IGSYSurfaceListener cVar = this.f34065j;
        if (cVar != null) {
            cVar.mo5063b(surface);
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
        if (eVar != null) {
            m5139b(eVar, z);
            m5136h();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5130a(final File file, boolean z, final GSYVideoShotSaveListener fVar) {
        m5139b(new GSYVideoShotListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.1
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener
            /* renamed from: a */
            public void mo5134a(Bitmap bitmap) {
                if (bitmap == null) {
                    fVar.mo5374a(false, file);
                    return;
                }
                C6721d.m5489a(bitmap, file);
                fVar.mo5374a(true, file);
            }
        }, z);
        m5136h();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: c */
    public void mo5128c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: d */
    public void mo5127d() {
        requestLayout();
        onPause();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: e */
    public void mo5126e() {
        requestLayout();
        m5135i();
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderMode(int i) {
        setMode(i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderTransform(Matrix matrix) {
        Debuger.m5499a(getClass().getSimpleName() + " not support setRenderTransform now");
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
    public void setGLEffectFilter(AbstractC6753a aVar) {
        setEffect(aVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setVideoParamsListener(MeasureHelper.AbstractC6741a aVar) {
        this.f34062g = aVar;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoWidth() {
        MeasureHelper.AbstractC6741a aVar = this.f34062g;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoHeight() {
        MeasureHelper.AbstractC6741a aVar = this.f34062g;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarNum() {
        MeasureHelper.AbstractC6741a aVar = this.f34062g;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarDen() {
        MeasureHelper.AbstractC6741a aVar = this.f34062g;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: f */
    protected void m5138f() {
        MeasureHelper.AbstractC6741a aVar = this.f34062g;
        if (aVar != null && this.f34067l == 1) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.f34062g.getCurrentVideoHeight();
                if (this.f34059d != null) {
                    this.f34059d.m5181a(this.f34063h.m5286b());
                    this.f34059d.m5171b(this.f34063h.m5283c());
                    this.f34059d.m5169c(currentVideoWidth);
                    this.f34059d.m5168d(currentVideoHeight);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public void m5137g() {
        setRenderer(this.f34059d);
    }

    public void setGSYVideoGLRenderErrorListener(GSYVideoGLRenderErrorListener bVar) {
        this.f34059d.m5175a(bVar);
    }

    public void setCustomRenderer(GSYVideoGLViewBaseRender aVar) {
        this.f34059d = aVar;
        this.f34059d.m5178a((GLSurfaceView) this);
        m5138f();
    }

    public void setOnGSYSurfaceListener(GLSurfaceListener aVar) {
        this.f34064i = aVar;
        this.f34059d.m5176a(this.f34064i);
    }

    public void setEffect(AbstractC6753a aVar) {
        if (aVar != null) {
            this.f34061f = aVar;
            this.f34059d.mo5162a(this.f34061f);
        }
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f34066k = fArr;
            this.f34059d.m5172a(fArr);
        }
    }

    /* renamed from: h */
    public void m5136h() {
        this.f34059d.mo5159d();
    }

    /* renamed from: b */
    public void m5139b(GSYVideoShotListener eVar, boolean z) {
        this.f34059d.mo5163a(eVar, z);
    }

    public int getMode() {
        return this.f34067l;
    }

    public void setMode(int i) {
        this.f34067l = i;
    }

    /* renamed from: i */
    public void m5135i() {
        GSYVideoGLViewBaseRender aVar = this.f34059d;
        if (aVar != null) {
            aVar.mo5160b();
        }
    }

    public GSYVideoGLViewBaseRender getRenderer() {
        return this.f34059d;
    }

    public AbstractC6753a getEffect() {
        return this.f34061f;
    }

    public float[] getMVPMatrix() {
        return this.f34066k;
    }

    /* renamed from: a */
    public static GSYVideoGLView m5140a(final Context context, final ViewGroup viewGroup, final int i, final IGSYSurfaceListener cVar, final MeasureHelper.AbstractC6741a aVar, AbstractC6753a aVar2, float[] fArr, GSYVideoGLViewBaseRender aVar3, final int i2) {
        AbstractC6753a aVar4;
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
        gSYVideoGLView.m5137g();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new GSYVideoGLRenderErrorListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.2
            @Override // com.shuyu.gsyvideoplayer.render.view.p329a.GSYVideoGLRenderErrorListener
            /* renamed from: a */
            public void mo5124a(GSYVideoGLViewBaseRender aVar5, String str, int i3, boolean z) {
                if (z) {
                    GSYVideoGLView.m5140a(context, viewGroup, i, cVar, aVar, aVar5.mo5158e(), aVar5.m5170c(), aVar5, i2);
                }
            }
        });
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        GSYRenderView.m5208a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
