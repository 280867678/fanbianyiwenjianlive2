package com.shuyu.gsyvideoplayer.render.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.g.e;
import com.shuyu.gsyvideoplayer.g.f;
import com.shuyu.gsyvideoplayer.j.b.q;
import com.shuyu.gsyvideoplayer.k.d;
import com.shuyu.gsyvideoplayer.k.j;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLView extends GLSurfaceView implements com.shuyu.gsyvideoplayer.render.view.b.a, com.shuyu.gsyvideoplayer.render.view.a, j.a {
    private static final String x0 = GSYVideoGLView.class.getName();
    public static final int y0 = 0;
    public static final int z0 = 1;
    private com.shuyu.gsyvideoplayer.j.c.a o0;
    private Context p0;
    private j.a r0;
    private j s0;
    private com.shuyu.gsyvideoplayer.render.view.b.a t0;
    private com.shuyu.gsyvideoplayer.render.view.b.c u0;
    private float[] v0;
    private c q0 = new q();
    private int w0 = 0;

    /* loaded from: classes2.dex */
    class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f9572a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f9573b;

        a(f fVar, File file) {
            this.f9572a = fVar;
            this.f9573b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.g.e
        public void a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f9572a.a(false, this.f9573b);
                return;
            }
            d.a(bitmap, this.f9573b);
            this.f9572a.a(true, this.f9573b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class b implements com.shuyu.gsyvideoplayer.render.view.b.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f9575a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ViewGroup f9576b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9577c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ com.shuyu.gsyvideoplayer.render.view.b.c f9578d;
        final /* synthetic */ j.a e;
        final /* synthetic */ int f;

        b(Context context, ViewGroup viewGroup, int i, com.shuyu.gsyvideoplayer.render.view.b.c cVar, j.a aVar, int i2) {
            this.f9575a = context;
            this.f9576b = viewGroup;
            this.f9577c = i;
            this.f9578d = cVar;
            this.e = aVar;
            this.f = i2;
        }

        @Override // com.shuyu.gsyvideoplayer.render.view.b.b
        public void a(com.shuyu.gsyvideoplayer.j.c.a aVar, String str, int i, boolean z) {
            if (z) {
                GSYVideoGLView.a(this.f9575a, this.f9576b, this.f9577c, this.f9578d, this.e, aVar.e(), aVar.f(), aVar, this.f);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        String a(GLSurfaceView gLSurfaceView);
    }

    public GSYVideoGLView(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.p0 = context;
        setEGLContextClientVersion(2);
        this.o0 = new com.shuyu.gsyvideoplayer.j.c.b();
        this.s0 = new j(this, this);
        this.o0.a((GLSurfaceView) this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void b() {
        requestLayout();
        h();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public Bitmap d() {
        com.shuyu.gsyvideoplayer.k.c.b(GSYVideoGLView.class.getSimpleName() + " not support initCoverHigh now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void e() {
        requestLayout();
        onPause();
    }

    public void f() {
        setRenderer(this.o0);
    }

    protected void g() {
        j.a aVar = this.r0;
        if (aVar != null && this.w0 == 1) {
            try {
                int currentVideoWidth = aVar.getCurrentVideoWidth();
                int currentVideoHeight = this.r0.getCurrentVideoHeight();
                if (this.o0 != null) {
                    this.o0.d(this.s0.b());
                    this.o0.c(this.s0.a());
                    this.o0.b(currentVideoWidth);
                    this.o0.a(currentVideoHeight);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getCurrentVideoHeight() {
        j.a aVar = this.r0;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getCurrentVideoWidth() {
        j.a aVar = this.r0;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    public c getEffect() {
        return this.q0;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public com.shuyu.gsyvideoplayer.render.view.b.c getIGSYSurfaceListener() {
        return this.u0;
    }

    public float[] getMVPMatrix() {
        return this.v0;
    }

    public int getMode() {
        return this.w0;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public View getRenderView() {
        return this;
    }

    public com.shuyu.gsyvideoplayer.j.c.a getRenderer() {
        return this.o0;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public int getSizeH() {
        return getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getVideoSarDen() {
        j.a aVar = this.r0;
        if (aVar != null) {
            return aVar.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.k.j.a
    public int getVideoSarNum() {
        j.a aVar = this.r0;
        if (aVar != null) {
            return aVar.getVideoSarNum();
        }
        return 0;
    }

    public void h() {
        com.shuyu.gsyvideoplayer.j.c.a aVar = this.o0;
        if (aVar != null) {
            aVar.h();
        }
    }

    public void i() {
        this.o0.i();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.w0 == 1) {
            super.onMeasure(i, i2);
            this.s0.a(i, i2, (int) getRotation());
            g();
            return;
        }
        this.s0.a(i, i2, (int) getRotation());
        setMeasuredDimension(this.s0.b(), this.s0.a());
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        com.shuyu.gsyvideoplayer.j.c.a aVar = this.o0;
        if (aVar != null) {
            aVar.g();
        }
    }

    public void setCustomRenderer(com.shuyu.gsyvideoplayer.j.c.a aVar) {
        this.o0 = aVar;
        this.o0.a((GLSurfaceView) this);
        g();
    }

    public void setEffect(c cVar) {
        if (cVar != null) {
            this.q0 = cVar;
            this.o0.a(this.q0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void setGLEffectFilter(c cVar) {
        setEffect(cVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void setGLRenderer(com.shuyu.gsyvideoplayer.j.c.a aVar) {
        setCustomRenderer(aVar);
    }

    public void setGSYVideoGLRenderErrorListener(com.shuyu.gsyvideoplayer.render.view.b.b bVar) {
        this.o0.a(bVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void setIGSYSurfaceListener(com.shuyu.gsyvideoplayer.render.view.b.c cVar) {
        setOnGSYSurfaceListener(this);
        this.u0 = cVar;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.v0 = fArr;
            this.o0.a(fArr);
        }
    }

    public void setMode(int i) {
        this.w0 = i;
    }

    public void setOnGSYSurfaceListener(com.shuyu.gsyvideoplayer.render.view.b.a aVar) {
        this.t0 = aVar;
        this.o0.a(this.t0);
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.a
    public void setRenderMode(int i) {
        setMode(i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void setRenderTransform(Matrix matrix) {
        com.shuyu.gsyvideoplayer.k.c.b(GSYVideoGLView.class.getSimpleName() + " not support setRenderTransform now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void setVideoParamsListener(j.a aVar) {
        this.r0 = aVar;
    }

    public void b(e eVar, boolean z) {
        this.o0.a(eVar, z);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.b.a
    public void a(Surface surface) {
        com.shuyu.gsyvideoplayer.render.view.b.c cVar = this.u0;
        if (cVar != null) {
            cVar.a(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public Bitmap a() {
        com.shuyu.gsyvideoplayer.k.c.b(GSYVideoGLView.class.getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void a(e eVar, boolean z) {
        if (eVar != null) {
            b(eVar, z);
            i();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.a
    public void a(File file, boolean z, f fVar) {
        b(new a(fVar, file), z);
        i();
    }

    public static GSYVideoGLView a(Context context, ViewGroup viewGroup, int i, com.shuyu.gsyvideoplayer.render.view.b.c cVar, j.a aVar, c cVar2, float[] fArr, com.shuyu.gsyvideoplayer.j.c.a aVar2, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (aVar2 != null) {
            gSYVideoGLView.setCustomRenderer(aVar2);
        }
        gSYVideoGLView.setEffect(cVar2);
        gSYVideoGLView.setVideoParamsListener(aVar);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(cVar);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.f();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new b(context, viewGroup, i, cVar, aVar, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        com.shuyu.gsyvideoplayer.j.a.a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
