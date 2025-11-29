package com.shuyu.gsyvideoplayer.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11649f;
import com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a;
import com.shuyu.gsyvideoplayer.render.view.AbstractC11718a;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.a */
/* loaded from: classes4.dex */
public class C11683a {

    /* renamed from: a */
    protected AbstractC11718a f39848a;

    /* renamed from: a */
    public void m32990a() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.getRenderView().requestLayout();
        }
    }

    /* renamed from: b */
    public float m32976b() {
        return this.f39848a.getRenderView().getRotation();
    }

    /* renamed from: a */
    public void m32989a(float f) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.getRenderView().setRotation(f);
        }
    }

    /* renamed from: c */
    public void m32975c() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.getRenderView().invalidate();
        }
    }

    /* renamed from: d */
    public int m32974d() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            return aVar.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: e */
    public int m32973e() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            return aVar.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: f */
    public View m32972f() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            return aVar.getRenderView();
        }
        return null;
    }

    /* renamed from: g */
    public ViewGroup.LayoutParams m32971g() {
        return this.f39848a.getRenderView().getLayoutParams();
    }

    /* renamed from: a */
    public void m32985a(ViewGroup.LayoutParams layoutParams) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m32987a(Context context, ViewGroup viewGroup, int i, AbstractC11721c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.AbstractC11717a aVar, float[] fArr, AbstractC11710a aVar2, int i2) {
        if (GSYVideoType.getRenderType() == 1) {
            this.f39848a = GSYSurfaceView.m32921a(context, viewGroup, i, cVar, measureFormVideoParamsListener);
        } else if (GSYVideoType.getRenderType() == 2) {
            this.f39848a = GSYVideoGLView.m32916a(context, viewGroup, i, cVar, measureFormVideoParamsListener, aVar, fArr, aVar2, i2);
        } else {
            this.f39848a = GSYTextureView.m32919a(context, viewGroup, i, cVar, measureFormVideoParamsListener);
        }
    }

    /* renamed from: a */
    public void m32986a(Matrix matrix) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.setRenderTransform(matrix);
        }
    }

    /* renamed from: h */
    public Bitmap m32970h() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            return aVar.mo32909a();
        }
        return null;
    }

    /* renamed from: i */
    public Bitmap m32969i() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            return aVar.mo32906b();
        }
        return null;
    }

    /* renamed from: a */
    public void m32983a(AbstractC11648e eVar) {
        m32982a(eVar, false);
    }

    /* renamed from: a */
    public void m32982a(AbstractC11648e eVar, boolean z) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.mo32908a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m32979a(File file, AbstractC11649f fVar) {
        m32978a(file, false, fVar);
    }

    /* renamed from: a */
    public void m32978a(File file, boolean z, AbstractC11649f fVar) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.mo32907a(file, z, fVar);
        }
    }

    /* renamed from: j */
    public void m32968j() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.mo32905c();
        }
    }

    /* renamed from: k */
    public void m32967k() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.mo32904d();
        }
    }

    /* renamed from: l */
    public void m32966l() {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.mo32903e();
        }
    }

    /* renamed from: a */
    public void m32988a(int i) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.setRenderMode(i);
        }
    }

    /* renamed from: a */
    public void m32981a(AbstractC11710a aVar) {
        AbstractC11718a aVar2 = this.f39848a;
        if (aVar2 != null) {
            aVar2.setGLRenderer(aVar);
        }
    }

    /* renamed from: a */
    public void m32977a(float[] fArr) {
        AbstractC11718a aVar = this.f39848a;
        if (aVar != null) {
            aVar.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: a */
    public void m32980a(GSYVideoGLView.AbstractC11717a aVar) {
        AbstractC11718a aVar2 = this.f39848a;
        if (aVar2 != null) {
            aVar2.setGLEffectFilter(aVar);
        }
    }

    /* renamed from: a */
    public static void m32984a(ViewGroup viewGroup, View view) {
        int m = m32965m();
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
    public static int m32965m() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }
}
