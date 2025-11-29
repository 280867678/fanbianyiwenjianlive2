package com.shuyu.gsyvideoplayer.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.IGSYRenderView;
import com.shuyu.gsyvideoplayer.render.view.listener.IGSYSurfaceListener;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* loaded from: classes2.dex */
public class GSYRenderView {

    /* renamed from: a */
    public IGSYRenderView f32977a;

    /* renamed from: d */
    public static int m8388d() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* renamed from: a */
    public void m8400a(float f) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.getRenderView().setRotation(f);
        }
    }

    /* renamed from: b */
    public ViewGroup.LayoutParams m8390b() {
        return this.f32977a.getRenderView().getLayoutParams();
    }

    /* renamed from: c */
    public View m8389c() {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            return iGSYRenderView.getRenderView();
        }
        return null;
    }

    /* renamed from: e */
    public int m8387e() {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            return iGSYRenderView.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: f */
    public Bitmap m8386f() {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            return iGSYRenderView.mo8340a();
        }
        return null;
    }

    /* renamed from: g */
    public void m8385g() {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.mo8337b();
        }
    }

    /* renamed from: h */
    public void m8384h() {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.getRenderView().requestLayout();
        }
    }

    /* renamed from: a */
    public int m8401a() {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            return iGSYRenderView.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: a */
    public void m8397a(ViewGroup.LayoutParams layoutParams) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m8398a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener iGSYSurfaceListener, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.ShaderInterface shaderInterface, float[] fArr, GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender, int i2) {
        if (GSYVideoType.getRenderType() == 1) {
            this.f32977a = GSYSurfaceView.m8353a(context, viewGroup, i, iGSYSurfaceListener, measureFormVideoParamsListener);
        } else if (GSYVideoType.getRenderType() == 2) {
            this.f32977a = GSYVideoGLView.m8347a(context, viewGroup, i, iGSYSurfaceListener, measureFormVideoParamsListener, shaderInterface, fArr, gSYVideoGLViewBaseRender, i2);
        } else {
            this.f32977a = GSYTextureView.m8351a(context, viewGroup, i, iGSYSurfaceListener, measureFormVideoParamsListener);
        }
    }

    /* renamed from: a */
    public void m8395a(GSYVideoShotListener gSYVideoShotListener, boolean z) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.mo8339a(gSYVideoShotListener, z);
        }
    }

    /* renamed from: a */
    public void m8392a(File file, boolean z, GSYVideoShotSaveListener gSYVideoShotSaveListener) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.mo8338a(file, z, gSYVideoShotSaveListener);
        }
    }

    /* renamed from: a */
    public void m8399a(int i) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.setRenderMode(i);
        }
    }

    /* renamed from: a */
    public void m8394a(GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.setGLRenderer(gSYVideoGLViewBaseRender);
        }
    }

    /* renamed from: a */
    public void m8391a(float[] fArr) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: a */
    public void m8393a(GSYVideoGLView.ShaderInterface shaderInterface) {
        IGSYRenderView iGSYRenderView = this.f32977a;
        if (iGSYRenderView != null) {
            iGSYRenderView.setGLEffectFilter(shaderInterface);
        }
    }

    /* renamed from: a */
    public static void m8396a(ViewGroup viewGroup, View view) {
        int d = m8388d();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(d, d);
            layoutParams.addRule(13);
            viewGroup.addView(view, layoutParams);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(d, d);
            layoutParams2.gravity = 17;
            viewGroup.addView(view, layoutParams2);
        }
    }
}
