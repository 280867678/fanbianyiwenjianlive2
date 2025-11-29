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
import e.s.a.i.c.a;
import e.s.a.i.d.b.c;

/* loaded from: classes2.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements c, MeasureHelper.MeasureFormVideoParamsListener {
    public Bitmap mFullPauseBitmap;
    public a mRenderer;
    public int mRotate;
    public Surface mSurface;
    public e.s.a.i.a mTextureView;
    public ViewGroup mTextureViewContainer;
    public GSYVideoGLView.c mEffectFilter = new e.s.a.i.b.a();
    public float[] mMatrixGL = null;
    public int mMode = 0;

    public GSYTextureRenderView(@NonNull Context context) {
        super(context);
    }

    public void addTextureView() {
        this.mTextureView = new e.s.a.i.a();
        this.mTextureView.a(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    public void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams b2 = this.mTextureView.b();
            b2.width = textureParams;
            b2.height = textureParams;
            this.mTextureView.a(b2);
        }
    }

    public GSYVideoGLView.c getEffectFilter() {
        return this.mEffectFilter;
    }

    public e.s.a.i.a getRenderProxy() {
        return this.mTextureView;
    }

    public int getTextureParams() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    public void initCover() {
        e.s.a.i.a aVar = this.mTextureView;
        if (aVar != null) {
            this.mFullPauseBitmap = aVar.e();
        }
    }

    @Override // e.s.a.i.d.b.c
    public void onSurfaceAvailable(Surface surface) {
        e.s.a.i.a aVar = this.mTextureView;
        pauseLogic(surface, aVar != null && (aVar.c() instanceof TextureView));
    }

    @Override // e.s.a.i.d.b.c
    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // e.s.a.i.d.b.c
    public void onSurfaceSizeChanged(Surface surface, int i2, int i3) {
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

    public void setCustomGLRenderer(a aVar) {
        this.mRenderer = aVar;
        e.s.a.i.a aVar2 = this.mTextureView;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }

    public abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.c cVar) {
        this.mEffectFilter = cVar;
        e.s.a.i.a aVar = this.mTextureView;
        if (aVar != null) {
            aVar.a(cVar);
        }
    }

    public void setGLRenderMode(int i2) {
        this.mMode = i2;
        e.s.a.i.a aVar = this.mTextureView;
        if (aVar != null) {
            aVar.a(i2);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        e.s.a.i.a aVar = this.mTextureView;
        if (aVar != null) {
            aVar.a(this.mMatrixGL);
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

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i2) {
        super(context, attributeSet, i2);
    }
}
