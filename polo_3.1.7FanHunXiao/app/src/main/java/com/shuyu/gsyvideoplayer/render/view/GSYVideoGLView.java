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
import java.io.File;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p295f.GSYVideoShotSaveListener;
import p067e.p291s.p292a.p298i.GSYRenderView;
import p067e.p291s.p292a.p298i.p299b.NoEffect;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewSimpleRender;
import p067e.p291s.p292a.p298i.p301d.IGSYRenderView;
import p067e.p291s.p292a.p298i.p301d.p302b.GLSurfaceListener;
import p067e.p291s.p292a.p298i.p301d.p302b.GSYVideoGLRenderErrorListener;
import p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class GSYVideoGLView extends GLSurfaceView implements GLSurfaceListener, IGSYRenderView, MeasureHelper.MeasureFormVideoParamsListener {

    /* renamed from: b */
    public GSYVideoGLViewBaseRender f4524b;

    /* renamed from: d */
    public MeasureHelper.MeasureFormVideoParamsListener f4526d;

    /* renamed from: e */
    public MeasureHelper f4527e;

    /* renamed from: f */
    public GLSurfaceListener f4528f;

    /* renamed from: g */
    public IGSYSurfaceListener f4529g;

    /* renamed from: h */
    public float[] f4530h;

    /* renamed from: c */
    public AbstractC1838c f4525c = new NoEffect();

    /* renamed from: i */
    public int f4531i = 0;

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$a */
    /* loaded from: classes2.dex */
    public class C1836a implements GSYVideoShotListener {

        /* renamed from: a */
        public final /* synthetic */ GSYVideoShotSaveListener f4532a;

        /* renamed from: b */
        public final /* synthetic */ File f4533b;

        public C1836a(GSYVideoGLView gSYVideoGLView, GSYVideoShotSaveListener fVar, File file) {
            this.f4532a = fVar;
            this.f4533b = file;
        }

        @Override // p067e.p291s.p292a.p295f.GSYVideoShotListener
        /* renamed from: a */
        public void mo4672a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f4532a.result(false, this.f4533b);
                return;
            }
            FileUtils.saveBitmap(bitmap, this.f4533b);
            this.f4532a.result(true, this.f4533b);
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$b */
    /* loaded from: classes2.dex */
    public static class C1837b implements GSYVideoGLRenderErrorListener {

        /* renamed from: a */
        public final /* synthetic */ Context f4534a;

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f4535b;

        /* renamed from: c */
        public final /* synthetic */ int f4536c;

        /* renamed from: d */
        public final /* synthetic */ IGSYSurfaceListener f4537d;

        /* renamed from: e */
        public final /* synthetic */ MeasureHelper.MeasureFormVideoParamsListener f4538e;

        /* renamed from: f */
        public final /* synthetic */ int f4539f;

        public C1837b(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, int i2) {
            this.f4534a = context;
            this.f4535b = viewGroup;
            this.f4536c = i;
            this.f4537d = cVar;
            this.f4538e = measureFormVideoParamsListener;
            this.f4539f = i2;
        }

        @Override // p067e.p291s.p292a.p298i.p301d.p302b.GSYVideoGLRenderErrorListener
        /* renamed from: a */
        public void mo4583a(GSYVideoGLViewBaseRender aVar, String str, int i, boolean z) {
            if (z) {
                GSYVideoGLView.m18475a(this.f4534a, this.f4535b, this.f4536c, this.f4537d, this.f4538e, aVar.mo4597a(), aVar.m4602b(), aVar, this.f4539f);
            }
        }
    }

    /* renamed from: com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView$c */
    /* loaded from: classes2.dex */
    public interface AbstractC1838c {
        /* renamed from: a */
        String mo4613a(GLSurfaceView gLSurfaceView);
    }

    public GSYVideoGLView(Context context) {
        super(context);
        m18476a(context);
    }

    /* renamed from: a */
    public final void m18476a(Context context) {
        setEGLContextClientVersion(2);
        this.f4524b = new GSYVideoGLViewSimpleRender();
        this.f4527e = new MeasureHelper(this, this);
        this.f4524b.m4609a((GLSurfaceView) this);
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: b */
    public void mo4584b() {
        requestLayout();
        onResume();
    }

    /* renamed from: c */
    public void m18474c() {
        setRenderer(this.f4524b);
    }

    /* renamed from: d */
    public void m18473d() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4526d;
        if (measureFormVideoParamsListener != null && this.f4531i == 1) {
            try {
                int currentVideoWidth = measureFormVideoParamsListener.getCurrentVideoWidth();
                int currentVideoHeight = this.f4526d.getCurrentVideoHeight();
                if (this.f4524b != null) {
                    this.f4524b.m4598d(this.f4527e.getMeasuredWidth());
                    this.f4524b.m4599c(this.f4527e.getMeasuredHeight());
                    this.f4524b.m4601b(currentVideoWidth);
                    this.f4524b.m4612a(currentVideoHeight);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public void m18472e() {
        this.f4524b.mo4593d();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoHeight() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4526d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getCurrentVideoWidth() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4526d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getCurrentVideoWidth();
        }
        return 0;
    }

    public AbstractC1838c getEffect() {
        return this.f4525c;
    }

    public IGSYSurfaceListener getIGSYSurfaceListener() {
        return this.f4529g;
    }

    public float[] getMVPMatrix() {
        return this.f4530h;
    }

    public int getMode() {
        return this.f4531i;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public View getRenderView() {
        return this;
    }

    public GSYVideoGLViewBaseRender getRenderer() {
        return this.f4524b;
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarDen() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4526d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.utils.MeasureHelper.MeasureFormVideoParamsListener
    public int getVideoSarNum() {
        MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener = this.f4526d;
        if (measureFormVideoParamsListener != null) {
            return measureFormVideoParamsListener.getVideoSarNum();
        }
        return 0;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f4531i == 1) {
            super.onMeasure(i, i2);
            this.f4527e.prepareMeasure(i, i2, (int) getRotation());
            m18473d();
            return;
        }
        this.f4527e.prepareMeasure(i, i2, (int) getRotation());
        setMeasuredDimension(this.f4527e.getMeasuredWidth(), this.f4527e.getMeasuredHeight());
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        GSYVideoGLViewBaseRender aVar = this.f4524b;
        if (aVar != null) {
            aVar.m4600c();
        }
    }

    @Override // p067e.p291s.p292a.p298i.p301d.p302b.GLSurfaceListener
    public void onSurfaceAvailable(Surface surface) {
        IGSYSurfaceListener cVar = this.f4529g;
        if (cVar != null) {
            cVar.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(GSYVideoGLViewBaseRender aVar) {
        this.f4524b = aVar;
        this.f4524b.m4609a((GLSurfaceView) this);
        m18473d();
    }

    public void setEffect(AbstractC1838c cVar) {
        if (cVar != null) {
            this.f4525c = cVar;
            this.f4524b.mo4596a(this.f4525c);
        }
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLEffectFilter(AbstractC1838c cVar) {
        setEffect(cVar);
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setGLRenderer(GSYVideoGLViewBaseRender aVar) {
        setCustomRenderer(aVar);
    }

    public void setGSYVideoGLRenderErrorListener(GSYVideoGLRenderErrorListener bVar) {
        this.f4524b.m4606a(bVar);
    }

    public void setGSYVideoShotListener(GSYVideoShotListener eVar, boolean z) {
        this.f4524b.mo4595a(eVar, z);
    }

    public void setIGSYSurfaceListener(IGSYSurfaceListener cVar) {
        setOnGSYSurfaceListener(this);
        this.f4529g = cVar;
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f4530h = fArr;
            this.f4524b.m4603a(fArr);
        }
    }

    public void setMode(int i) {
        this.f4531i = i;
    }

    public void setOnGSYSurfaceListener(GLSurfaceListener aVar) {
        this.f4528f = aVar;
        this.f4524b.m4607a(this.f4528f);
    }

    @Override // android.opengl.GLSurfaceView, p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    public void setRenderMode(int i) {
        setMode(i);
    }

    public void setRenderTransform(Matrix matrix) {
        Debuger.printfLog(GSYVideoGLView.class.getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener) {
        this.f4526d = measureFormVideoParamsListener;
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18476a(context);
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public Bitmap mo4587a() {
        Debuger.printfLog(GSYVideoGLView.class.getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public void mo4586a(GSYVideoShotListener eVar, boolean z) {
        if (eVar != null) {
            setGSYVideoShotListener(eVar, z);
            m18472e();
        }
    }

    @Override // p067e.p291s.p292a.p298i.p301d.IGSYRenderView
    /* renamed from: a */
    public void mo4585a(File file, boolean z, GSYVideoShotSaveListener fVar) {
        setGSYVideoShotListener(new C1836a(this, fVar, file), z);
        m18472e();
    }

    /* renamed from: a */
    public static GSYVideoGLView m18475a(Context context, ViewGroup viewGroup, int i, IGSYSurfaceListener cVar, MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener, AbstractC1838c cVar2, float[] fArr, GSYVideoGLViewBaseRender aVar, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (aVar != null) {
            gSYVideoGLView.setCustomRenderer(aVar);
        }
        gSYVideoGLView.setEffect(cVar2);
        gSYVideoGLView.setVideoParamsListener(measureFormVideoParamsListener);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(cVar);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m18474c();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new C1837b(context, viewGroup, i, cVar, measureFormVideoParamsListener, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        }
        GSYRenderView.m4626a(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }
}
