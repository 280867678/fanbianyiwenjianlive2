package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p325f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p329a.IGSYSurfaceListener;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.view.a */
/* loaded from: classes2.dex */
public interface IGSYRenderView {
    /* renamed from: a */
    Bitmap mo5132a();

    /* renamed from: a */
    void mo5131a(GSYVideoShotListener eVar, boolean z);

    /* renamed from: a */
    void mo5130a(File file, boolean z, GSYVideoShotSaveListener fVar);

    /* renamed from: b */
    Bitmap mo5129b();

    /* renamed from: c */
    void mo5128c();

    /* renamed from: d */
    void mo5127d();

    /* renamed from: e */
    void mo5126e();

    IGSYSurfaceListener getIGSYSurfaceListener();

    View getRenderView();

    int getSizeH();

    int getSizeW();

    void setGLEffectFilter(GSYVideoGLView.AbstractC6753a aVar);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(GSYVideoGLViewBaseRender aVar);

    void setIGSYSurfaceListener(IGSYSurfaceListener cVar);

    void setRenderMode(int i);

    void setRenderTransform(Matrix matrix);

    void setVideoParamsListener(MeasureHelper.AbstractC6741a aVar);
}
