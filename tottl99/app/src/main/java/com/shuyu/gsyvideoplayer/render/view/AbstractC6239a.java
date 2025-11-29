package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6215f;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6216g;
import com.shuyu.gsyvideoplayer.p362p.p364c.AbstractC6230a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.view.a */
/* loaded from: classes.dex */
public interface AbstractC6239a {
    /* renamed from: a */
    Bitmap mo21836a();

    /* renamed from: b */
    void mo21837b(AbstractC6215f abstractC6215f, boolean z);

    /* renamed from: c */
    void mo21838c();

    /* renamed from: d */
    void mo21839d(File file, boolean z, AbstractC6216g abstractC6216g);

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.AbstractC6238c abstractC6238c);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(AbstractC6230a abstractC6230a);

    void setRenderMode(int i);
}
