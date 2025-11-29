package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.p366p.C6597a;
import com.shuyu.gsyvideoplayer.p366p.p367b.C6598a;
import com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;

/* loaded from: classes.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements AbstractC6611c, MeasureHelper.MeasureFormVideoParamsListener {
    protected Bitmap mFullPauseBitmap;
    protected AbstractC6599a mRenderer;
    protected int mRotate;
    protected Surface mSurface;
    protected C6597a mTextureView;
    protected ViewGroup mTextureViewContainer;
    protected GSYVideoGLView.AbstractC6607c mEffectFilter = new C6598a();
    protected float[] mMatrixGL = null;
    protected int mMode = 0;

    public GSYTextureRenderView(Context context) {
        super(context);
    }

    public GSYTextureRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYTextureRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addTextureView() {
        C6597a c6597a = new C6597a();
        this.mTextureView = c6597a;
        c6597a.m5082b(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    protected void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams m5080d = this.mTextureView.m5080d();
            m5080d.width = textureParams;
            m5080d.height = textureParams;
            this.mTextureView.m5069o(m5080d);
        }
    }

    public GSYVideoGLView.AbstractC6607c getEffectFilter() {
        return this.mEffectFilter;
    }

    public C6597a getRenderProxy() {
        return this.mTextureView;
    }

    protected int getTextureParams() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCover() {
        C6597a c6597a = this.mTextureView;
        if (c6597a != null) {
            this.mFullPauseBitmap = c6597a.m5076h();
        }
    }

    public void onSurfaceAvailable(Surface surface) {
        C6597a c6597a = this.mTextureView;
        pauseLogic(surface, c6597a != null && (c6597a.m5079e() instanceof TextureView));
    }

    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c
    public void onSurfaceSizeChanged(Surface surface, int i, int i2) {
    }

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

    protected abstract void releasePauseCover();

    protected abstract void releaseSurface(Surface surface);

    public void setCustomGLRenderer(AbstractC6599a abstractC6599a) {
        this.mRenderer = abstractC6599a;
        C6597a c6597a = this.mTextureView;
        if (c6597a != null) {
            c6597a.m5070n(abstractC6599a);
        }
    }

    protected abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.AbstractC6607c abstractC6607c) {
        this.mEffectFilter = abstractC6607c;
        C6597a c6597a = this.mTextureView;
        if (c6597a != null) {
            c6597a.m5072l(abstractC6607c);
        }
    }

    public void setGLRenderMode(int i) {
        this.mMode = i;
        C6597a c6597a = this.mTextureView;
        if (c6597a != null) {
            c6597a.m5071m(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        C6597a c6597a = this.mTextureView;
        if (c6597a != null) {
            c6597a.m5068p(fArr);
        }
    }

    protected abstract void setSmallVideoTextureView();

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.mTextureViewContainer.setOnTouchListener(onTouchListener);
        this.mTextureViewContainer.setOnClickListener(null);
        setSmallVideoTextureView();
    }

    protected abstract void showPauseCover();
}
