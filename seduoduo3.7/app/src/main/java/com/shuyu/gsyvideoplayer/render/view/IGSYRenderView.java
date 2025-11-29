package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotSaveListener;
import com.shuyu.gsyvideoplayer.render.glrender.GSYVideoGLViewBaseRender;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;

/* loaded from: classes2.dex */
public interface IGSYRenderView {
    /* renamed from: a */
    Bitmap mo8340a();

    /* renamed from: a */
    void mo8339a(GSYVideoShotListener gSYVideoShotListener, boolean z);

    /* renamed from: a */
    void mo8338a(File file, boolean z, GSYVideoShotSaveListener gSYVideoShotSaveListener);

    /* renamed from: b */
    void mo8337b();

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.ShaderInterface shaderInterface);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(GSYVideoGLViewBaseRender gSYVideoGLViewBaseRender);

    void setRenderMode(int i);
}
