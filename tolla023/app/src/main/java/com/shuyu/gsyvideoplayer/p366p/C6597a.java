package com.shuyu.gsyvideoplayer.p366p;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6585g;
import com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC6608a;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.p.a */
/* loaded from: classes.dex */
public class C6597a {

    /* renamed from: a */
    protected AbstractC6608a f26075a;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m5083a(ViewGroup viewGroup, View view) {
        FrameLayout.LayoutParams layoutParams;
        int m5078f = m5078f();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m5078f, m5078f);
            layoutParams2.addRule(13);
            layoutParams = layoutParams2;
        } else if (!(viewGroup instanceof FrameLayout)) {
            return;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m5078f, m5078f);
            layoutParams3.gravity = 17;
            layoutParams = layoutParams3;
        }
        viewGroup.addView(view, layoutParams);
    }

    /* renamed from: f */
    public static int m5078f() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* renamed from: b */
    public void m5082b(Context context, ViewGroup viewGroup, int i, AbstractC6611c abstractC6611c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.AbstractC6607c abstractC6607c, float[] fArr, AbstractC6599a abstractC6599a, int i2) {
        this.f26075a = GSYVideoType.getRenderType() == 1 ? GSYSurfaceView.m5040e(context, viewGroup, i, abstractC6611c, measureFormVideoParamsListener) : GSYVideoType.getRenderType() == 2 ? GSYVideoGLView.m5035e(context, viewGroup, i, abstractC6611c, measureFormVideoParamsListener, abstractC6607c, fArr, abstractC6599a, i2) : GSYTextureView.m5038e(context, viewGroup, i, abstractC6611c, measureFormVideoParamsListener);
    }

    /* renamed from: c */
    public int m5081c() {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            return abstractC6608a.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: d */
    public ViewGroup.LayoutParams m5080d() {
        return this.f26075a.getRenderView().getLayoutParams();
    }

    /* renamed from: e */
    public View m5079e() {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            return abstractC6608a.getRenderView();
        }
        return null;
    }

    /* renamed from: g */
    public int m5077g() {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            return abstractC6608a.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public Bitmap m5076h() {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            return abstractC6608a.mo5026a();
        }
        return null;
    }

    /* renamed from: i */
    public void m5075i() {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.mo5024c();
        }
    }

    /* renamed from: j */
    public void m5074j() {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.getRenderView().requestLayout();
        }
    }

    /* renamed from: k */
    public void m5073k(File file, boolean z, AbstractC6585g abstractC6585g) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.mo5023d(file, z, abstractC6585g);
        }
    }

    /* renamed from: l */
    public void m5072l(GSYVideoGLView.AbstractC6607c abstractC6607c) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.setGLEffectFilter(abstractC6607c);
        }
    }

    /* renamed from: m */
    public void m5071m(int i) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.setRenderMode(i);
        }
    }

    /* renamed from: n */
    public void m5070n(AbstractC6599a abstractC6599a) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.setGLRenderer(abstractC6599a);
        }
    }

    /* renamed from: o */
    public void m5069o(ViewGroup.LayoutParams layoutParams) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: p */
    public void m5068p(float[] fArr) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: q */
    public void m5067q(float f) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.getRenderView().setRotation(f);
        }
    }

    /* renamed from: r */
    public void m5066r(AbstractC6584f abstractC6584f, boolean z) {
        AbstractC6608a abstractC6608a = this.f26075a;
        if (abstractC6608a != null) {
            abstractC6608a.mo5025b(abstractC6584f, z);
        }
    }
}
