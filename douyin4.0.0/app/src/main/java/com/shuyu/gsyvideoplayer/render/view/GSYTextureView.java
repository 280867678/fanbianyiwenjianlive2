package com.shuyu.gsyvideoplayer.render.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.C6721d;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener;
import java.io.File;

/* loaded from: classes2.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, MeasureHelper.AbstractC6741a, IGSYRenderView {

    /* renamed from: a */
    private IGSYSurfaceListener f34049a;

    /* renamed from: b */
    private MeasureHelper.AbstractC6741a f34050b;

    /* renamed from: c */
    private MeasureHelper f34051c;

    /* renamed from: d */
    private Surface f34052d;

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public GSYTextureView(Context context) {
        super(context);
        m5142f();
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5142f();
    }

    /* renamed from: f */
    private void m5142f() {
        this.f34051c = new MeasureHelper(this, this);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f34051c.m5287a(i, i2, (int) getRotation());
        setMeasuredDimension(this.f34051c.m5286b(), this.f34051c.m5283c());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f34052d = new Surface(surfaceTexture);
        IGSYSurfaceListener cVar = this.f34049a;
        if (cVar != null) {
            cVar.mo5063b(this.f34052d);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        IGSYSurfaceListener cVar = this.f34049a;
        if (cVar != null) {
            cVar.mo5067a(this.f34052d, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f34049a;
        if (cVar == null) {
            return true;
        }
        cVar.mo5062c(this.f34052d);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f34049a;
        if (cVar != null) {
            cVar.mo5068a(this.f34052d);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f34049a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setSurfaceTextureListener(this);
        this.f34049a = cVar;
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
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: b */
    public Bitmap mo5129b() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5131a(GSYVideoShotListener eVar, boolean z) {
        if (z) {
            eVar.mo5134a(mo5129b());
        } else {
            eVar.mo5134a(mo5132a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5130a(final File file, boolean z, final GSYVideoShotSaveListener fVar) {
        GSYVideoShotListener eVar = new GSYVideoShotListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYTextureView.1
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
        };
        if (z) {
            eVar.mo5134a(mo5129b());
        } else {
            eVar.mo5134a(mo5132a());
        }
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
        setTransform(matrix);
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
        this.f34050b = aVar;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoWidth() {
        MeasureHelper.AbstractC6741a aVar = this.f34050b;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoHeight() {
        MeasureHelper.AbstractC6741a aVar = this.f34050b;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarNum() {
        MeasureHelper.AbstractC6741a aVar = this.f34050b;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarDen() {
        MeasureHelper.AbstractC6741a aVar = this.f34050b;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: a */
    public static GSYTextureView m5143a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.AbstractC6741a aVar) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(cVar);
        gSYTextureView.setVideoParamsListener(aVar);
        gSYTextureView.setRotation(i);
        GSYRenderView.m5208a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }
}
