package p067e.p291s.p292a.p298i.p301d;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;
import p067e.p291s.p292a.p295f.GSYVideoShotListener;
import p067e.p291s.p292a.p295f.GSYVideoShotSaveListener;
import p067e.p291s.p292a.p298i.p300c.GSYVideoGLViewBaseRender;

/* renamed from: e.s.a.i.d.a */
/* loaded from: classes2.dex */
public interface IGSYRenderView {
    /* renamed from: a */
    Bitmap mo4587a();

    /* renamed from: a */
    void mo4586a(GSYVideoShotListener eVar, boolean z);

    /* renamed from: a */
    void mo4585a(File file, boolean z, GSYVideoShotSaveListener fVar);

    /* renamed from: b */
    void mo4584b();

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.AbstractC1838c cVar);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(GSYVideoGLViewBaseRender aVar);

    void setRenderMode(int i);
}
