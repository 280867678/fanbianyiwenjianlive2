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
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p295f.GSYVideoShotSaveListener;
import p067e.p291s.p292a.p298i.GSYRenderView;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender;
import p067e.p291s.p292a.p298i.p301d.IGSYRenderView;
import p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener;

/* loaded from: classes2.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, IGSYRenderView, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: b */
    public IGSYSurfaceListener f4518b;

    /* renamed from: c */
    public MeasureHelper.MeasureFormVideoParamsListener f4519c;

    /* renamed from: d */
    public MeasureHelper f4520d;

    /* renamed from: e */
    public Surface f4521e;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYTextureView$a */
    /* loaded from: classes2.dex */
    public class C1835a implements GSYVideoShotListener {

        /* renamed from: a */
        public final /* synthetic */ GSYVideoShotSaveListener f4522a;

        /* renamed from: b */
        public final /* synthetic */ File f4523b;

        public C1835a(GSYTextureView gSYTextureView, GSYVideoShotSaveListener fVar, File file) {
            this.f4522a = fVar;
            this.f4523b = file;
        }

        @Override // p067e.p291s.p292a.p295f.GSYVideoShotListener
        /* renamed from: a */
        public void mo4672a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f4522a.result(false, this.f4523b);
                return;
            }
            FileUtils.saveBitmap(bitmap, this.f4523b);
            this.f4522a.result(true, this.f4523b);
        }
    }

    public GSYTextureView(Context context) {
        super(context);
        m18478c();
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo4587a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: b */
    public void mo4584b() {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support onRenderResume now");
    }

    /* renamed from: c */
    public final void m18478c() {
        this.f4520d = new MeasureHelper(this, this);
    }

    /* renamed from: d */
    public Bitmap m18477d() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4519c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4519c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f4518b;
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4519c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4519c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f4520d.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f4520d.getMeasuredWidth(), this.f4520d.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f4521e = new Surface(surfaceTexture);
        IGSYSurfaceListener cVar = this.f4518b;
        if (cVar != null) {
            cVar.onSurfaceAvailable(this.f4521e);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f4518b;
        if (cVar == null) {
            return true;
        }
        cVar.onSurfaceDestroyed(this.f4521e);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        IGSYSurfaceListener cVar = this.f4518b;
        if (cVar != null) {
            cVar.onSurfaceSizeChanged(this.f4521e, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f4518b;
        if (cVar != null) {
            cVar.onSurfaceUpdated(this.f4521e);
        }
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLEffectFilter(GSYVideoGLView.AbstractC1838c cVar) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender aVar) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setSurfaceTextureListener(this);
        this.f4518b = cVar;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setRenderMode(int i) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f4519c = measureFormVideoParamsListener;
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18478c();
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public void mo4586a(GSYVideoShotListener eVar, boolean z) {
        if (z) {
            eVar.mo4672a(m18477d());
        } else {
            eVar.mo4672a(mo4587a());
        }
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public void mo4585a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        C1835a aVar = new C1835a(this, fVar, file);
        if (z) {
            aVar.mo4672a(m18477d());
        } else {
            aVar.mo4672a(mo4587a());
        }
    }

    /* renamed from: a */
    public static GSYTextureView m18479a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(cVar);
        gSYTextureView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYTextureView.setRotation(i);
        GSYRenderView.m4626a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }
}
