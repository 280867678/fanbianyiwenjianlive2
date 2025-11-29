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
import com.shuyu.gsyvideoplayer.p325f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p325f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.render.p327a.NoEffect;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener;

/* loaded from: classes2.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements MeasureHelper.AbstractC6741a, IGSYSurfaceListener {

    /* renamed from: L */
    protected Surface f34144L;

    /* renamed from: M */
    protected GSYRenderView f34145M;

    /* renamed from: N */
    protected ViewGroup f34146N;

    /* renamed from: O */
    protected Bitmap f34147O;

    /* renamed from: Q */
    protected GSYVideoGLViewBaseRender f34149Q;

    /* renamed from: S */
    protected int f34151S;

    /* renamed from: P */
    protected GSYVideoGLView.AbstractC6753a f34148P = new NoEffect();

    /* renamed from: R */
    protected float[] f34150R = null;

    /* renamed from: T */
    protected int f34152T = 0;

    /* renamed from: N */
    protected abstract void mo5069N();

    @Override // com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener
    /* renamed from: a */
    public void mo5067a(Surface surface, int i, int i2) {
    }

    /* renamed from: ag */
    protected abstract void mo5011ag();

    /* renamed from: ah */
    protected abstract void mo5010ah();

    /* renamed from: d */
    protected abstract void mo5000d(Surface surface);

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

    @Override // com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener
    /* renamed from: b */
    public void mo5063b(Surface surface) {
        GSYRenderView aVar = this.f34145M;
        m5066a(surface, aVar != null && (aVar.m5196f() instanceof TextureView));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener
    /* renamed from: c */
    public boolean mo5062c(Surface surface) {
        setDisplay(null);
        mo5000d(surface);
        return true;
    }

    /* renamed from: a */
    public void mo5068a(Surface surface) {
        mo5010ah();
    }

    /* renamed from: a */
    protected void m5066a(Surface surface, boolean z) {
        this.f34144L = surface;
        if (z) {
            mo5011ag();
        }
        setDisplay(this.f34144L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ae */
    public void m5065ae() {
        this.f34145M = new GSYRenderView();
        this.f34145M.m5211a(getContext(), this.f34146N, this.f34151S, this, this, this.f34148P, this.f34150R, this.f34149Q, this.f34152T);
    }

    protected int getTextureParams() {
        return GSYVideoType.m5389g() != 0 ? -2 : -1;
    }

    /* renamed from: af */
    protected void m5064af() {
        if (this.f34145M != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams g = this.f34145M.m5195g();
            g.width = textureParams;
            g.height = textureParams;
            this.f34145M.m5209a(g);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void mo5061j() {
        GSYRenderView aVar = this.f34145M;
        if (aVar != null) {
            this.f34147O = aVar.m5194h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.f34146N.setOnTouchListener(onTouchListener);
        this.f34146N.setOnClickListener(null);
        mo5069N();
    }

    public GSYVideoGLView.AbstractC6753a getEffectFilter() {
        return this.f34148P;
    }

    public GSYRenderView getRenderProxy() {
        return this.f34145M;
    }

    public void setEffectFilter(GSYVideoGLView.AbstractC6753a aVar) {
        this.f34148P = aVar;
        GSYRenderView aVar2 = this.f34145M;
        if (aVar2 != null) {
            aVar2.m5204a(aVar);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.f34150R = fArr;
        GSYRenderView aVar = this.f34145M;
        if (aVar != null) {
            aVar.m5201a(this.f34150R);
        }
    }

    public void setCustomGLRenderer(GSYVideoGLViewBaseRender aVar) {
        this.f34149Q = aVar;
        GSYRenderView aVar2 = this.f34145M;
        if (aVar2 != null) {
            aVar2.m5205a(aVar);
        }
    }

    public void setGLRenderMode(int i) {
        this.f34152T = i;
        GSYRenderView aVar = this.f34145M;
        if (aVar != null) {
            aVar.m5212a(i);
        }
    }
}
