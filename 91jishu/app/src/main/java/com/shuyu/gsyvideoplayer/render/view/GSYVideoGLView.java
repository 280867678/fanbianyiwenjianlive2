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
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6243g;
import com.shuyu.gsyvideoplayer.p361p.C6255a;
import com.shuyu.gsyvideoplayer.p361p.p362b.C6256a;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.p361p.p363c.C6260b;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6267a;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6268b;
import com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6269c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class GSYVideoGLView extends GLSurfaceView implements AbstractC6267a, AbstractC6266a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private static final String f25368a = GSYVideoGLView.class.getName();

    /* renamed from: b */
    private AbstractC6257a f25369b;

    /* renamed from: c */
    private Context f25370c;

    /* renamed from: e */
    private MeasureHelper.MeasureFormVideoParamsListener f25372e;

    /* renamed from: f */
    private MeasureHelper f25373f;

    /* renamed from: g */
    private AbstractC6267a f25374g;

    /* renamed from: h */
    private AbstractC6269c f25375h;

    /* renamed from: i */
    private float[] f25376i;

    /* renamed from: d */
    private AbstractC6265c f25371d = new C6256a();

    /* renamed from: j */
    private int f25377j = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes.dex */
    class C6263a implements AbstractC6242f {

        /* renamed from: a */
        final /* synthetic */ AbstractC6243g f25378a;

        /* renamed from: b */
        final /* synthetic */ File f25379b;

        C6263a(AbstractC6243g abstractC6243g, File file) {
            GSYVideoGLView.this = r1;
            this.f25378a = abstractC6243g;
            this.f25379b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.AbstractC6242f
        /* renamed from: a */
        public void mo4901a(Bitmap bitmap) {
            AbstractC6243g abstractC6243g;
            boolean z;
            if (bitmap == null) {
                abstractC6243g = this.f25378a;
                z = false;
            } else {
                FileUtils.saveBitmap(bitmap, this.f25379b);
                abstractC6243g = this.f25378a;
                z = true;
            }
            abstractC6243g.result(z, this.f25379b);
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$b */
    /* loaded from: classes.dex */
    public static class C6264b implements AbstractC6268b {

        /* renamed from: a */
        final /* synthetic */ Context f25381a;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f25382b;

        /* renamed from: c */
        final /* synthetic */ int f25383c;

        /* renamed from: d */
        final /* synthetic */ AbstractC6269c f25384d;

        /* renamed from: e */
        final /* synthetic */ MeasureHelper.MeasureFormVideoParamsListener f25385e;

        /* renamed from: f */
        final /* synthetic */ int f25386f;

        C6264b(Context context, ViewGroup viewGroup, int i, AbstractC6269c abstractC6269c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, int i2) {
            this.f25381a = context;
            this.f25382b = viewGroup;
            this.f25383c = i;
            this.f25384d = abstractC6269c;
            this.f25385e = measureFormVideoParamsListener;
            this.f25386f = i2;
        }

        @Override // com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6268b
        /* renamed from: a */
        public void mo4895a(AbstractC6257a abstractC6257a, String str, int i, boolean z) {
            if (z) {
                GSYVideoGLView.m4908e(this.f25381a, this.f25382b, this.f25383c, this.f25384d, this.f25385e, abstractC6257a.mo4923d(), abstractC6257a.m4935e(), abstractC6257a, this.f25386f);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$c */
    /* loaded from: classes.dex */
    public interface AbstractC6265c {
        /* renamed from: a */
        String mo4900a(GLSurfaceView gLSurfaceView);
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m4907f(context);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4907f(context);
    }

    /* renamed from: e */
    public static GSYVideoGLView m4908e(Context context, ViewGroup viewGroup, int i, AbstractC6269c abstractC6269c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, AbstractC6265c abstractC6265c, float[] fArr, AbstractC6257a abstractC6257a, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (abstractC6257a != null) {
            gSYVideoGLView.setCustomRenderer(abstractC6257a);
        }
        gSYVideoGLView.setEffect(abstractC6265c);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(abstractC6269c);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m4906g();
        gSYVideoGLView.m4902xdc6b67d1(new C6264b(context, viewGroup, i, abstractC6269c, measureFormVideoParamsListener, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        C6255a.m4956a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }

    /* renamed from: f */
    private void m4907f(Context context) {
        this.f25370c = context;
        setEGLContextClientVersion(2);
        this.f25369b = new C6260b();
        this.f25373f = new MeasureHelper(this, this);
        this.f25369b.m4924r(this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: a */
    public Bitmap mo4899a() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: b */
    public void mo4898b(AbstractC6242f abstractC6242f, boolean z) {
        if (abstractC6242f != null) {
            m4904i(abstractC6242f, z);
            m4903j();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: c */
    public void mo4897c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    /* renamed from: d */
    public void mo4896d(File file, boolean z, AbstractC6243g abstractC6243g) {
        m4904i(new C6263a(abstractC6243g, file), z);
        m4903j();
    }

    /* renamed from: g */
    public void m4906g() {
        setRenderer(this.f25369b);
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25372e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25372e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6265c getEffect() {
        return this.f25371d;
    }

    public AbstractC6269c getIGSYSurfaceListener() {
        return this.f25375h;
    }

    public float[] getMVPMatrix() {
        return this.f25376i;
    }

    public int getMode() {
        return this.f25377j;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public View getRenderView() {
        return this;
    }

    public AbstractC6257a getRenderer() {
        return this.f25369b;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25372e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25372e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    /* renamed from: h */
    protected void m4905h() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f25372e;
        if (measureFormVideoParamsListener == null || this.f25377j != 1) {
            return;
        }
        try {
            int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
            int currentVideoHeight = this.f25372e.getCurrentVideoHeight();
            AbstractC6257a abstractC6257a = this.f25369b;
            if (abstractC6257a == null) {
                return;
            }
            abstractC6257a.m4928l(this.f25373f.getMeasuredWidth());
            this.f25369b.m4929k(this.f25373f.getMeasuredHeight());
            this.f25369b.m4930j(currentVideoWidth);
            this.f25369b.m4931i(currentVideoHeight);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m4904i(AbstractC6242f abstractC6242f, boolean z) {
        this.f25369b.mo4921p(abstractC6242f, z);
    }

    /* renamed from: j */
    public void m4903j() {
        this.f25369b.mo4920s();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f25377j != 1) {
            this.f25373f.prepareMeasure(i, i2, (int) getRotation());
            setMeasuredDimension(this.f25373f.getMeasuredWidth(), this.f25373f.getMeasuredHeight());
            return;
        }
        super.onMeasure(i, i2);
        this.f25373f.prepareMeasure(i, i2, (int) getRotation());
        m4905h();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        AbstractC6257a abstractC6257a = this.f25369b;
        if (abstractC6257a != null) {
            abstractC6257a.m4934f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p365b.AbstractC6267a
    public void onSurfaceAvailable(Surface surface) {
        AbstractC6269c abstractC6269c = this.f25375h;
        if (abstractC6269c != null) {
            abstractC6269c.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(AbstractC6257a abstractC6257a) {
        this.f25369b = abstractC6257a;
        abstractC6257a.m4924r(this);
        m4905h();
    }

    public void setEffect(AbstractC6265c abstractC6265c) {
        if (abstractC6265c != null) {
            this.f25371d = abstractC6265c;
            this.f25369b.mo4922m(abstractC6265c);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLEffectFilter(AbstractC6265c abstractC6265c) {
        setEffect(abstractC6265c);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setGLRenderer(AbstractC6257a abstractC6257a) {
        setCustomRenderer(abstractC6257a);
    }

    /* renamed from: setGSYVideoGLRenderErrorListener */
    public void m4902xdc6b67d1(AbstractC6268b abstractC6268b) {
        this.f25369b.m4926o(abstractC6268b);
    }

    public void setIGSYSurfaceListener(AbstractC6269c abstractC6269c) {
        setOnGSYSurfaceListener(this);
        this.f25375h = abstractC6269c;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f25376i = fArr;
            this.f25369b.m4925q(fArr);
        }
    }

    public void setMode(int i) {
        this.f25377j = i;
    }

    public void setOnGSYSurfaceListener(AbstractC6267a abstractC6267a) {
        this.f25374g = abstractC6267a;
        this.f25369b.m4927n(abstractC6267a);
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.AbstractC6266a
    public void setRenderMode(int i) {
        setMode(i);
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f25372e = measureFormVideoParamsListener;
    }
}
