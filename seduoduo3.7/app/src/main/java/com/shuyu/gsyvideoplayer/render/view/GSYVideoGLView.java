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
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.effect.NoEffect;
import com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewSimpleRender;
import com.shuyu.gsyvideoplayer.render.view.listener.GLSurfaceListener;
import com.shuyu.gsyvideoplayer.render.view.listener.GSYVideoGLRenderErrorListener;
import com.shuyu.gsyvideoplayer.render.view.listener.IGSYSurfaceListener;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLView extends GLSurfaceView implements GLSurfaceListener, IGSYRenderView, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    public GSYVideoGLViewBaseRender f33050a;

    /* renamed from: b */
    public Context f33051b;

    /* renamed from: d */
    public MeasureHelper.MeasureFormVideoParamsListener f33053d;

    /* renamed from: e */
    public MeasureHelper f33054e;

    /* renamed from: f */
    public GLSurfaceListener f33055f;

    /* renamed from: g */
    public IGSYSurfaceListener f33056g;

    /* renamed from: h */
    public float[] f33057h;

    /* renamed from: c */
    public ShaderInterface f33052c = new NoEffect();

    /* renamed from: i */
    public int f33058i = 0;

    /* loaded from: classes2.dex */
    public interface ShaderInterface {
        /* renamed from: a */
        String mo8341a(GLSurfaceView gLSurfaceView);
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m8348a(context);
    }

    /* renamed from: a */
    public final void m8348a(Context context) {
        this.f33051b = context;
        setEGLContextClientVersion(2);
        this.f33050a = new GSYVideoGLViewSimpleRender();
        this.f33054e = new MeasureHelper(this, this);
        this.f33050a.m8375a((GLSurfaceView) this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: b */
    public void mo8337b() {
        requestLayout();
        onResume();
    }

    /* renamed from: c */
    public void m8345c() {
        setRenderer(this.f33050a);
    }

    /* renamed from: d */
    public void m8344d() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f33053d;
        if (measureFormVideoParamsListener != null && this.f33058i == 1) {
            try {
                int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
                int currentVideoHeight = this.f33053d.getCurrentVideoHeight();
                if (this.f33050a != null) {
                    this.f33050a.m8364d(this.f33054e.getMeasuredWidth());
                    this.f33050a.m8365c(this.f33054e.getMeasuredHeight());
                    this.f33050a.m8367b(currentVideoWidth);
                    this.f33050a.m8378a(currentVideoHeight);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public void m8343e() {
        this.f33050a.mo8359d();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f33053d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f33053d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public ShaderInterface getEffect() {
        return this.f33052c;
    }

    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f33056g;
    }

    public float[] getMVPMatrix() {
        return this.f33057h;
    }

    public int getMode() {
        return this.f33058i;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public GSYVideoGLViewBaseRender getRenderer() {
        return this.f33050a;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f33053d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f33053d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f33058i == 1) {
            super.onMeasure(i, i2);
            this.f33054e.prepareMeasure(i, i2, (int) getRotation());
            m8344d();
            return;
        }
        this.f33054e.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f33054e.getMeasuredWidth(), this.f33054e.getMeasuredHeight());
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender = this.f33050a;
        if (gSYVideoGLViewBaseRender != null) {
            gSYVideoGLViewBaseRender.m8366c();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.listener.GLSurfaceListener
    public void onSurfaceAvailable(Surface surface) {
        IGSYSurfaceListener iGSYSurfaceListener = this.f33056g;
        if (iGSYSurfaceListener != null) {
            iGSYSurfaceListener.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender) {
        this.f33050a = gSYVideoGLViewBaseRender;
        this.f33050a.m8375a((GLSurfaceView) this);
        m8344d();
    }

    public void setEffect(ShaderInterface shaderInterface) {
        if (shaderInterface != null) {
            this.f33052c = shaderInterface;
            this.f33050a.mo8361a(this.f33052c);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLEffectFilter(ShaderInterface shaderInterface) {
        setEffect(shaderInterface);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender) {
        setCustomRenderer(gSYVideoGLViewBaseRender);
    }

    public void setGSYVideoGLRenderErrorListener(GSYVideoGLRenderErrorListener gSYVideoGLRenderErrorListener) {
        this.f33050a.m8372a(gSYVideoGLRenderErrorListener);
    }

    public void setIGSYSurfaceListener(IGSYSurfaceListener iGSYSurfaceListener) {
        setOnGSYSurfaceListener(this);
        this.f33056g = iGSYSurfaceListener;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f33057h = fArr;
            this.f33050a.m8369a(fArr);
        }
    }

    public void setMode(int i) {
        this.f33058i = i;
    }

    public void setOnGSYSurfaceListener(GLSurfaceListener gLSurfaceListener) {
        this.f33055f = gLSurfaceListener;
        this.f33050a.m8373a(this.f33055f);
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    public void setRenderMode(int i) {
        setMode(i);
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(GSYVideoGLView.class.getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f33053d = measureFormVideoParamsListener;
    }

    /* renamed from: b */
    public void m8346b(GSYVideoShotListener gSYVideoShotListener, boolean z) {
        this.f33050a.mo8362a(gSYVideoShotListener, z);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m8348a(context);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo8340a() {
        Debuger.printfLog(GSYVideoGLView.class.getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo8339a(GSYVideoShotListener gSYVideoShotListener, boolean z) {
        if (gSYVideoShotListener != null) {
            m8346b(gSYVideoShotListener, z);
            m8343e();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IGSYRenderView
    /* renamed from: a */
    public void mo8338a(final File file, boolean z, final GSYVideoShotSaveListener gSYVideoShotSaveListener) {
        m8346b(new GSYVideoShotListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.1
            @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener
            /* renamed from: a */
            public void mo8342a(Bitmap bitmap) {
                if (bitmap == null) {
                    gSYVideoShotSaveListener.result(false, file);
                    return;
                }
                FileUtils.saveBitmap(bitmap, file);
                gSYVideoShotSaveListener.result(true, file);
            }
        }, z);
        m8343e();
    }

    /* renamed from: a */
    public static GSYVideoGLView m8347a(final Context context, final ViewGroup viewGroup, final int i, final IGSYSurfaceListener iGSYSurfaceListener, final MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, ShaderInterface shaderInterface, float[] fArr, GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender, final int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (gSYVideoGLViewBaseRender != null) {
            gSYVideoGLView.setCustomRenderer(gSYVideoGLViewBaseRender);
        }
        gSYVideoGLView.setEffect(shaderInterface);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(iGSYSurfaceListener);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m8345c();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new GSYVideoGLRenderErrorListener() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.2
            @Override // com.shuyu.gsyvideoplayer.render.view.listener.GSYVideoGLRenderErrorListener
            /* renamed from: a */
            public void mo8336a(GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender2, String str, int i3, boolean z) {
                if (z) {
                    GSYVideoGLView.m8347a(context, viewGroup, i, iGSYSurfaceListener, measureFormVideoParamsListener, gSYVideoGLViewBaseRender2.mo8363a(), gSYVideoGLViewBaseRender2.m8368b(), gSYVideoGLViewBaseRender2, i2);
                }
            }
        });
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        GSYRenderView.m8396a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
