package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.p361p.C6255a;
import com.shuyu.gsyvideoplayer.p361p.p362b.C6256a;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;

/* loaded from: classes.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements AbstractC6269c, MeasureHelper.MeasureFormVideoParamsListener {
    protected Bitmap mFullPauseBitmap;
    protected AbstractC6257a mRenderer;
    protected int mRotate;
    protected Surface mSurface;
    protected C6255a mTextureView;
    protected ViewGroup mTextureViewContainer;
    protected GSYVideoGLView.AbstractC6265c mEffectFilter = new C6256a();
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
        C6255a c6255a = new C6255a();
        this.mTextureView = c6255a;
        c6255a.m4955b(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    protected void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams m4953d = this.mTextureView.m4953d();
            m4953d.width = textureParams;
            m4953d.height = textureParams;
            this.mTextureView.m4942o(m4953d);
        }
    }

    public GSYVideoGLView.AbstractC6265c getEffectFilter() {
        return this.mEffectFilter;
    }

    public C6255a getRenderProxy() {
        return this.mTextureView;
    }

    protected int getTextureParams() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCover() {
        C6255a c6255a = this.mTextureView;
        if (c6255a != null) {
            this.mFullPauseBitmap = c6255a.m4949h();
        }
    }

    public void onSurfaceAvailable(Surface surface) {
        C6255a c6255a = this.mTextureView;
        pauseLogic(surface, c6255a != null && (c6255a.m4952e() instanceof TextureView));
    }

    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c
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

    public void setCustomGLRenderer(AbstractC6257a abstractC6257a) {
        this.mRenderer = abstractC6257a;
        C6255a c6255a = this.mTextureView;
        if (c6255a != null) {
            c6255a.m4943n(abstractC6257a);
        }
    }

    protected abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.AbstractC6265c abstractC6265c) {
        this.mEffectFilter = abstractC6265c;
        C6255a c6255a = this.mTextureView;
        if (c6255a != null) {
            c6255a.m4945l(abstractC6265c);
        }
    }

    public void setGLRenderMode(int i) {
        this.mMode = i;
        C6255a c6255a = this.mTextureView;
        if (c6255a != null) {
            c6255a.m4944m(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        C6255a c6255a = this.mTextureView;
        if (c6255a != null) {
            c6255a.m4941p(fArr);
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
