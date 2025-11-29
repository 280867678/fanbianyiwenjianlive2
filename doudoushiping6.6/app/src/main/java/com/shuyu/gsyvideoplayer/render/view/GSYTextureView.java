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
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11649f;
import com.shuyu.gsyvideoplayer.render.C11683a;
import com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* loaded from: classes5.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, AbstractC11718a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC11721c f39925a;

    /* renamed from: b */
    private MeasureHelper.MeasureFormVideoParamsListener f39926b;

    /* renamed from: c */
    private MeasureHelper f39927c;

    /* renamed from: d */
    private Surface f39928d;

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public View getRenderView() {
        return this;
    }

    public GSYTextureView(Context context) {
        super(context);
        m32918f();
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32918f();
    }

    /* renamed from: f */
    private void m32918f() {
        this.f39927c = new MeasureHelper(this, this);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f39927c.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f39927c.getMeasuredWidth(), this.f39927c.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f39928d = new Surface(surfaceTexture);
        AbstractC11721c cVar = this.f39925a;
        if (cVar != null) {
            cVar.onSurfaceAvailable(this.f39928d);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        AbstractC11721c cVar = this.f39925a;
        if (cVar != null) {
            cVar.onSurfaceSizeChanged(this.f39928d, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        AbstractC11721c cVar = this.f39925a;
        if (cVar == null) {
            return true;
        }
        cVar.onSurfaceDestroyed(this.f39928d);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        AbstractC11721c cVar = this.f39925a;
        if (cVar != null) {
            cVar.onSurfaceUpdated(this.f39928d);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public AbstractC11721c getIGSYSurfaceListener() {
        return this.f39925a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setIGSYSurfaceListener(AbstractC11721c cVar) {
        setSurfaceTextureListener(this);
        this.f39925a = cVar;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public int getSizeH() {
        return getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: a */
    public Bitmap mo32909a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: b */
    public Bitmap mo32906b() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: a */
    public void mo32908a(AbstractC11648e eVar, boolean z) {
        if (z) {
            eVar.mo32911a(mo32906b());
        } else {
            eVar.mo32911a(mo32909a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: a */
    public void mo32907a(final File file, boolean z, final AbstractC11649f fVar) {
        AbstractC11648e eVar = new AbstractC11648e() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYTextureView.1
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11648e
            /* renamed from: a */
            public void mo32911a(Bitmap bitmap) {
                if (bitmap == null) {
                    fVar.result(false, file);
                    return;
                }
                FileUtils.saveBitmapForGifFrame(bitmap, file);
                fVar.result(true, file);
            }
        };
        if (z) {
            eVar.mo32911a(mo32906b());
        } else {
            eVar.mo32911a(mo32909a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: c */
    public void mo32905c() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: d */
    public void mo32904d() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderPause now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: e */
    public void mo32903e() {
        Debuger.printfLog(getClass().getSimpleName() + " not support releaseRenderAll now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setRenderMode(int i) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderMode now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setGLRenderer(AbstractC11710a aVar) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC11717a aVar) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f39926b = measureFormVideoParamsListener;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39926b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39926b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39926b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39926b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: a */
    public static GSYTextureView m32919a(Context context, ViewGroup viewGroup, int i, AbstractC11721c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(cVar);
        gSYTextureView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYTextureView.setRotation(i);
        C11683a.m32984a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }
}
