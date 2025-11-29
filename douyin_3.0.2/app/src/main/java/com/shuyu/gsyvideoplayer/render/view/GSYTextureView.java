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
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p296f.C5649d;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener;
import java.io.File;

/* loaded from: classes2.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, MeasureHelper.AbstractC5669a, IGSYRenderView {

    /* renamed from: a */
    private IGSYSurfaceListener f30416a;

    /* renamed from: b */
    private MeasureHelper.AbstractC5669a f30417b;

    /* renamed from: c */
    private MeasureHelper f30418c;

    /* renamed from: d */
    private Surface f30419d;

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public GSYTextureView(Context context) {
        super(context);
        m5221f();
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5221f();
    }

    /* renamed from: f */
    private void m5221f() {
        this.f30418c = new MeasureHelper(this, this);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f30418c.m5366a(i, i2, (int) getRotation());
        setMeasuredDimension(this.f30418c.m5365b(), this.f30418c.m5362c());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f30419d = new Surface(surfaceTexture);
        IGSYSurfaceListener cVar = this.f30416a;
        if (cVar != null) {
            cVar.mo5144b(this.f30419d);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        IGSYSurfaceListener cVar = this.f30416a;
        if (cVar != null) {
            cVar.mo5148a(this.f30419d, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f30416a;
        if (cVar == null) {
            return true;
        }
        cVar.mo5143c(this.f30419d);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f30416a;
        if (cVar != null) {
            cVar.mo4447a(this.f30419d);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f30416a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setSurfaceTextureListener(this);
        this.f30416a = cVar;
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
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: b */
    public Bitmap mo5208b() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5210a(GSYVideoShotListener eVar, boolean z) {
        if (z) {
            eVar.mo5213a(mo5208b());
        } else {
            eVar.mo5213a(mo5211a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo5209a(final File file, boolean z, final GSYVideoShotSaveListener fVar) {
        GSYVideoShotListener eVar = new GSYVideoShotListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYTextureView.1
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
        };
        if (z) {
            eVar.mo5213a(mo5208b());
        } else {
            eVar.mo5213a(mo5211a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: c */
    public void mo5207c() {
        Debuger.m5578a(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: d */
    public void mo5206d() {
        Debuger.m5578a(getClass().getSimpleName() + " not support onRenderPause now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: e */
    public void mo5205e() {
        Debuger.m5578a(getClass().getSimpleName() + " not support releaseRenderAll now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderMode(int i) {
        Debuger.m5578a(getClass().getSimpleName() + " not support setRenderMode now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender aVar) {
        Debuger.m5578a(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.m5578a(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLEffectFilter(GSYVideoGLView.AbstractC5681a aVar) {
        Debuger.m5578a(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setVideoParamsListener(MeasureHelper.AbstractC5669a aVar) {
        this.f30417b = aVar;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoWidth() {
        MeasureHelper.AbstractC5669a aVar = this.f30417b;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoHeight() {
        MeasureHelper.AbstractC5669a aVar = this.f30417b;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getVideoSarNum() {
        MeasureHelper.AbstractC5669a aVar = this.f30417b;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getVideoSarDen() {
        MeasureHelper.AbstractC5669a aVar = this.f30417b;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: a */
    public static GSYTextureView m5222a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.AbstractC5669a aVar) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(cVar);
        gSYTextureView.setVideoParamsListener(aVar);
        gSYTextureView.setRotation(i);
        GSYRenderView.m5287a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }
}
