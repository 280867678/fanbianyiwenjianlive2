package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.p296f.MeasureHelper;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p300a.IGSYSurfaceListener;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.view.a */
/* loaded from: classes2.dex */
public interface IGSYRenderView {
    /* renamed from: a */
    Bitmap mo5211a();

    /* renamed from: a */
    void mo5210a(GSYVideoShotListener eVar, boolean z);

    /* renamed from: a */
    void mo5209a(File file, boolean z, GSYVideoShotSaveListener fVar);

    /* renamed from: b */
    Bitmap mo5208b();

    /* renamed from: c */
    void mo5207c();

    /* renamed from: d */
    void mo5206d();

    /* renamed from: e */
    void mo5205e();

    IGSYSurfaceListener getIGSYSurfaceListener();

    View getRenderView();

    int getSizeH();

    int getSizeW();

    void setGLEffectFilter(GSYVideoGLView.AbstractC5681a aVar);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(GSYVideoGLViewBaseRender aVar);

    void setIGSYSurfaceListener(IGSYSurfaceListener cVar);

    void setRenderMode(int i);

    void setRenderTransform(Matrix matrix);

    void setVideoParamsListener(MeasureHelper.AbstractC5669a aVar);
}
