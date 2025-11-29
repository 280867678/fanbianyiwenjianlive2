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
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6216g;
import com.shuyu.gsyvideoplayer.p362p.C6228a;
import com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* loaded from: classes.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, AbstractC6239a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private AbstractC6242c f23206a;

    /* renamed from: b */
    private MeasureHelper.MeasureFormVideoParamsListener f23207b;

    /* renamed from: c */
    private MeasureHelper f23208c;

    /* renamed from: d */
    private SurfaceTexture f23209d;

    /* renamed from: e */
    private Surface f23210e;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYTextureView$a */
    /* loaded from: classes.dex */
    class C6235a implements AbstractC6215f {

        /* renamed from: a */
        final /* synthetic */ AbstractC6216g f23211a;

        /* renamed from: b */
        final /* synthetic */ File f23212b;

        C6235a(AbstractC6216g abstractC6216g, File file) {
            this.f23211a = abstractC6216g;
            this.f23212b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6215f
        /* renamed from: a */
        public void mo22586a(Bitmap bitmap) {
            AbstractC6216g abstractC6216g;
            boolean z;
            if (bitmap == null) {
                abstractC6216g = this.f23211a;
                z = false;
            } else {
                FileUtils.saveBitmap(bitmap, this.f23212b);
                abstractC6216g = this.f23211a;
                z = true;
            }
            abstractC6216g.result(z, this.f23212b);
        }
    }

    public GSYTextureView(Context context) {
        super(context);
        m27135f();
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m27135f();
    }

    /* renamed from: e */
    public static GSYTextureView m27134e(Context context, ViewGroup viewGroup, int i, AbstractC6242c abstractC6242c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(abstractC6242c);
        gSYTextureView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYTextureView.setRotation(i);
        C6228a.m27080a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }

    /* renamed from: f */
    private void m27135f() {
        this.f23208c = new MeasureHelper(this, this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: a */
    public Bitmap mo21836a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: b */
    public void mo21837b(AbstractC6215f abstractC6215f, boolean z) {
        abstractC6215f.mo22586a(z ? mo22693g() : mo21836a());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: c */
    public void mo21838c() {
        Debuger.printfLog(getClass().getSimpleName() + " not support onRenderResume now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: d */
    public void mo21839d(File file, boolean z, AbstractC6216g abstractC6216g) {
        new C6235a(abstractC6216g, file).mo22586a(z ? mo22693g() : mo21836a());
    }

    /* renamed from: g */
    public Bitmap mo22693g() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23207b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23207b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6242c getIGSYSurfaceListener() {
        return this.f23206a;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23207b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23207b;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f23208c.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f23208c.getMeasuredWidth(), this.f23208c.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface;
        AbstractC6242c abstractC6242c;
        if (GSYVideoType.isMediaCodecTexture()) {
            SurfaceTexture surfaceTexture2 = this.f23209d;
            if (surfaceTexture2 == null) {
                this.f23209d = surfaceTexture;
                this.f23210e = new Surface(surfaceTexture);
            } else {
                setSurfaceTexture(surfaceTexture2);
            }
            abstractC6242c = this.f23206a;
            if (abstractC6242c == null) {
                return;
            }
            surface = this.f23210e;
        } else {
            surface = new Surface(surfaceTexture);
            this.f23210e = surface;
            abstractC6242c = this.f23206a;
            if (abstractC6242c == null) {
                return;
            }
        }
        abstractC6242c.onSurfaceAvailable(surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        AbstractC6242c abstractC6242c = this.f23206a;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceDestroyed(this.f23210e);
        }
        return !GSYVideoType.isMediaCodecTexture() || this.f23209d == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        AbstractC6242c abstractC6242c = this.f23206a;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceSizeChanged(this.f23210e, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        AbstractC6242c abstractC6242c = this.f23206a;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceUpdated(this.f23210e);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLEffectFilter(GSYVideoGLView.AbstractC6238c abstractC6238c) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLRenderer(AbstractC6230a abstractC6230a) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(AbstractC6242c abstractC6242c) {
        setSurfaceTextureListener(this);
        this.f23206a = abstractC6242c;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setRenderMode(int i) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f23207b = measureFormVideoParamsListener;
    }
}
