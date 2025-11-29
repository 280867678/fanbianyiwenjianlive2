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
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6585g;
import com.shuyu.gsyvideoplayer.p366p.C6597a;
import com.shuyu.gsyvideoplayer.p366p.p367b.C6598a;
import com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a;
import com.shuyu.gsyvideoplayer.p366p.p368c.C6602b;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6609a;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6610b;
import com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6611c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class GSYVideoGLView extends GLSurfaceView implements AbstractC6609a, AbstractC6608a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    private static final String f26126a = GSYVideoGLView.class.getName();

    /* renamed from: b */
    private AbstractC6599a f26127b;

    /* renamed from: c */
    private Context f26128c;

    /* renamed from: e */
    private MeasureHelper.MeasureFormVideoParamsListener f26130e;

    /* renamed from: f */
    private MeasureHelper f26131f;

    /* renamed from: g */
    private AbstractC6609a f26132g;

    /* renamed from: h */
    private AbstractC6611c f26133h;

    /* renamed from: i */
    private float[] f26134i;

    /* renamed from: d */
    private AbstractC6607c f26129d = new C6598a();

    /* renamed from: j */
    private int f26135j = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes.dex */
    class C6605a implements AbstractC6584f {

        /* renamed from: a */
        final /* synthetic */ AbstractC6585g f26136a;

        /* renamed from: b */
        final /* synthetic */ File f26137b;

        C6605a(AbstractC6585g abstractC6585g, File file) {
            GSYVideoGLView.this = r1;
            this.f26136a = abstractC6585g;
            this.f26137b = file;
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.AbstractC6584f
        /* renamed from: a */
        public void mo5028a(Bitmap bitmap) {
            AbstractC6585g abstractC6585g;
            boolean z;
            if (bitmap == null) {
                abstractC6585g = this.f26136a;
                z = false;
            } else {
                FileUtils.saveBitmap(bitmap, this.f26137b);
                abstractC6585g = this.f26136a;
                z = true;
            }
            abstractC6585g.result(z, this.f26137b);
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$b */
    /* loaded from: classes.dex */
    public static class C6606b implements AbstractC6610b {

        /* renamed from: a */
        final /* synthetic */ Context f26139a;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f26140b;

        /* renamed from: c */
        final /* synthetic */ int f26141c;

        /* renamed from: d */
        final /* synthetic */ AbstractC6611c f26142d;

        /* renamed from: e */
        final /* synthetic */ MeasureHelper.MeasureFormVideoParamsListener f26143e;

        /* renamed from: f */
        final /* synthetic */ int f26144f;

        C6606b(Context context, ViewGroup viewGroup, int i, AbstractC6611c abstractC6611c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, int i2) {
            this.f26139a = context;
            this.f26140b = viewGroup;
            this.f26141c = i;
            this.f26142d = abstractC6611c;
            this.f26143e = measureFormVideoParamsListener;
            this.f26144f = i2;
        }

        @Override // com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6610b
        /* renamed from: a */
        public void mo5022a(AbstractC6599a abstractC6599a, String str, int i, boolean z) {
            if (z) {
                GSYVideoGLView.m5035e(this.f26139a, this.f26140b, this.f26141c, this.f26142d, this.f26143e, abstractC6599a.mo5050d(), abstractC6599a.m5062e(), abstractC6599a, this.f26144f);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$c */
    /* loaded from: classes.dex */
    public interface AbstractC6607c {
        /* renamed from: a */
        String mo5027a(GLSurfaceView gLSurfaceView);
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m5034f(context);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5034f(context);
    }

    /* renamed from: e */
    public static GSYVideoGLView m5035e(Context context, ViewGroup viewGroup, int i, AbstractC6611c abstractC6611c, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, AbstractC6607c abstractC6607c, float[] fArr, AbstractC6599a abstractC6599a, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (abstractC6599a != null) {
            gSYVideoGLView.setCustomRenderer(abstractC6599a);
        }
        gSYVideoGLView.setEffect(abstractC6607c);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(abstractC6611c);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m5033g();
        gSYVideoGLView.m5029xdc6b67d1(new C6606b(context, viewGroup, i, abstractC6611c, measureFormVideoParamsListener, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        C6597a.m5083a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }

    /* renamed from: f */
    private void m5034f(Context context) {
        this.f26128c = context;
        setEGLContextClientVersion(2);
        this.f26127b = new C6602b();
        this.f26131f = new MeasureHelper(this, this);
        this.f26127b.m5051r(this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: a */
    public Bitmap mo5026a() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: b */
    public void mo5025b(AbstractC6584f abstractC6584f, boolean z) {
        if (abstractC6584f != null) {
            m5031i(abstractC6584f, z);
            m5030j();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: c */
    public void mo5024c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    /* renamed from: d */
    public void mo5023d(File file, boolean z, AbstractC6585g abstractC6585g) {
        m5031i(new C6605a(abstractC6585g, file), z);
        m5030j();
    }

    /* renamed from: g */
    public void m5033g() {
        setRenderer(this.f26127b);
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26130e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26130e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC6607c getEffect() {
        return this.f26129d;
    }

    public AbstractC6611c getIGSYSurfaceListener() {
        return this.f26133h;
    }

    public float[] getMVPMatrix() {
        return this.f26134i;
    }

    public int getMode() {
        return this.f26135j;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public View getRenderView() {
        return this;
    }

    public AbstractC6599a getRenderer() {
        return this.f26127b;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26130e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26130e;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    /* renamed from: h */
    protected void m5032h() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f26130e;
        if (measureFormVideoParamsListener == null || this.f26135j != 1) {
            return;
        }
        try {
            int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
            int currentVideoHeight = this.f26130e.getCurrentVideoHeight();
            AbstractC6599a abstractC6599a = this.f26127b;
            if (abstractC6599a == null) {
                return;
            }
            abstractC6599a.m5055l(this.f26131f.getMeasuredWidth());
            this.f26127b.m5056k(this.f26131f.getMeasuredHeight());
            this.f26127b.m5057j(currentVideoWidth);
            this.f26127b.m5058i(currentVideoHeight);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m5031i(AbstractC6584f abstractC6584f, boolean z) {
        this.f26127b.mo5048p(abstractC6584f, z);
    }

    /* renamed from: j */
    public void m5030j() {
        this.f26127b.mo5047s();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f26135j != 1) {
            this.f26131f.prepareMeasure(i, i2, (int) getRotation());
            setMeasuredDimension(this.f26131f.getMeasuredWidth(), this.f26131f.getMeasuredHeight());
            return;
        }
        super.onMeasure(i, i2);
        this.f26131f.prepareMeasure(i, i2, (int) getRotation());
        m5032h();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        AbstractC6599a abstractC6599a = this.f26127b;
        if (abstractC6599a != null) {
            abstractC6599a.m5061f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p370b.AbstractC6609a
    public void onSurfaceAvailable(Surface surface) {
        AbstractC6611c abstractC6611c = this.f26133h;
        if (abstractC6611c != null) {
            abstractC6611c.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(AbstractC6599a abstractC6599a) {
        this.f26127b = abstractC6599a;
        abstractC6599a.m5051r(this);
        m5032h();
    }

    public void setEffect(AbstractC6607c abstractC6607c) {
        if (abstractC6607c != null) {
            this.f26129d = abstractC6607c;
            this.f26127b.mo5049m(abstractC6607c);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLEffectFilter(AbstractC6607c abstractC6607c) {
        setEffect(abstractC6607c);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setGLRenderer(AbstractC6599a abstractC6599a) {
        setCustomRenderer(abstractC6599a);
    }

    /* renamed from: setGSYVideoGLRenderErrorListener */
    public void m5029xdc6b67d1(AbstractC6610b abstractC6610b) {
        this.f26127b.m5053o(abstractC6610b);
    }

    public void setIGSYSurfaceListener(AbstractC6611c abstractC6611c) {
        setOnGSYSurfaceListener(this);
        this.f26133h = abstractC6611c;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f26134i = fArr;
            this.f26127b.m5052q(fArr);
        }
    }

    public void setMode(int i) {
        this.f26135j = i;
    }

    public void setOnGSYSurfaceListener(AbstractC6609a abstractC6609a) {
        this.f26132g = abstractC6609a;
        this.f26127b.m5054n(abstractC6609a);
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.AbstractC6608a
    public void setRenderMode(int i) {
        setMode(i);
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f26130e = measureFormVideoParamsListener;
    }
}
