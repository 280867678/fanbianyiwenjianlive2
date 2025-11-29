package com.shuyu.gsyvideoplayer.p362p;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6216g;
import com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC6239a;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.p.a */
/* loaded from: classes.dex */
public class C6228a {

    /* renamed from: a */
    protected AbstractC6239a f23163a;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m27080a(ViewGroup viewGroup, View view) {
        FrameLayout.LayoutParams layoutParams;
        int m27081f = m27081f();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m27081f, m27081f);
            layoutParams2.addRule(13);
            layoutParams = layoutParams2;
        } else if (!(viewGroup instanceof FrameLayout)) {
            return;
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m27081f, m27081f);
            layoutParams3.gravity = 17;
            layoutParams = layoutParams3;
        }
        viewGroup.addView(view, layoutParams);
    }

    /* renamed from: f */
    public static int m27081f() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* renamed from: b */
    public void mo22633b(Context context, ViewGroup viewGroup, int i, AbstractC6242c abstractC6242c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.AbstractC6238c abstractC6238c, float[] fArr, AbstractC6230a abstractC6230a, int i2) {
        this.f23163a = GSYVideoType.getRenderType() == 1 ? GSYSurfaceView.m27128e(context, viewGroup, i, abstractC6242c, measureFormVideoParamsListener) : GSYVideoType.getRenderType() == 2 ? GSYVideoGLView.m27142e(context, viewGroup, i, abstractC6242c, measureFormVideoParamsListener, abstractC6238c, fArr, abstractC6230a, i2) : GSYTextureView.m27134e(context, viewGroup, i, abstractC6242c, measureFormVideoParamsListener);
    }

    /* renamed from: c */
    public int mo22634c() {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            return abstractC6239a.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: d */
    public ViewGroup.LayoutParams mo22635d() {
        return this.f23163a.getRenderView().getLayoutParams();
    }

    /* renamed from: e */
    public View mo22636e() {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            return abstractC6239a.getRenderView();
        }
        return null;
    }

    /* renamed from: g */
    public int mo22637g() {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            return abstractC6239a.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public Bitmap mo22638h() {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            return abstractC6239a.mo21836a();
        }
        return null;
    }

    /* renamed from: i */
    public void mo22639i() {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.mo21838c();
        }
    }

    /* renamed from: j */
    public void mo22640j() {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.getRenderView().requestLayout();
        }
    }

    /* renamed from: k */
    public void mo22641k(File file, boolean z, AbstractC6216g abstractC6216g) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.mo21839d(file, z, abstractC6216g);
        }
    }

    /* renamed from: l */
    public void mo22642l(GSYVideoGLView.AbstractC6238c abstractC6238c) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.setGLEffectFilter(abstractC6238c);
        }
    }

    /* renamed from: m */
    public void mo22643m(int i) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.setRenderMode(i);
        }
    }

    /* renamed from: n */
    public void mo22644n(AbstractC6230a abstractC6230a) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.setGLRenderer(abstractC6230a);
        }
    }

    /* renamed from: o */
    public void mo22645o(ViewGroup.LayoutParams layoutParams) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: p */
    public void mo22646p(float[] fArr) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: q */
    public void mo22647q(float f) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.getRenderView().setRotation(f);
        }
    }

    /* renamed from: r */
    public void mo22648r(AbstractC6215f abstractC6215f, boolean z) {
        AbstractC6239a abstractC6239a = this.f23163a;
        if (abstractC6239a != null) {
            abstractC6239a.mo21837b(abstractC6215f, z);
        }
    }
}
