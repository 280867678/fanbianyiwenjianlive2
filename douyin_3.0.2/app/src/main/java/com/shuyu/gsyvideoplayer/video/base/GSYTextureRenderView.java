package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.p296f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p296f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p298a.NoEffect;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener;

/* loaded from: classes2.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements MeasureHelper.AbstractC5669a, IGSYSurfaceListener {

    /* renamed from: L */
    protected Surface f30511L;

    /* renamed from: M */
    protected GSYRenderView f30512M;

    /* renamed from: N */
    protected ViewGroup f30513N;

    /* renamed from: O */
    protected Bitmap f30514O;

    /* renamed from: Q */
    protected GSYVideoGLViewBaseRender f30516Q;

    /* renamed from: S */
    protected int f30518S;

    /* renamed from: P */
    protected GSYVideoGLView.AbstractC5681a f30515P = new NoEffect();

    /* renamed from: R */
    protected float[] f30517R = null;

    /* renamed from: T */
    protected int f30519T = 0;

    /* renamed from: M */
    protected abstract void mo5149M();

    @Override // com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo5148a(Surface surface, int i, int i2) {
    }

    /* renamed from: af */
    protected abstract void mo5096af();

    /* renamed from: ag */
    protected abstract void mo5095ag();

    /* renamed from: d */
    protected abstract void mo5085d(Surface surface);

    protected abstract void setDisplay(Surface surface);

    public GSYTextureRenderView(@NonNull Context context) {
        super(context);
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener
    /* renamed from: b */
    public void mo5144b(Surface surface) {
        GSYRenderView aVar = this.f30512M;
        m5147a(surface, aVar != null && (aVar.m5275f() instanceof TextureView));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener
    /* renamed from: c */
    public boolean mo5143c(Surface surface) {
        setDisplay(null);
        mo5085d(surface);
        return true;
    }

    /* renamed from: a */
    public void mo4447a(Surface surface) {
        mo5095ag();
    }

    /* renamed from: a */
    protected void m5147a(Surface surface, boolean z) {
        this.f30511L = surface;
        if (z) {
            mo5096af();
        }
        setDisplay(this.f30511L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ad */
    public void m5146ad() {
        this.f30512M = new GSYRenderView();
        this.f30512M.m5290a(getContext(), this.f30513N, this.f30518S, this, this, this.f30515P, this.f30517R, this.f30516Q, this.f30519T);
    }

    protected int getTextureParams() {
        return GSYVideoType.m5468g() != 0 ? -2 : -1;
    }

    /* renamed from: ae */
    protected void m5145ae() {
        if (this.f30512M != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams g = this.f30512M.m5274g();
            g.width = textureParams;
            g.height = textureParams;
            this.f30512M.m5288a(g);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void mo5142j() {
        GSYRenderView aVar = this.f30512M;
        if (aVar != null) {
            this.f30514O = aVar.m5273h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.f30513N.setOnTouchListener(onTouchListener);
        this.f30513N.setOnClickListener(null);
        mo5149M();
    }

    public GSYVideoGLView.AbstractC5681a getEffectFilter() {
        return this.f30515P;
    }

    public GSYRenderView getRenderProxy() {
        return this.f30512M;
    }

    public void setEffectFilter(GSYVideoGLView.AbstractC5681a aVar) {
        this.f30515P = aVar;
        GSYRenderView aVar2 = this.f30512M;
        if (aVar2 != null) {
            aVar2.m5283a(aVar);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.f30517R = fArr;
        GSYRenderView aVar = this.f30512M;
        if (aVar != null) {
            aVar.m5280a(this.f30517R);
        }
    }

    public void setCustomGLRenderer(GSYVideoGLViewBaseRender aVar) {
        this.f30516Q = aVar;
        GSYRenderView aVar2 = this.f30512M;
        if (aVar2 != null) {
            aVar2.m5284a(aVar);
        }
    }

    public void setGLRenderMode(int i) {
        this.f30519T = i;
        GSYRenderView aVar = this.f30512M;
        if (aVar != null) {
            aVar.m5291a(i);
        }
    }
}
