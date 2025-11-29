package e.s.a.i;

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
import e.s.a.f.e;
import e.s.a.f.f;
import e.s.a.i.d.b.c;
import java.io.File;

/* compiled from: GSYRenderView.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public e.s.a.i.d.a f11706a;

    public static int h() {
        return GSYVideoType.getShowType() != 0 ? -2 : -1;
    }

    public void a(float f2) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.getRenderView().setRotation(f2);
        }
    }

    public ViewGroup.LayoutParams b() {
        return this.f11706a.getRenderView().getLayoutParams();
    }

    public View c() {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            return aVar.getRenderView();
        }
        return null;
    }

    public int d() {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            return aVar.getRenderView().getWidth();
        }
        return 0;
    }

    public Bitmap e() {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    public void f() {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void g() {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.getRenderView().requestLayout();
        }
    }

    public int a() {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            return aVar.getRenderView().getHeight();
        }
        return 0;
    }

    public void a(ViewGroup.LayoutParams layoutParams) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.getRenderView().setLayoutParams(layoutParams);
        }
    }

    public void a(Context context, ViewGroup viewGroup, int i2, c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, GSYVideoGLView.c cVar2, float[] fArr, e.s.a.i.c.a aVar, int i3) {
        if (GSYVideoType.getRenderType() == 1) {
            this.f11706a = GSYSurfaceView.a(context, viewGroup, i2, cVar, measureFormVideoParamsListener);
        } else if (GSYVideoType.getRenderType() == 2) {
            this.f11706a = GSYVideoGLView.a(context, viewGroup, i2, cVar, measureFormVideoParamsListener, cVar2, fArr, aVar, i3);
        } else {
            this.f11706a = GSYTextureView.a(context, viewGroup, i2, cVar, measureFormVideoParamsListener);
        }
    }

    public void a(e eVar, boolean z) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.a(eVar, z);
        }
    }

    public void a(File file, boolean z, f fVar) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.a(file, z, fVar);
        }
    }

    public void a(int i2) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.setRenderMode(i2);
        }
    }

    public void a(e.s.a.i.c.a aVar) {
        e.s.a.i.d.a aVar2 = this.f11706a;
        if (aVar2 != null) {
            aVar2.setGLRenderer(aVar);
        }
    }

    public void a(float[] fArr) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.setGLMVPMatrix(fArr);
        }
    }

    public void a(GSYVideoGLView.c cVar) {
        e.s.a.i.d.a aVar = this.f11706a;
        if (aVar != null) {
            aVar.setGLEffectFilter(cVar);
        }
    }

    public static void a(ViewGroup viewGroup, View view) {
        int h2 = h();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(h2, h2);
            layoutParams.addRule(13);
            viewGroup.addView(view, layoutParams);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(h2, h2);
            layoutParams2.gravity = 17;
            viewGroup.addView(view, layoutParams2);
        }
    }
}
