package com.shuyu.gsyvideoplayer.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p296f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p296f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.IGSYRenderView;
import com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.a */
/* loaded from: classes2.dex */
public class GSYRenderView {

    /* renamed from: a */
    protected IGSYRenderView f30339a;

    /* renamed from: a */
    public void m5293a() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.getRenderView().requestLayout();
        }
    }

    /* renamed from: b */
    public float m5279b() {
        return this.f30339a.getRenderView().getRotation();
    }

    /* renamed from: a */
    public void m5292a(float f) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.getRenderView().setRotation(f);
        }
    }

    /* renamed from: c */
    public void m5278c() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.getRenderView().invalidate();
        }
    }

    /* renamed from: d */
    public int m5277d() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            return aVar.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: e */
    public int m5276e() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            return aVar.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: f */
    public View m5275f() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            return aVar.getRenderView();
        }
        return null;
    }

    /* renamed from: g */
    public ViewGroup.LayoutParams m5274g() {
        return this.f30339a.getRenderView().getLayoutParams();
    }

    /* renamed from: a */
    public void m5288a(ViewGroup.LayoutParams layoutParams) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m5290a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.AbstractC5669a aVar, GSYVideoGLView.AbstractC5681a aVar2, float[] fArr, GSYVideoGLViewBaseRender aVar3, int i2) {
        if (GSYVideoType.m5467h() == 1) {
            this.f30339a = GSYSurfaceView.m5224a(context, viewGroup, i, cVar, aVar);
        } else if (GSYVideoType.m5467h() == 2) {
            this.f30339a = GSYVideoGLView.m5219a(context, viewGroup, i, cVar, aVar, aVar2, fArr, aVar3, i2);
        } else {
            this.f30339a = GSYTextureView.m5222a(context, viewGroup, i, cVar, aVar);
        }
    }

    /* renamed from: a */
    public void m5289a(Matrix matrix) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.setRenderTransform(matrix);
        }
    }

    /* renamed from: h */
    public Bitmap m5273h() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            return aVar.mo5211a();
        }
        return null;
    }

    /* renamed from: i */
    public Bitmap m5272i() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            return aVar.mo5208b();
        }
        return null;
    }

    /* renamed from: a */
    public void m5286a(GSYVideoShotListener eVar) {
        m5285a(eVar, false);
    }

    /* renamed from: a */
    public void m5285a(GSYVideoShotListener eVar, boolean z) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.mo5210a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m5282a(File file, GSYVideoShotSaveListener fVar) {
        m5281a(file, false, fVar);
    }

    /* renamed from: a */
    public void m5281a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.mo5209a(file, z, fVar);
        }
    }

    /* renamed from: j */
    public void m5271j() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.mo5207c();
        }
    }

    /* renamed from: k */
    public void m5270k() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.mo5206d();
        }
    }

    /* renamed from: l */
    public void m5269l() {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.mo5205e();
        }
    }

    /* renamed from: a */
    public void m5291a(int i) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.setRenderMode(i);
        }
    }

    /* renamed from: a */
    public void m5284a(GSYVideoGLViewBaseRender aVar) {
        IGSYRenderView aVar2 = this.f30339a;
        if (aVar2 != null) {
            aVar2.setGLRenderer(aVar);
        }
    }

    /* renamed from: a */
    public void m5280a(float[] fArr) {
        IGSYRenderView aVar = this.f30339a;
        if (aVar != null) {
            aVar.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: a */
    public void m5283a(GSYVideoGLView.AbstractC5681a aVar) {
        IGSYRenderView aVar2 = this.f30339a;
        if (aVar2 != null) {
            aVar2.setGLEffectFilter(aVar);
        }
    }

    /* renamed from: a */
    public static void m5287a(ViewGroup viewGroup, View view) {
        int m = m5268m();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(m, m);
            layoutParams.addRule(13);
            viewGroup.addView(view, layoutParams);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(m, m);
            layoutParams2.gravity = 17;
            viewGroup.addView(view, layoutParams2);
        }
    }

    /* renamed from: m */
    public static int m5268m() {
        return GSYVideoType.m5468g() != 0 ? -2 : -1;
    }
}
