package p067e.p291s.p292a.p298i;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p295f.GSYVideoShotSaveListener;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender;
import p067e.p291s.p292a.p298i.p301d.IGSYRenderView;
import p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener;

/* renamed from: e.s.a.i.a */
/* loaded from: classes2.dex */
public class GSYRenderView {

    /* renamed from: a */
    public IGSYRenderView f17476a;

    /* renamed from: h */
    public static int m4614h() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    /* renamed from: a */
    public void m4630a(float f) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.getRenderView().setRotation(f);
        }
    }

    /* renamed from: b */
    public ViewGroup.LayoutParams m4620b() {
        return this.f17476a.getRenderView().getLayoutParams();
    }

    /* renamed from: c */
    public View m4619c() {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            return aVar.getRenderView();
        }
        return null;
    }

    /* renamed from: d */
    public int m4618d() {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            return aVar.getRenderView().getWidth();
        }
        return 0;
    }

    /* renamed from: e */
    public Bitmap m4617e() {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            return aVar.mo4587a();
        }
        return null;
    }

    /* renamed from: f */
    public void m4616f() {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.mo4584b();
        }
    }

    /* renamed from: g */
    public void m4615g() {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.getRenderView().requestLayout();
        }
    }

    /* renamed from: a */
    public int m4631a() {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            return aVar.getRenderView().getHeight();
        }
        return 0;
    }

    /* renamed from: a */
    public void m4627a(ViewGroup.LayoutParams layoutParams) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public void m4628a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.AbstractC1838c cVar2, float[] fArr, GSYVideoGLViewBaseRender aVar, int i2) {
        if (GSYVideoType.getRenderType() == 1) {
            this.f17476a = GSYSurfaceView.m18481a(context, viewGroup, i, cVar, measureFormVideoParamsListener);
        } else if (GSYVideoType.getRenderType() == 2) {
            this.f17476a = GSYVideoGLView.m18475a(context, viewGroup, i, cVar, measureFormVideoParamsListener, cVar2, fArr, aVar, i2);
        } else {
            this.f17476a = GSYTextureView.m18479a(context, viewGroup, i, cVar, measureFormVideoParamsListener);
        }
    }

    /* renamed from: a */
    public void m4624a(GSYVideoShotListener eVar, boolean z) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.mo4586a(eVar, z);
        }
    }

    /* renamed from: a */
    public void m4622a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.mo4585a(file, z, fVar);
        }
    }

    /* renamed from: a */
    public void m4629a(int i) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.setRenderMode(i);
        }
    }

    /* renamed from: a */
    public void m4623a(GSYVideoGLViewBaseRender aVar) {
        IGSYRenderView aVar2 = this.f17476a;
        if (aVar2 != null) {
            aVar2.setGLRenderer(aVar);
        }
    }

    /* renamed from: a */
    public void m4621a(float[] fArr) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.setGLMVPMatrix(fArr);
        }
    }

    /* renamed from: a */
    public void m4625a(GSYVideoGLView.AbstractC1838c cVar) {
        IGSYRenderView aVar = this.f17476a;
        if (aVar != null) {
            aVar.setGLEffectFilter(cVar);
        }
    }

    /* renamed from: a */
    public static void m4626a(ViewGroup viewGroup, View view) {
        int h = m4614h();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(h, h);
            layoutParams.addRule(13);
            viewGroup.addView(view, layoutParams);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(h, h);
            layoutParams2.gravity = 17;
            viewGroup.addView(view, layoutParams2);
        }
    }
}
