package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0232f;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.render.C11683a;
import com.shuyu.gsyvideoplayer.render.p328a.C11700q;
import com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;

/* loaded from: classes5.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements AbstractC11721c, MeasureHelper.MeasureFormVideoParamsListener {
    protected Bitmap mFullPauseBitmap;
    protected AbstractC11710a mRenderer;
    protected int mRotate;
    protected Surface mSurface;
    protected C11683a mTextureView;
    protected ViewGroup mTextureViewContainer;
    protected GSYVideoGLView.AbstractC11717a mEffectFilter = new C11700q();
    protected float[] mMatrixGL = null;
    protected int mMode = 0;

    @Override // com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c
    public void onSurfaceSizeChanged(Surface surface, int i, int i2) {
    }

    protected abstract void releasePauseCover();

    protected abstract void releaseSurface(Surface surface);

    protected abstract void setDisplay(Surface surface);

    protected abstract void setSmallVideoTextureView();

    protected abstract void showPauseCover();

    public GSYTextureRenderView(@AbstractC0208af Context context) {
        super(context);
    }

    public GSYTextureRenderView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYTextureRenderView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c
    public void onSurfaceAvailable(Surface surface) {
        C11683a aVar = this.mTextureView;
        pauseLogic(surface, aVar != null && (aVar.m32972f() instanceof TextureView));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c
    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c
    public void onSurfaceUpdated(Surface surface) {
        releasePauseCover();
    }

    protected void pauseLogic(Surface surface, boolean z) {
        this.mSurface = surface;
        if (z) {
            showPauseCover();
        }
        setDisplay(this.mSurface);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addTextureView() {
        this.mTextureView = new C11683a();
        this.mTextureView.m32987a(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    protected int getTextureParams() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams g = this.mTextureView.m32971g();
            g.width = textureParams;
            g.height = textureParams;
            this.mTextureView.m32985a(g);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCover() {
        C11683a aVar = this.mTextureView;
        if (aVar != null) {
            this.mFullPauseBitmap = aVar.m32970h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.mTextureViewContainer.setOnTouchListener(onTouchListener);
        this.mTextureViewContainer.setOnClickListener(null);
        setSmallVideoTextureView();
    }

    public GSYVideoGLView.AbstractC11717a getEffectFilter() {
        return this.mEffectFilter;
    }

    public C11683a getRenderProxy() {
        return this.mTextureView;
    }

    public void setEffectFilter(GSYVideoGLView.AbstractC11717a aVar) {
        this.mEffectFilter = aVar;
        C11683a aVar2 = this.mTextureView;
        if (aVar2 != null) {
            aVar2.m32980a(aVar);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        C11683a aVar = this.mTextureView;
        if (aVar != null) {
            aVar.m32977a(this.mMatrixGL);
        }
    }

    public void setCustomGLRenderer(AbstractC11710a aVar) {
        this.mRenderer = aVar;
        C11683a aVar2 = this.mTextureView;
        if (aVar2 != null) {
            aVar2.m32981a(aVar);
        }
    }

    public void setGLRenderMode(int i) {
        this.mMode = i;
        C11683a aVar = this.mTextureView;
        if (aVar != null) {
            aVar.m32988a(i);
        }
    }

    public void setSurface(Surface surface) {
        this.mSurface = surface;
        setDisplay(this.mSurface);
    }
}
