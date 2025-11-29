package com.shuyu.gsyvideoplayer.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.GSYVideoType;
import com.shuyu.gsyvideoplayer.p325f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.IGSYRenderView;
import com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.a */
/* loaded from: classes2.dex */
public class GSYRenderView {

    /* renamed from: a */
    protected IGSYRenderView f33972a;

    /* renamed from: a */
    public void m5214a() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.getRenderView().requestLayout();
        }
    }

    /* renamed from: b */
    public float m5200b() {
        return this.f33972a.getRenderView().getRotation();
    }

    /* renamed from: a */
    public void m5213a(float f) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.getRenderView().setRotation(f);
        }
    }

    /* renamed from: c */
    public void m5199c() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.getRenderView().invalidate();
        }
    }

    /* renamed from: d */
    public int m5198d() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            return aVar.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: e */
    public int m5197e() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            return aVar.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: f */
    public View m5196f() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            return aVar.getRenderView();
        }
        return null;
    }

    /* renamed from: g */
    public ViewGroup.LayoutParams m5195g() {
        return this.f33972a.getRenderView().getLayoutParams();
    }

    /* renamed from: a */
    public void m5209a(ViewGroup.LayoutParams layoutParams) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m5211a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.AbstractC6741a aVar, GSYVideoGLView.AbstractC6753a aVar2, float[] fArr, GSYVideoGLViewBaseRender aVar3, int i2) {
        if (GSYVideoType.m5388h() == 1) {
            this.f33972a = GSYSurfaceView.m5145a(context, viewGroup, i, cVar, aVar);
        } else if (GSYVideoType.m5388h() == 2) {
            this.f33972a = GSYVideoGLView.m5140a(context, viewGroup, i, cVar, aVar, aVar2, fArr, aVar3, i2);
        } else {
            this.f33972a = GSYTextureView.m5143a(context, viewGroup, i, cVar, aVar);
        }
    }

    /* renamed from: a */
    public void m5210a(Matrix matrix) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.setRenderTransform(matrix);
        }
    }

    /* renamed from: h */
    public Bitmap m5194h() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            return aVar.mo5132a();
        }
        return null;
    }

    /* renamed from: i */
    public Bitmap m5193i() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            return aVar.mo5129b();
        }
        return null;
    }

    /* renamed from: a */
    public void m5207a(GSYVideoShotListener eVar) {
        m5206a(eVar, false);
    }

    /* renamed from: a */
    public void m5206a(GSYVideoShotListener eVar, boolean z) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.mo5131a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m5203a(File file, GSYVideoShotSaveListener fVar) {
        m5202a(file, false, fVar);
    }

    /* renamed from: a */
    public void m5202a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.mo5130a(file, z, fVar);
        }
    }

    /* renamed from: j */
    public void m5192j() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.mo5128c();
        }
    }

    /* renamed from: k */
    public void m5191k() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.mo5127d();
        }
    }

    /* renamed from: l */
    public void m5190l() {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.mo5126e();
        }
    }

    /* renamed from: a */
    public void m5212a(int i) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.setRenderMode(i);
        }
    }

    /* renamed from: a */
    public void m5205a(GSYVideoGLViewBaseRender aVar) {
        IGSYRenderView aVar2 = this.f33972a;
        if (aVar2 != null) {
            aVar2.setGLRenderer(aVar);
        }
    }

    /* renamed from: a */
    public void m5201a(float[] fArr) {
        IGSYRenderView aVar = this.f33972a;
        if (aVar != null) {
            aVar.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: a */
    public void m5204a(GSYVideoGLView.AbstractC6753a aVar) {
        IGSYRenderView aVar2 = this.f33972a;
        if (aVar2 != null) {
            aVar2.setGLEffectFilter(aVar);
        }
    }

    /* renamed from: a */
    public static void m5208a(ViewGroup viewGroup, View view) {
        int m = m5189m();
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
    public static int m5189m() {
        return GSYVideoType.m5389g() != 0 ? -2 : -1;
    }
}
