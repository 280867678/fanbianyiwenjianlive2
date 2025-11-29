package tencent.p142dr;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;
import tencent.p110cr.AbstractC1438b;
import tencent.p763xq.GSYVideoShotListener;
import tencent.p763xq.GSYVideoShotSaveListener;

/* renamed from: tencent.dr.a */
/* loaded from: classes.dex */
public interface IGSYRenderView {
    /* renamed from: a */
    Bitmap mo9026a();

    /* renamed from: b */
    void mo9025b(GSYVideoShotListener fVar, boolean z);

    /* renamed from: c */
    void mo9024c();

    /* renamed from: d */
    void mo9023d(File file, boolean z, GSYVideoShotSaveListener gVar);

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.AbstractC0564c cVar);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(AbstractC1438b bVar);

    void setRenderMode(int i);
}
