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
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import e.s.a.f.e;
import e.s.a.f.f;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLView extends GLSurfaceView implements e.s.a.i.d.b.a, e.s.a.i.d.a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: b  reason: collision with root package name */
    public e.s.a.i.c.a f3048b;

    /* renamed from: d  reason: collision with root package name */
    public MeasureHelper.MeasureFormVideoParamsListener f3050d;

    /* renamed from: e  reason: collision with root package name */
    public MeasureHelper f3051e;

    /* renamed from: f  reason: collision with root package name */
    public e.s.a.i.d.b.a f3052f;

    /* renamed from: g  reason: collision with root package name */
    public e.s.a.i.d.b.c f3053g;

    /* renamed from: h  reason: collision with root package name */
    public float[] f3054h;

    /* renamed from: c  reason: collision with root package name */
    public c f3049c = new e.s.a.i.b.a();

    /* renamed from: i  reason: collision with root package name */
    public int f3055i = 0;

    /* loaded from: classes2.dex */
    public class a implements e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f3056a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f3057b;

        public a(GSYVideoGLView gSYVideoGLView, f fVar, File file) {
            this.f3056a = fVar;
            this.f3057b = file;
        }

        @Override // e.s.a.f.e
        public void a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f3056a.result(false, this.f3057b);
                return;
            }
            FileUtils.saveBitmap(bitmap, this.f3057b);
            this.f3056a.result(true, this.f3057b);
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements e.s.a.i.d.b.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f3058a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup f3059b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f3060c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ e.s.a.i.d.b.c f3061d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ MeasureHelper.MeasureFormVideoParamsListener f3062e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f3063f;

        public b(Context context, ViewGroup viewGroup, int i2, e.s.a.i.d.b.c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, int i3) {
            this.f3058a = context;
            this.f3059b = viewGroup;
            this.f3060c = i2;
            this.f3061d = cVar;
            this.f3062e = measureFormVideoParamsListener;
            this.f3063f = i3;
        }

        @Override // e.s.a.i.d.b.b
        public void a(e.s.a.i.c.a aVar, String str, int i2, boolean z) {
            if (z) {
                GSYVideoGLView.a(this.f3058a, this.f3059b, this.f3060c, this.f3061d, this.f3062e, aVar.a(), aVar.b(), aVar, this.f3063f);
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

    public final void a(Context context) {
        setEGLContextClientVersion(2);
        this.f3048b = new e.s.a.i.c.b();
        this.f3051e = new MeasureHelper(this, this);
        this.f3048b.a((GLSurfaceView) this);
    }

    @Override // e.s.a.i.d.a
    public void b() {
        requestLayout();
        onResume();
    }

    public void c() {
        setRenderer(this.f3048b);
    }

    public void d() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3050d;
        if (measureFormVideoParamsListener != null && this.f3055i == 1) {
            try {
                int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
                int currentVideoHeight = this.f3050d.getCurrentVideoHeight();
                if (this.f3048b != null) {
                    this.f3048b.d(this.f3051e.getMeasuredWidth());
                    this.f3048b.c(this.f3051e.getMeasuredHeight());
                    this.f3048b.b(currentVideoWidth);
                    this.f3048b.a(currentVideoHeight);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void e() {
        this.f3048b.d();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3050d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3050d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public c getEffect() {
        return this.f3049c;
    }

    public e.s.a.i.d.b.c getIGSYSurfaceListener() {
        return this.f3053g;
    }

    public float[] getMVPMatrix() {
        return this.f3054h;
    }

    public int getMode() {
        return this.f3055i;
    }

    @Override // e.s.a.i.d.a
    public View getRenderView() {
        return this;
    }

    public e.s.a.i.c.a getRenderer() {
        return this.f3048b;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3050d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f3050d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.f3055i == 1) {
            super.onMeasure(i2, i3);
            this.f3051e.prepareMeasure(i2, i3, (int) getRotation());
            d();
            return;
        }
        this.f3051e.prepareMeasure(i2, i3, (int) getRotation());
        setMeasuredDimension(this.f3051e.getMeasuredWidth(), this.f3051e.getMeasuredHeight());
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        e.s.a.i.c.a aVar = this.f3048b;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // e.s.a.i.d.b.a
    public void onSurfaceAvailable(Surface surface) {
        e.s.a.i.d.b.c cVar = this.f3053g;
        if (cVar != null) {
            cVar.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(e.s.a.i.c.a aVar) {
        this.f3048b = aVar;
        this.f3048b.a((GLSurfaceView) this);
        d();
    }

    public void setEffect(c cVar) {
        if (cVar != null) {
            this.f3049c = cVar;
            this.f3048b.a(this.f3049c);
        }
    }

    @Override // e.s.a.i.d.a
    public void setGLEffectFilter(c cVar) {
        setEffect(cVar);
    }

    @Override // e.s.a.i.d.a
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // e.s.a.i.d.a
    public void setGLRenderer(e.s.a.i.c.a aVar) {
        setCustomRenderer(aVar);
    }

    public void setGSYVideoGLRenderErrorListener(e.s.a.i.d.b.b bVar) {
        this.f3048b.a(bVar);
    }

    public void setGSYVideoShotListener(e eVar, boolean z) {
        this.f3048b.a(eVar, z);
    }

    public void setIGSYSurfaceListener(e.s.a.i.d.b.c cVar) {
        setOnGSYSurfaceListener(this);
        this.f3053g = cVar;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f3054h = fArr;
            this.f3048b.a(fArr);
        }
    }

    public void setMode(int i2) {
        this.f3055i = i2;
    }

    public void setOnGSYSurfaceListener(e.s.a.i.d.b.a aVar) {
        this.f3052f = aVar;
        this.f3048b.a(this.f3052f);
    }

    @Override // android.opengl.GLSurfaceView, e.s.a.i.d.a
    public void setRenderMode(int i2) {
        setMode(i2);
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(GSYVideoGLView.class.getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f3050d = measureFormVideoParamsListener;
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    @Override // e.s.a.i.d.a
    public Bitmap a() {
        Debuger.printfLog(GSYVideoGLView.class.getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // e.s.a.i.d.a
    public void a(e eVar, boolean z) {
        if (eVar != null) {
            setGSYVideoShotListener(eVar, z);
            e();
        }
    }

    @Override // e.s.a.i.d.a
    public void a(File file, boolean z, f fVar) {
        setGSYVideoShotListener(new a(this, fVar, file), z);
        e();
    }

    public static GSYVideoGLView a(Context context, ViewGroup viewGroup, int i2, e.s.a.i.d.b.c cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, c cVar2, float[] fArr, e.s.a.i.c.a aVar, int i3) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (aVar != null) {
            gSYVideoGLView.setCustomRenderer(aVar);
        }
        gSYVideoGLView.setEffect(cVar2);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i3);
        gSYVideoGLView.setIGSYSurfaceListener(cVar);
        gSYVideoGLView.setRotation(i2);
        gSYVideoGLView.c();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new b(context, viewGroup, i2, cVar, measureFormVideoParamsListener, i3));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        e.s.a.i.a.a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
