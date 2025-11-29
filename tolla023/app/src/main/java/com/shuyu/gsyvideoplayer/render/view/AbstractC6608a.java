package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6584f;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6585g;
import com.shuyu.gsyvideoplayer.p366p.p368c.AbstractC6599a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.view.a */
/* loaded from: classes.dex */
public interface AbstractC6608a {
    /* renamed from: a */
    Bitmap mo5026a();

    /* renamed from: b */
    void mo5025b(AbstractC6584f abstractC6584f, boolean z);

    /* renamed from: c */
    void mo5024c();

    /* renamed from: d */
    void mo5023d(File file, boolean z, AbstractC6585g abstractC6585g);

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.AbstractC6607c abstractC6607c);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(AbstractC6599a abstractC6599a);

    void setRenderMode(int i);
}
