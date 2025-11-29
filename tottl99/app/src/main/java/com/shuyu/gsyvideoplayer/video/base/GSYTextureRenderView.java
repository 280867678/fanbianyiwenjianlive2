package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.p362p.C6228a;
import com.shuyu.gsyvideoplayer.p362p.p363b.C6229a;
import com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;

/* loaded from: classes.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements AbstractC6242c, MeasureHelper.MeasureFormVideoParamsListener {
    protected Bitmap mFullPauseBitmap;
    protected AbstractC6230a mRenderer;
    protected int mRotate;
    protected Surface mSurface;
    protected C6228a mTextureView;
    protected ViewGroup mTextureViewContainer;
    protected GSYVideoGLView.AbstractC6238c mEffectFilter = new C6229a();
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
        C6228a c6228a = new C6228a();
        this.mTextureView = c6228a;
        c6228a.mo22633b(getContext(), this.mTextureViewContainer, this.mRotate, this, this, this.mEffectFilter, this.mMatrixGL, this.mRenderer, this.mMode);
    }

    protected void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams mo22635d = this.mTextureView.mo22635d();
            mo22635d.width = textureParams;
            mo22635d.height = textureParams;
            this.mTextureView.mo22645o(mo22635d);
        }
    }

    public GSYVideoGLView.AbstractC6238c getEffectFilter() {
        return this.mEffectFilter;
    }

    public C6228a getRenderProxy() {
        return this.mTextureView;
    }

    protected int getTextureParams() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCover() {
        C6228a c6228a = this.mTextureView;
        if (c6228a != null) {
            this.mFullPauseBitmap = c6228a.mo22638h();
        }
    }

    public void onSurfaceAvailable(Surface surface) {
        C6228a c6228a = this.mTextureView;
        pauseLogic(surface, c6228a != null && (c6228a.mo22636e() instanceof TextureView));
    }

    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c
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

    public void setCustomGLRenderer(AbstractC6230a abstractC6230a) {
        this.mRenderer = abstractC6230a;
        C6228a c6228a = this.mTextureView;
        if (c6228a != null) {
            c6228a.mo22644n(abstractC6230a);
        }
    }

    protected abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.AbstractC6238c abstractC6238c) {
        this.mEffectFilter = abstractC6238c;
        C6228a c6228a = this.mTextureView;
        if (c6228a != null) {
            c6228a.mo22642l(abstractC6238c);
        }
    }

    public void setGLRenderMode(int i) {
        this.mMode = i;
        C6228a c6228a = this.mTextureView;
        if (c6228a != null) {
            c6228a.mo22643m(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.mMatrixGL = fArr;
        C6228a c6228a = this.mTextureView;
        if (c6228a != null) {
            c6228a.mo22646p(fArr);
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
