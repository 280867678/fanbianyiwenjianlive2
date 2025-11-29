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
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6585g;
import com.shuyu.gsyvideoplayer.p366p.C6597a;
import com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* loaded from: classes.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, AbstractC6608a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6611c f26118a;

    /* renamed from: b */
    private MeasureHelper.MeasureFormVideoParamsListener f26119b;

    /* renamed from: c */
    private MeasureHelper f26120c;

    /* renamed from: d */
    private SurfaceTexture f26121d;

    /* renamed from: e */
    private Surface f26122e;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYTextureView$a */
    /* loaded from: classes.dex */
    class C6604a implements AbstractC6584f {

        /* renamed from: a */
        final /* synthetic */ AbstractC6585g f26123a;

        /* renamed from: b */
        final /* synthetic */ File f26124b;

        C6604a(AbstractC6585g abstractC6585g, File file) {
            this.f26123a = abstractC6585g;
            this.f26124b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6584f
        /* renamed from: a */
        public void mo5028a(Bitmap bitmap) {
            AbstractC6585g abstractC6585g;
            boolean z;
            if (bitmap == null) {
                abstractC6585g = this.f26123a;
                z = false;
            } else {
                FileUtils.saveBitmap(bitmap, this.f26124b);
                abstractC6585g = this.f26123a;
                z = true;
            }
            abstractC6585g.result(z, this.f26124b);
        }
    }

    public GSYTextureView(Context context) {
        super(context);
        m5037f();
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5037f();
    }

    /* renamed from: e */
    public static GSYTextureView m5038e(Context context, ViewGroup viewGroup, int i, AbstractC6611c abstractC6611c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(abstractC6611c);
        gSYTextureView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYTextureView.setRotation(i);
        C6597a.m5083a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }

    /* renamed from: f */
    private void m5037f() {
        this.f26120c = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: a */
    public Bitmap mo5026a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: b */
    public void mo5025b(AbstractC6584f abstractC6584f, boolean z) {
        abstractC6584f.mo5028a(z ? m5036g() : mo5026a());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: c */
    public void mo5024c() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: d */
    public void mo5023d(File file, boolean z, AbstractC6585g abstractC6585g) {
        new C6604a(abstractC6585g, file).mo5028a(z ? m5036g() : mo5026a());
    }

    /* renamed from: g */
    public Bitmap m5036g() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26119b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26119b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6611c getIGSYSurfaceListener() {
        return this.f26118a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26119b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26119b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f26120c.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f26120c.getMeasuredWidth(), this.f26120c.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface;
        AbstractC6611c abstractC6611c;
        if (GSYVideoType.isMediaCodecTexture()) {
            SurfaceTexture surfaceTexture2 = this.f26121d;
            if (surfaceTexture2 == null) {
                this.f26121d = surfaceTexture;
                this.f26122e = new Surface(surfaceTexture);
            } else {
                setSurfaceTexture(surfaceTexture2);
            }
            abstractC6611c = this.f26118a;
            if (abstractC6611c == null) {
                return;
            }
            surface = this.f26122e;
        } else {
            surface = new Surface(surfaceTexture);
            this.f26122e = surface;
            abstractC6611c = this.f26118a;
            if (abstractC6611c == null) {
                return;
            }
        }
        abstractC6611c.onSurfaceAvailable(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        AbstractC6611c abstractC6611c = this.f26118a;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceDestroyed(this.f26122e);
        }
        return !GSYVideoType.isMediaCodecTexture() || this.f26121d == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        AbstractC6611c abstractC6611c = this.f26118a;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceSizeChanged(this.f26122e, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        AbstractC6611c abstractC6611c = this.f26118a;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceUpdated(this.f26122e);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6607c abstractC6607c) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLRenderer(AbstractC6599a abstractC6599a) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(AbstractC6611c abstractC6611c) {
        setSurfaceTextureListener(this);
        this.f26118a = abstractC6611c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setRenderMode(int i) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f26119b = measureFormVideoParamsListener;
    }
}
