package com.shuyu.gsyvideoplayer.render.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;
import tencent.p110cr.AbstractC1438b;
import tencent.p142dr.IGSYRenderView;
import tencent.p174er.IGSYSurfaceListener;
import tencent.p763xq.GSYVideoShotListener;
import tencent.p763xq.GSYVideoShotSaveListener;

/* loaded from: classes.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, IGSYRenderView, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: f */
    public static final /* synthetic */ int f3382f = 0;

    /* renamed from: a */
    public IGSYSurfaceListener f3383a;

    /* renamed from: b */
    public MeasureHelper.MeasureFormVideoParamsListener f3384b;

    /* renamed from: c */
    public MeasureHelper f3385c = new MeasureHelper(this, this);

    /* renamed from: d */
    public SurfaceTexture f3386d;

    /* renamed from: e */
    public Surface f3387e;

    public GSYTextureView(Context context) {
        super(context);
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo9026a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: b */
    public void mo9025b(GSYVideoShotListener fVar, boolean z) {
        if (z) {
            ((GSYVideoGLView.C0562a) fVar).m11312a(getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888)));
            return;
        }
        ((GSYVideoGLView.C0562a) fVar).m11312a(mo9026a());
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: c */
    public void mo9024c() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // tencent.p142dr.IGSYRenderView
    /* renamed from: d */
    public void mo9023d(File file, boolean z, GSYVideoShotSaveListener gVar) {
        if (z) {
            Bitmap bitmap = getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
            if (bitmap == null) {
                gVar.result(false, file);
                return;
            }
            FileUtils.saveBitmap(bitmap, file);
            gVar.result(true, file);
            return;
        }
        Bitmap a = mo9026a();
        if (a == null) {
            gVar.result(false, file);
            return;
        }
        FileUtils.saveBitmap(a, file);
        gVar.result(true, file);
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3384b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3384b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f3383a;
    }

    @Override // tencent.p142dr.IGSYRenderView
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3384b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3384b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f3385c.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f3385c.getMeasuredWidth(), this.f3385c.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (GSYVideoType.isMediaCodecTexture()) {
            SurfaceTexture surfaceTexture2 = this.f3386d;
            if (surfaceTexture2 == null) {
                this.f3386d = surfaceTexture;
                this.f3387e = new Surface(surfaceTexture);
            } else {
                setSurfaceTexture(surfaceTexture2);
            }
            IGSYSurfaceListener cVar = this.f3383a;
            if (cVar != null) {
                cVar.onSurfaceAvailable(this.f3387e);
                return;
            }
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        this.f3387e = surface;
        IGSYSurfaceListener cVar2 = this.f3383a;
        if (cVar2 != null) {
            cVar2.onSurfaceAvailable(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f3383a;
        if (cVar != null) {
            cVar.onSurfaceDestroyed(this.f3387e);
        }
        return !GSYVideoType.isMediaCodecTexture() || this.f3386d == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        IGSYSurfaceListener cVar = this.f3383a;
        if (cVar != null) {
            cVar.onSurfaceSizeChanged(this.f3387e, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        IGSYSurfaceListener cVar = this.f3383a;
        if (cVar != null) {
            cVar.onSurfaceUpdated(this.f3387e);
        }
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setGLEffectFilter(GSYVideoGLView.AbstractC0564c cVar) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setGLRenderer(AbstractC1438b bVar) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setSurfaceTextureListener(this);
        this.f3383a = cVar;
    }

    @Override // tencent.p142dr.IGSYRenderView
    public void setRenderMode(int i) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f3384b = measureFormVideoParamsListener;
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
