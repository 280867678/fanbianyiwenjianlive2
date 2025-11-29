package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11648e;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11649f;
import com.shuyu.gsyvideoplayer.render.p329b.AbstractC11710a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.render.view.p330a.AbstractC11721c;
import com.shuyu.gsyvideoplayer.utils.MeasureHelper;
import java.io.File;

/* renamed from: com.shuyu.gsyvideoplayer.render.view.a */
/* loaded from: classes5.dex */
public interface AbstractC11718a {
    /* renamed from: a */
    Bitmap mo32909a();

    /* renamed from: a */
    void mo32908a(AbstractC11648e eVar, boolean z);

    /* renamed from: a */
    void mo32907a(File file, boolean z, AbstractC11649f fVar);

    /* renamed from: b */
    Bitmap mo32906b();

    /* renamed from: c */
    void mo32905c();

    /* renamed from: d */
    void mo32904d();

    /* renamed from: e */
    void mo32903e();

    AbstractC11721c getIGSYSurfaceListener();

    View getRenderView();

    int getSizeH();

    int getSizeW();

    void setGLEffectFilter(GSYVideoGLView.AbstractC11717a aVar);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(AbstractC11710a aVar);

    void setIGSYSurfaceListener(AbstractC11721c cVar);

    void setRenderMode(int i);

    void setRenderTransform(Matrix matrix);

    void setVideoParamsListener(MeasureHelper.MeasureFormVideoParamsListener measureFormVideoParamsListener);
}
