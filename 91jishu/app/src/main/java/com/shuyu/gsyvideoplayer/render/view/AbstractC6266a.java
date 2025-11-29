package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6242f;
import com.shuyu.gsyvideoplayer.p358m.AbstractC6243g;
import com.shuyu.gsyvideoplayer.p361p.p363c.AbstractC6257a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.view.a */
/* loaded from: classes.dex */
public interface AbstractC6266a {
    /* renamed from: a */
    Bitmap mo4899a();

    /* renamed from: b */
    void mo4898b(AbstractC6242f abstractC6242f, boolean z);

    /* renamed from: c */
    void mo4897c();

    /* renamed from: d */
    void mo4896d(File file, boolean z, AbstractC6243g abstractC6243g);

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.AbstractC6265c abstractC6265c);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(AbstractC6257a abstractC6257a);

    void setRenderMode(int i);
}
