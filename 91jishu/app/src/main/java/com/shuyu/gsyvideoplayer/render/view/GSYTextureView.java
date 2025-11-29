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
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6243g;
import com.shuyu.gsyvideoplayer.p361p.C6255a;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* loaded from: classes.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, AbstractC6266a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6269c f25360a;

    /* renamed from: b */
    private MeasureHelper.MeasureFormVideoParamsListener f25361b;

    /* renamed from: c */
    private MeasureHelper f25362c;

    /* renamed from: d */
    private SurfaceTexture f25363d;

    /* renamed from: e */
    private Surface f25364e;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYTextureView$a */
    /* loaded from: classes.dex */
    class C6262a implements AbstractC6242f {

        /* renamed from: a */
        final /* synthetic */ AbstractC6243g f25365a;

        /* renamed from: b */
        final /* synthetic */ File f25366b;

        C6262a(AbstractC6243g abstractC6243g, File file) {
            this.f25365a = abstractC6243g;
            this.f25366b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6242f
        /* renamed from: a */
        public void mo4901a(Bitmap bitmap) {
            AbstractC6243g abstractC6243g;
            boolean z;
            if (bitmap == null) {
                abstractC6243g = this.f25365a;
                z = false;
            } else {
                FileUtils.saveBitmap(bitmap, this.f25366b);
                abstractC6243g = this.f25365a;
                z = true;
            }
            abstractC6243g.result(z, this.f25366b);
        }
    }

    public GSYTextureView(Context context) {
        super(context);
        m4910f();
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4910f();
    }

    /* renamed from: e */
    public static GSYTextureView m4911e(Context context, ViewGroup viewGroup, int i, AbstractC6269c abstractC6269c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(abstractC6269c);
        gSYTextureView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYTextureView.setRotation(i);
        C6255a.m4956a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }

    /* renamed from: f */
    private void m4910f() {
        this.f25362c = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: a */
    public Bitmap mo4899a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: b */
    public void mo4898b(AbstractC6242f abstractC6242f, boolean z) {
        abstractC6242f.mo4901a(z ? m4909g() : mo4899a());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: c */
    public void mo4897c() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: d */
    public void mo4896d(File file, boolean z, AbstractC6243g abstractC6243g) {
        new C6262a(abstractC6243g, file).mo4901a(z ? m4909g() : mo4899a());
    }

    /* renamed from: g */
    public Bitmap m4909g() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25361b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25361b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6269c getIGSYSurfaceListener() {
        return this.f25360a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25361b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25361b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f25362c.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f25362c.getMeasuredWidth(), this.f25362c.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface;
        AbstractC6269c abstractC6269c;
        if (GSYVideoType.isMediaCodecTexture()) {
            SurfaceTexture surfaceTexture2 = this.f25363d;
            if (surfaceTexture2 == null) {
                this.f25363d = surfaceTexture;
                this.f25364e = new Surface(surfaceTexture);
            } else {
                setSurfaceTexture(surfaceTexture2);
            }
            abstractC6269c = this.f25360a;
            if (abstractC6269c == null) {
                return;
            }
            surface = this.f25364e;
        } else {
            surface = new Surface(surfaceTexture);
            this.f25364e = surface;
            abstractC6269c = this.f25360a;
            if (abstractC6269c == null) {
                return;
            }
        }
        abstractC6269c.onSurfaceAvailable(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        AbstractC6269c abstractC6269c = this.f25360a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceDestroyed(this.f25364e);
        }
        return !GSYVideoType.isMediaCodecTexture() || this.f25363d == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        AbstractC6269c abstractC6269c = this.f25360a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceSizeChanged(this.f25364e, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        AbstractC6269c abstractC6269c = this.f25360a;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceUpdated(this.f25364e);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6265c abstractC6265c) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLRenderer(AbstractC6257a abstractC6257a) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(AbstractC6269c abstractC6269c) {
        setSurfaceTextureListener(this);
        this.f25360a = abstractC6269c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setRenderMode(int i) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f25361b = measureFormVideoParamsListener;
    }
}
