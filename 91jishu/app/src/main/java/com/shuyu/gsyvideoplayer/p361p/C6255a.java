package com.shuyu.gsyvideoplayer.p361p;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6243g;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC6266a;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.p.a */
/* loaded from: classes.dex */
public class C6255a {

    /* renamed from: a */
    protected AbstractC6266a f25317a;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m4956a(ViewGroup viewGroup, View view) {
        FrameLayout.LayoutParams layoutParams;
        int m4951f = m4951f();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m4951f, m4951f);
            layoutParams2.addRule(13);
            layoutParams = layoutParams2;
        } else if (!(viewGroup instanceof FrameLayout)) {
            return;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m4951f, m4951f);
            layoutParams3.gravity = 17;
            layoutParams = layoutParams3;
        }
        viewGroup.addView(view, layoutParams);
    }

    /* renamed from: f */
    public static int m4951f() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* renamed from: b */
    public void m4955b(Context context, ViewGroup viewGroup, int i, AbstractC6269c abstractC6269c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.AbstractC6265c abstractC6265c, float[] fArr, AbstractC6257a abstractC6257a, int i2) {
        this.f25317a = GSYVideoType.getRenderType() == 1 ? GSYSurfaceView.m4913e(context, viewGroup, i, abstractC6269c, measureFormVideoParamsListener) : GSYVideoType.getRenderType() == 2 ? GSYVideoGLView.m4908e(context, viewGroup, i, abstractC6269c, measureFormVideoParamsListener, abstractC6265c, fArr, abstractC6257a, i2) : GSYTextureView.m4911e(context, viewGroup, i, abstractC6269c, measureFormVideoParamsListener);
    }

    /* renamed from: c */
    public int m4954c() {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            return abstractC6266a.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: d */
    public ViewGroup.LayoutParams m4953d() {
        return this.f25317a.getRenderView().getLayoutParams();
    }

    /* renamed from: e */
    public View m4952e() {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            return abstractC6266a.getRenderView();
        }
        return null;
    }

    /* renamed from: g */
    public int m4950g() {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            return abstractC6266a.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public Bitmap m4949h() {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            return abstractC6266a.mo4899a();
        }
        return null;
    }

    /* renamed from: i */
    public void m4948i() {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.mo4897c();
        }
    }

    /* renamed from: j */
    public void m4947j() {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.getRenderView().requestLayout();
        }
    }

    /* renamed from: k */
    public void m4946k(File file, boolean z, AbstractC6243g abstractC6243g) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.mo4896d(file, z, abstractC6243g);
        }
    }

    /* renamed from: l */
    public void m4945l(GSYVideoGLView.AbstractC6265c abstractC6265c) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.setGLEffectFilter(abstractC6265c);
        }
    }

    /* renamed from: m */
    public void m4944m(int i) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.setRenderMode(i);
        }
    }

    /* renamed from: n */
    public void m4943n(AbstractC6257a abstractC6257a) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.setGLRenderer(abstractC6257a);
        }
    }

    /* renamed from: o */
    public void m4942o(ViewGroup.LayoutParams layoutParams) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: p */
    public void m4941p(float[] fArr) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: q */
    public void m4940q(float f) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.getRenderView().setRotation(f);
        }
    }

    /* renamed from: r */
    public void m4939r(AbstractC6242f abstractC6242f, boolean z) {
        AbstractC6266a abstractC6266a = this.f25317a;
        if (abstractC6266a != null) {
            abstractC6266a.mo4898b(abstractC6242f, z);
        }
    }
}
