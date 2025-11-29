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
import com.shuyu.gsyvideoplayer.j.a;
import com.shuyu.gsyvideoplayer.j.b.q;
import com.shuyu.gsyvideoplayer.k.f;
import com.shuyu.gsyvideoplayer.k.j;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.b.c;

/* loaded from: classes2.dex */
public abstract class GSYTextureRenderView extends FrameLayout implements c, j.a {
    protected Surface o0;
    protected a p0;
    protected ViewGroup q0;
    protected Bitmap r0;
    protected com.shuyu.gsyvideoplayer.j.c.a t0;
    protected int v0;
    protected GSYVideoGLView.c s0 = new q();
    protected float[] u0 = null;
    protected int w0 = 0;

    public GSYTextureRenderView(@NonNull Context context) {
        super(context);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.b.c
    public void a(Surface surface) {
        a aVar = this.p0;
        a(surface, aVar != null && (aVar.d() instanceof TextureView));
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.b.c
    public void a(Surface surface, int i, int i2) {
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.b.c
    public boolean b(Surface surface) {
        setDisplay(null);
        d(surface);
        return true;
    }

    public void c(Surface surface) {
        l();
    }

    protected abstract void d(Surface surface);

    public GSYVideoGLView.c getEffectFilter() {
        return this.s0;
    }

    public a getRenderProxy() {
        return this.p0;
    }

    protected int getTextureParams() {
        return f.f() != 0 ? -2 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i() {
        this.p0 = new a();
        this.p0.a(getContext(), this.q0, this.v0, this, this, this.s0, this.u0, this.t0, this.w0);
    }

    protected void j() {
        if (this.p0 != null) {
            int textureParams = getTextureParams();
            ViewGroup.LayoutParams b2 = this.p0.b();
            b2.width = textureParams;
            b2.height = textureParams;
            this.p0.a(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
        a aVar = this.p0;
        if (aVar != null) {
            this.r0 = aVar.f();
        }
    }

    protected abstract void l();

    protected abstract void m();

    protected abstract void n();

    public void setCustomGLRenderer(com.shuyu.gsyvideoplayer.j.c.a aVar) {
        this.t0 = aVar;
        a aVar2 = this.p0;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }

    protected abstract void setDisplay(Surface surface);

    public void setEffectFilter(GSYVideoGLView.c cVar) {
        this.s0 = cVar;
        a aVar = this.p0;
        if (aVar != null) {
            aVar.a(cVar);
        }
    }

    public void setGLRenderMode(int i) {
        this.w0 = i;
        a aVar = this.p0;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void setMatrixGL(float[] fArr) {
        this.u0 = fArr;
        a aVar = this.p0;
        if (aVar != null) {
            aVar.a(this.u0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        this.q0.setOnTouchListener(onTouchListener);
        this.q0.setOnClickListener(null);
        m();
    }

    protected void a(Surface surface, boolean z) {
        this.o0 = surface;
        if (z) {
            n();
        }
        setDisplay(this.o0);
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYTextureRenderView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }
}
