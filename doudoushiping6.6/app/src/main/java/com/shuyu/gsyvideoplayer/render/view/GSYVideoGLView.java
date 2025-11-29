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
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11649f;
import com.shuyu.gsyvideoplayer.render.C11683a;
import com.shuyu.gsyvideoplayer.render.p328a.C11700q;
import com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a;
import com.shuyu.gsyvideoplayer.render.p329b.C11713b;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11719a;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11720b;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.FileUtils;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes5.dex */
public class GSYVideoGLView extends GLSurfaceView implements AbstractC11718a, AbstractC11719a, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: a */
    public static final int f39932a = 0;

    /* renamed from: b */
    public static final int f39933b = 1;

    /* renamed from: c */
    private static final String f39934c = "com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView";

    /* renamed from: d */
    private AbstractC11710a f39935d;

    /* renamed from: e */
    private Context f39936e;

    /* renamed from: g */
    private MeasureHelper.MeasureFormVideoParamsListener f39938g;

    /* renamed from: h */
    private MeasureHelper f39939h;

    /* renamed from: i */
    private AbstractC11719a f39940i;

    /* renamed from: j */
    private AbstractC11721c f39941j;

    /* renamed from: k */
    private float[] f39942k;

    /* renamed from: f */
    private AbstractC11717a f39937f = new C11700q();

    /* renamed from: l */
    private int f39943l = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes5.dex */
    public interface AbstractC11717a {
        /* renamed from: a */
        String mo32910a(GLSurfaceView gLSurfaceView);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public View getRenderView() {
        return this;
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m32917a(context);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32917a(context);
    }

    /* renamed from: a */
    private void m32917a(Context context) {
        this.f39936e = context;
        setEGLContextClientVersion(2);
        this.f39935d = new C11713b();
        this.f39939h = new MeasureHelper(this, this);
        this.f39935d.m32955a((GLSurfaceView) this);
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        AbstractC11710a aVar = this.f39935d;
        if (aVar != null) {
            aVar.m32940i();
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f39943l == 1) {
            super.onMeasure(i, i2);
            this.f39939h.prepareMeasure(i, i2, (int) getRotation());
            m32915f();
            return;
        }
        this.f39939h.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f39939h.getMeasuredWidth(), this.f39939h.getMeasuredHeight());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public AbstractC11721c getIGSYSurfaceListener() {
        return this.f39941j;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setIGSYSurfaceListener(AbstractC11721c cVar) {
        setOnGSYSurfaceListener(this);
        this.f39941j = cVar;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11719a
    /* renamed from: a */
    public void mo32902a(Surface surface) {
        AbstractC11721c cVar = this.f39941j;
        if (cVar != null) {
            cVar.onSurfaceAvailable(surface);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public int getSizeH() {
        return getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: a */
    public Bitmap mo32909a() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: b */
    public Bitmap mo32906b() {
        Debuger.printfLog(getClass().getSimpleName() + " not support initCoverHigh now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: a */
    public void mo32908a(AbstractC11648e eVar, boolean z) {
        if (eVar != null) {
            setGSYVideoShotListener(eVar, z);
            m32913h();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: a */
    public void mo32907a(final File file, boolean z, final AbstractC11649f fVar) {
        setGSYVideoShotListener(new AbstractC11648e() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.1
            @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11648e
            /* renamed from: a */
            public void mo32911a(Bitmap bitmap) {
                if (bitmap == null) {
                    fVar.result(false, file);
                    return;
                }
                FileUtils.saveBitmapForGifFrame(bitmap, file);
                fVar.result(true, file);
            }
        }, z);
        m32913h();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: c */
    public void mo32905c() {
        requestLayout();
        onResume();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: d */
    public void mo32904d() {
        requestLayout();
        onPause();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    /* renamed from: e */
    public void mo32903e() {
        requestLayout();
        m32912i();
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setRenderMode(int i) {
        setMode(i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setGLRenderer(AbstractC11710a aVar) {
        setCustomRenderer(aVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setGLEffectFilter(AbstractC11717a aVar) {
        setEffect(aVar);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.AbstractC11718a
    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f39938g = measureFormVideoParamsListener;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39938g;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39938g;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39938g;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39938g;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    /* renamed from: f */
    protected void m32915f() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f39938g;
        if (measureFormVideoParamsListener != null && this.f39943l == 1) {
            try {
                int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
                int currentVideoHeight = this.f39938g.getCurrentVideoHeight();
                if (this.f39935d != null) {
                    this.f39935d.m32958a(this.f39939h.getMeasuredWidth());
                    this.f39935d.m32947b(this.f39939h.getMeasuredHeight());
                    this.f39935d.m32946c(currentVideoWidth);
                    this.f39935d.m32945d(currentVideoHeight);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public void m32914g() {
        setRenderer(this.f39935d);
    }

    public void setGSYVideoGLRenderErrorListener(AbstractC11720b bVar) {
        this.f39935d.m32952a(bVar);
    }

    public void setCustomRenderer(AbstractC11710a aVar) {
        this.f39935d = aVar;
        this.f39935d.m32955a((GLSurfaceView) this);
        m32915f();
    }

    public void setOnGSYSurfaceListener(AbstractC11719a aVar) {
        this.f39940i = aVar;
        this.f39935d.m32953a(this.f39940i);
    }

    public void setEffect(AbstractC11717a aVar) {
        if (aVar != null) {
            this.f39937f = aVar;
            this.f39935d.mo32937a(this.f39937f);
        }
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f39942k = fArr;
            this.f39935d.m32949a(fArr);
        }
    }

    /* renamed from: h */
    public void m32913h() {
        this.f39935d.mo32935c();
    }

    public void setGSYVideoShotListener(AbstractC11648e eVar, boolean z) {
        this.f39935d.mo32938a(eVar, z);
    }

    public int getMode() {
        return this.f39943l;
    }

    public void setMode(int i) {
        this.f39943l = i;
    }

    /* renamed from: i */
    public void m32912i() {
        AbstractC11710a aVar = this.f39935d;
        if (aVar != null) {
            aVar.mo32939a();
        }
    }

    public AbstractC11710a getRenderer() {
        return this.f39935d;
    }

    public AbstractC11717a getEffect() {
        return this.f39937f;
    }

    public float[] getMVPMatrix() {
        return this.f39942k;
    }

    /* renamed from: a */
    public static GSYVideoGLView m32916a(final Context context, final ViewGroup viewGroup, final int i, final AbstractC11721c cVar, final MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, AbstractC11717a aVar, float[] fArr, AbstractC11710a aVar2, final int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (aVar2 != null) {
            gSYVideoGLView.setCustomRenderer(aVar2);
        }
        gSYVideoGLView.setEffect(aVar);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(cVar);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m32914g();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new AbstractC11720b() { // from class: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.2
            @Override // com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11720b
            /* renamed from: a */
            public void mo32901a(AbstractC11710a aVar3, String str, int i3, boolean z) {
                if (z) {
                    GSYVideoGLView.m32916a(context, viewGroup, i, cVar, measureFormVideoParamsListener, aVar3.mo32934d(), aVar3.m32948b(), aVar3, i2);
                }
            }
        });
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        C11683a.m32984a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
