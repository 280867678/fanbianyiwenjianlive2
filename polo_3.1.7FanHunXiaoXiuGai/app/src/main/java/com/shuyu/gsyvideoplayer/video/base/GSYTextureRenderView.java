package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.AttrRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import p067e.p291s.p292a.p298i.GSYRenderView;
import p067e.p291s.p292a.p298i.p299b.NoEffect;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender;
import p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener;

/* loaded from: classes2.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements IGSYSurfaceListener, MeasureHelper.MeasureFormVideoParamsListener {
    public Bitmap mFullPauseBitmap;
    public GSYVideoGLViewBaseRender mRenderer;
    public int mRotate;
    public Surface mSurface;
    public GSYRenderView mTextureView;
    public ViewGroup mTextureViewContainer;
    public GSYVideoGLView.AbstractC1838c mEffectFilter = new NoEffect();
    public float[] mMatrixGL = null;
    public int mMode = 0;

    public GSYTextureRenderView(@NonNull Context context) {
        super(context);
    }

    public void addTextureView() {
        this.mTextureView = new GSYRenderView();
        this.mTextureView.m4628a(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    public void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams b = this.mTextureView.m4620b();
            b.width = textureParams;
            b.height = textureParams;
            this.mTextureView.m4627a(b);
        }
    }

    public GSYVideoGLView.AbstractC1838c getEffectFilter() {
        return this.mEffectFilter;
    }

    public GSYRenderView getRenderProxy() {
        return this.mTextureView;
    }

    public int getTextureParams() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    public void initCover() {
        GSYRenderView aVar = this.mTextureView;
        if (aVar != null) {
            this.mFullPauseBitmap = aVar.m4617e();
        }
    }

    @Override // p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener
    public void onSurfaceAvailable(Surface surface) {
        GSYRenderView aVar = this.mTextureView;
        pauseLogic(surface, aVar != null && (aVar.m4619c() instanceof TextureView));
    }

    @Override // p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener
    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener
    public void onSurfaceSizeChanged(Surface surface, int i, int i2) {
    }

    public void onSurfaceUpdated(Surface surface) {
        releasePauseCover();
    }

    public void pauseLogic(Surface surface, boolean z) {
        this.mSurface = surface;
        if (z) {
            showPauseCover();
        }
        setDisplay(this.mSurface);
    }

    public abstract void releasePauseCover();

    public abstract void releaseSurface(Surface surface);

    public void setCustomGLRenderer(GSYVideoGLViewBaseRender aVar) {
        this.mRenderer = aVar;
        GSYRenderView aVar2 = this.mTextureView;
        if (aVar2 != null) {
            aVar2.m4623a(aVar);
        }
    }

    public abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.AbstractC1838c cVar) {
        this.mEffectFilter = cVar;
        GSYRenderView aVar = this.mTextureView;
        if (aVar != null) {
            aVar.m4625a(cVar);
        }
    }

    public void setGLRenderMode(int i) {
        this.mMode = i;
        GSYRenderView aVar = this.mTextureView;
        if (aVar != null) {
            aVar.m4629a(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        GSYRenderView aVar = this.mTextureView;
        if (aVar != null) {
            aVar.m4621a(this.mMatrixGL);
        }
    }

    public abstract void setSmallVideoTextureView();

    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.mTextureViewContainer.setOnTouchListener(onTouchListener);
        this.mTextureViewContainer.setOnClickListener(null);
        setSmallVideoTextureView();
    }

    public abstract void showPauseCover();

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }
}
