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
import e.s.a.f.e;
import e.s.a.f.f;
import e.s.a.i.d.b.c;
import java.io.File;

/* loaded from: classes2.dex */
public class GSYTextureView extends TextureView implements TextureView.SurfaceTextureListener, e.s.a.i.d.a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: b  reason: collision with root package name */
    public c f3042b;

    /* renamed from: c  reason: collision with root package name */
    public MeasureHelper.MeasureFormVideoParamsListener f3043c;

    /* renamed from: d  reason: collision with root package name */
    public MeasureHelper f3044d;

    /* renamed from: e  reason: collision with root package name */
    public Surface f3045e;

    /* loaded from: classes2.dex */
    public class a implements e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f3046a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f3047b;

        public a(GSYTextureView gSYTextureView, f fVar, File file) {
            this.f3046a = fVar;
            this.f3047b = file;
        }

        @Override // e.s.a.f.e
        public void a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f3046a.result(false, this.f3047b);
                return;
            }
            FileUtils.saveBitmap(bitmap, this.f3047b);
            this.f3046a.result(true, this.f3047b);
        }
    }

    public GSYTextureView(Context context) {
        super(context);
        c();
    }

    @Override // e.s.a.i.d.a
    public Bitmap a() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
    }

    @Override // e.s.a.i.d.a
    public void b() {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support onRenderResume now");
    }

    public final void c() {
        this.f3044d = new MeasureHelper(this, this);
    }

    public Bitmap d() {
        return getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.ARGB_8888));
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3043c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3043c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public c getIGSYSurfaceListener() {
        return this.f3042b;
    }

    @Override // e.s.a.i.d.a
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
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3043c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3043c;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        this.f3044d.prepareMeasure(i2, i3, (int) getRotation());
        setMeasuredDimension(this.f3044d.getMeasuredWidth(), this.f3044d.getMeasuredHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f3045e = new Surface(surfaceTexture);
        c cVar = this.f3042b;
        if (cVar != null) {
            cVar.onSurfaceAvailable(this.f3045e);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        c cVar = this.f3042b;
        if (cVar == null) {
            return true;
        }
        cVar.onSurfaceDestroyed(this.f3045e);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        c cVar = this.f3042b;
        if (cVar != null) {
            cVar.onSurfaceSizeChanged(this.f3045e, i2, i3);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        c cVar = this.f3042b;
        if (cVar != null) {
            cVar.onSurfaceUpdated(this.f3045e);
        }
    }

    @Override // e.s.a.i.d.a
    public void setGLEffectFilter(GSYVideoGLView.c cVar) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setGLEffectFilter now");
    }

    @Override // e.s.a.i.d.a
    public void setGLMVPMatrix(float[] fArr) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setGLMVPMatrix now");
    }

    @Override // e.s.a.i.d.a
    public void setGLRenderer(e.s.a.i.c.a aVar) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setGLRenderer now");
    }

    public void setIGSYSurfaceListener(c cVar) {
        setSurfaceTextureListener(this);
        this.f3042b = cVar;
    }

    @Override // e.s.a.i.d.a
    public void setRenderMode(int i2) {
        Debuger.printfLog(GSYTextureView.class.getSimpleName() + " not support setRenderMode now");
    }

    public void setRenderTransform(Matrix matrix) {
        setTransform(matrix);
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f3043c = measureFormVideoParamsListener;
    }

    public GSYTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    @Override // e.s.a.i.d.a
    public void a(e eVar, boolean z) {
        if (z) {
            eVar.a(d());
        } else {
            eVar.a(a());
        }
    }

    @Override // e.s.a.i.d.a
    public void a(File file, boolean z, f fVar) {
        a aVar = new a(this, fVar, file);
        if (z) {
            aVar.a(d());
        } else {
            aVar.a(a());
        }
    }

    public static GSYTextureView a(Context context, ViewGroup viewGroup, int i2, c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYTextureView gSYTextureView = new GSYTextureView(context);
        gSYTextureView.setIGSYSurfaceListener(cVar);
        gSYTextureView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYTextureView.setRotation(i2);
        e.s.a.i.a.a(viewGroup, gSYTextureView);
        return gSYTextureView;
    }
}
