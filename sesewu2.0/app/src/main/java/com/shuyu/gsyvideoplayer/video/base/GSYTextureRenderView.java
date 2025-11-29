package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.util.Objects;
import tencent.p047ar.GSYRenderView;
import tencent.p078br.NoEffect;
import tencent.p110cr.AbstractC1438b;
import tencent.p142dr.IGSYRenderView;
import tencent.p174er.IGSYSurfaceListener;

/* loaded from: classes.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements IGSYSurfaceListener, MeasureHelper.MeasureFormVideoParamsListener {
    public Bitmap mFullPauseBitmap;
    public AbstractC1438b mRenderer;
    public int mRotate;
    public Surface mSurface;
    public GSYRenderView mTextureView;
    public ViewGroup mTextureViewContainer;
    public GSYVideoGLView.AbstractC0564c mEffectFilter = new NoEffect();
    public float[] mMatrixGL = null;
    public int mMode = 0;

    public GSYTextureRenderView(Context context) {
        super(context);
    }

    public void addTextureView() {
        GSYRenderView aVar = new GSYRenderView();
        this.mTextureView = aVar;
        Context context = getContext();
        ViewGroup viewGroup = this.mTextureViewContainer;
        int i = this.mRotate;
        GSYVideoGLView.AbstractC0564c cVar = this.mEffectFilter;
        float[] fArr = this.mMatrixGL;
        AbstractC1438b bVar = this.mRenderer;
        int i2 = this.mMode;
        Objects.requireNonNull(aVar);
        if (GSYVideoType.getRenderType() == 1) {
            int i3 = GSYSurfaceView.f3378d;
            if (viewGroup.getChildCount() > 0) {
                viewGroup.removeAllViews();
            }
            GSYSurfaceView gSYSurfaceView = new GSYSurfaceView(context);
            gSYSurfaceView.setIGSYSurfaceListener(this);
            gSYSurfaceView.setVideoParamsListener(this);
            gSYSurfaceView.setRotation(i);
            GSYRenderView.m9853a(viewGroup, gSYSurfaceView);
            aVar.f5641a = gSYSurfaceView;
        } else if (GSYVideoType.getRenderType() == 2) {
            aVar.f5641a = GSYVideoGLView.m11315e(context, viewGroup, i, this, this, cVar, fArr, bVar, i2);
        } else {
            int i4 = GSYTextureView.f3382f;
            if (viewGroup.getChildCount() > 0) {
                viewGroup.removeAllViews();
            }
            GSYTextureView gSYTextureView = new GSYTextureView(context);
            gSYTextureView.setIGSYSurfaceListener(this);
            gSYTextureView.setVideoParamsListener(this);
            gSYTextureView.setRotation(i);
            GSYRenderView.m9853a(viewGroup, gSYTextureView);
            aVar.f5641a = gSYTextureView;
        }
    }

    public void changeTextureViewShowType() {
        if (this.mTextureView != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams layoutParams = this.mTextureView.f5641a.getRenderView().getLayoutParams();
            layoutParams.width = textureParams;
            layoutParams.height = textureParams;
            IGSYRenderView aVar = this.mTextureView.f5641a;
            if (aVar != null) {
                aVar.getRenderView().setLayoutParams(layoutParams);
            }
        }
    }

    public GSYVideoGLView.AbstractC0564c getEffectFilter() {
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
            IGSYRenderView aVar2 = aVar.f5641a;
            this.mFullPauseBitmap = aVar2 != null ? aVar2.mo9026a() : null;
        }
    }

    @Override // tencent.p174er.IGSYSurfaceListener
    public void onSurfaceAvailable(Surface surface) {
        boolean z;
        GSYRenderView aVar = this.mTextureView;
        if (aVar != null) {
            IGSYRenderView aVar2 = aVar.f5641a;
            if ((aVar2 != null ? aVar2.getRenderView() : null) instanceof TextureView) {
                z = true;
                pauseLogic(surface, z);
            }
        }
        z = false;
        pauseLogic(surface, z);
    }

    @Override // tencent.p174er.IGSYSurfaceListener
    public boolean onSurfaceDestroyed(Surface surface) {
        setDisplay(null);
        releaseSurface(surface);
        return true;
    }

    @Override // tencent.p174er.IGSYSurfaceListener
    public void onSurfaceSizeChanged(Surface surface, int i, int i2) {
    }

    @Override // tencent.p174er.IGSYSurfaceListener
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

    public void setCustomGLRenderer(AbstractC1438b bVar) {
        IGSYRenderView aVar;
        this.mRenderer = bVar;
        GSYRenderView aVar2 = this.mTextureView;
        if (aVar2 != null && (aVar = aVar2.f5641a) != null) {
            aVar.setGLRenderer(bVar);
        }
    }

    public abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.AbstractC0564c cVar) {
        IGSYRenderView aVar;
        this.mEffectFilter = cVar;
        GSYRenderView aVar2 = this.mTextureView;
        if (aVar2 != null && (aVar = aVar2.f5641a) != null) {
            aVar.setGLEffectFilter(cVar);
        }
    }

    public void setGLRenderMode(int i) {
        IGSYRenderView aVar;
        this.mMode = i;
        GSYRenderView aVar2 = this.mTextureView;
        if (aVar2 != null && (aVar = aVar2.f5641a) != null) {
            aVar.setRenderMode(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        IGSYRenderView aVar;
        this.mMatrixGL = fArr;
        GSYRenderView aVar2 = this.mTextureView;
        if (aVar2 != null && (aVar = aVar2.f5641a) != null) {
            aVar.setGLMVPMatrix(fArr);
        }
    }

    public abstract void setSmallVideoTextureView();

    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.mTextureViewContainer.setOnTouchListener(onTouchListener);
        this.mTextureViewContainer.setOnClickListener(null);
        setSmallVideoTextureView();
    }

    public abstract void showPauseCover();

    public GSYTextureRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYTextureRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
