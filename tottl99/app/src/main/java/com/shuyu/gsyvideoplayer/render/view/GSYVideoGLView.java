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
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6216g;
import com.shuyu.gsyvideoplayer.p362p.C6228a;
import com.shuyu.gsyvideoplayer.p362p.p363b.C6229a;
import com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a;
import com.shuyu.gsyvideoplayer.p362p.p364c.C6233b;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6240a;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6241b;
import com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6242c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class GSYVideoGLView extends GLSurfaceView implements AbstractC6240a, AbstractC6239a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private static final String f23214a = GSYVideoGLView.class.getName();

    /* renamed from: b */
    private AbstractC6230a f23215b;

    /* renamed from: c */
    private Context f23216c;

    /* renamed from: e */
    private MeasureHelper.MeasureFormVideoParamsListener f23218e;

    /* renamed from: f */
    private MeasureHelper f23219f;

    /* renamed from: g */
    private AbstractC6240a f23220g;

    /* renamed from: h */
    private AbstractC6242c f23221h;

    /* renamed from: i */
    private float[] f23222i;

    /* renamed from: d */
    private AbstractC6238c f23217d = new C6229a();

    /* renamed from: j */
    private int f23223j = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes.dex */
    class C6236a implements AbstractC6215f {

        /* renamed from: a */
        final /* synthetic */ AbstractC6216g f23224a;

        /* renamed from: b */
        final /* synthetic */ File f23225b;

        C6236a(AbstractC6216g abstractC6216g, File file) {
            GSYVideoGLView.this = r1;
            this.f23224a = abstractC6216g;
            this.f23225b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.AbstractC6215f
        /* renamed from: a */
        public void mo22586a(Bitmap bitmap) {
            AbstractC6216g abstractC6216g;
            boolean z;
            if (bitmap == null) {
                abstractC6216g = this.f23224a;
                z = false;
            } else {
                FileUtils.saveBitmap(bitmap, this.f23225b);
                abstractC6216g = this.f23224a;
                z = true;
            }
            abstractC6216g.result(z, this.f23225b);
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$b */
    /* loaded from: classes.dex */
    public static class C6237b implements AbstractC6241b {

        /* renamed from: a */
        final /* synthetic */ Context f23227a;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f23228b;

        /* renamed from: c */
        final /* synthetic */ int f23229c;

        /* renamed from: d */
        final /* synthetic */ AbstractC6242c f23230d;

        /* renamed from: e */
        final /* synthetic */ MeasureHelper.MeasureFormVideoParamsListener f23231e;

        /* renamed from: f */
        final /* synthetic */ int f23232f;

        C6237b(Context context, ViewGroup viewGroup, int i, AbstractC6242c abstractC6242c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, int i2) {
            this.f23227a = context;
            this.f23228b = viewGroup;
            this.f23229c = i;
            this.f23230d = abstractC6242c;
            this.f23231e = measureFormVideoParamsListener;
            this.f23232f = i2;
        }

        @Override // com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6241b
        /* renamed from: a */
        public void mo22728a(AbstractC6230a abstractC6230a, String str, int i, boolean z) {
            if (z) {
                GSYVideoGLView.m27142e(this.f23227a, this.f23228b, this.f23229c, this.f23230d, this.f23231e, abstractC6230a.mo22653d(), abstractC6230a.mo22654e(), abstractC6230a, this.f23232f);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$c */
    /* loaded from: classes.dex */
    public interface AbstractC6238c {
        /* renamed from: a */
        String mo22649a(GLSurfaceView gLSurfaceView);
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m27143f(context);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m27143f(context);
    }

    /* renamed from: e */
    public static GSYVideoGLView m27142e(Context context, ViewGroup viewGroup, int i, AbstractC6242c abstractC6242c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, AbstractC6238c abstractC6238c, float[] fArr, AbstractC6230a abstractC6230a, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (abstractC6230a != null) {
            gSYVideoGLView.setCustomRenderer(abstractC6230a);
        }
        gSYVideoGLView.setEffect(abstractC6238c);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(abstractC6242c);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.mo22705g();
        gSYVideoGLView.m32919xdc6b67d1(new C6237b(context, viewGroup, i, abstractC6242c, measureFormVideoParamsListener, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        C6228a.m27080a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }

    /* renamed from: f */
    private void m27143f(Context context) {
        this.f23216c = context;
        setEGLContextClientVersion(2);
        this.f23215b = new C6233b();
        this.f23219f = new MeasureHelper(this, this);
        this.f23215b.mo22667r(this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: a */
    public Bitmap mo21836a() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: b */
    public void mo21837b(AbstractC6215f abstractC6215f, boolean z) {
        if (abstractC6215f != null) {
            mo22714i(abstractC6215f, z);
            mo22715j();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: c */
    public void mo21838c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    /* renamed from: d */
    public void mo21839d(File file, boolean z, AbstractC6216g abstractC6216g) {
        mo22714i(new C6236a(abstractC6216g, file), z);
        mo22715j();
    }

    /* renamed from: g */
    public void mo22705g() {
        setRenderer(this.f23215b);
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23218e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23218e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6238c getEffect() {
        return this.f23217d;
    }

    public AbstractC6242c getIGSYSurfaceListener() {
        return this.f23221h;
    }

    public float[] getMVPMatrix() {
        return this.f23222i;
    }

    public int getMode() {
        return this.f23223j;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public View getRenderView() {
        return this;
    }

    public AbstractC6230a getRenderer() {
        return this.f23215b;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23218e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23218e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    /* renamed from: h */
    protected void mo22713h() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f23218e;
        if (measureFormVideoParamsListener == null || this.f23223j != 1) {
            return;
        }
        try {
            int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
            int currentVideoHeight = this.f23218e.getCurrentVideoHeight();
            AbstractC6230a abstractC6230a = this.f23215b;
            if (abstractC6230a == null) {
                return;
            }
            abstractC6230a.mo22661l(this.f23219f.getMeasuredWidth());
            this.f23215b.mo22660k(this.f23219f.getMeasuredHeight());
            this.f23215b.mo22659j(currentVideoWidth);
            this.f23215b.mo22658i(currentVideoHeight);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public void mo22714i(AbstractC6215f abstractC6215f, boolean z) {
        this.f23215b.mo22665p(abstractC6215f, z);
    }

    /* renamed from: j */
    public void mo22715j() {
        this.f23215b.mo22668s();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f23223j != 1) {
            this.f23219f.prepareMeasure(i, i2, (int) getRotation());
            setMeasuredDimension(this.f23219f.getMeasuredWidth(), this.f23219f.getMeasuredHeight());
            return;
        }
        super.onMeasure(i, i2);
        this.f23219f.prepareMeasure(i, i2, (int) getRotation());
        mo22713h();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        AbstractC6230a abstractC6230a = this.f23215b;
        if (abstractC6230a != null) {
            abstractC6230a.mo22655f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p366b.AbstractC6240a
    public void onSurfaceAvailable(Surface surface) {
        AbstractC6242c abstractC6242c = this.f23221h;
        if (abstractC6242c != null) {
            abstractC6242c.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(AbstractC6230a abstractC6230a) {
        this.f23215b = abstractC6230a;
        abstractC6230a.mo22667r(this);
        mo22713h();
    }

    public void setEffect(AbstractC6238c abstractC6238c) {
        if (abstractC6238c != null) {
            this.f23217d = abstractC6238c;
            this.f23215b.mo22662m(abstractC6238c);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLEffectFilter(AbstractC6238c abstractC6238c) {
        setEffect(abstractC6238c);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setGLRenderer(AbstractC6230a abstractC6230a) {
        setCustomRenderer(abstractC6230a);
    }

    /* renamed from: setGSYVideoGLRenderErrorListener */
    public void m32919xdc6b67d1(AbstractC6241b abstractC6241b) {
        this.f23215b.mo22664o(abstractC6241b);
    }

    public void setIGSYSurfaceListener(AbstractC6242c abstractC6242c) {
        setOnGSYSurfaceListener(this);
        this.f23221h = abstractC6242c;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f23222i = fArr;
            this.f23215b.mo22666q(fArr);
        }
    }

    public void setMode(int i) {
        this.f23223j = i;
    }

    public void setOnGSYSurfaceListener(AbstractC6240a abstractC6240a) {
        this.f23220g = abstractC6240a;
        this.f23215b.mo22663n(abstractC6240a);
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.AbstractC6239a
    public void setRenderMode(int i) {
        setMode(i);
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f23218e = measureFormVideoParamsListener;
    }
}
