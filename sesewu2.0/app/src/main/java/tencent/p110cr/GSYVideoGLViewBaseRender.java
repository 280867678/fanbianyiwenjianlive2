package tencent.p110cr;

import android.view.Surface;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import tencent.p174er.GLSurfaceListener;
import tencent.p174er.IGSYSurfaceListener;

/* renamed from: tencent.cr.a */
/* loaded from: classes.dex */
public class GSYVideoGLViewBaseRender implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Surface f7046a;
    public final /* synthetic */ AbstractC1438b this$0;

    public GSYVideoGLViewBaseRender(AbstractC1438b bVar, Surface surface) {
        this.this$0 = bVar;
        this.f7046a = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        GLSurfaceListener aVar = this.this$0.f7048b;
        if (aVar != null) {
            Surface surface = this.f7046a;
            IGSYSurfaceListener cVar = ((GSYVideoGLView) aVar).f3393f;
            if (cVar != null) {
                cVar.onSurfaceAvailable(surface);
            }
        }
    }
}
