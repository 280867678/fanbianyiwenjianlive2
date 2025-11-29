package tencent.p205fq;

import android.content.Context;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.RenderViewFactory;
import xyz.doikki.videoplayer.render.TextureRenderView;

/* renamed from: tencent.fq.c */
/* loaded from: classes.dex */
public class DSPDKRenderViewFactory extends RenderViewFactory {
    @Override // xyz.doikki.videoplayer.render.RenderViewFactory
    public IRenderView createRenderView(Context context) {
        return new DSPDKRenderView(new TextureRenderView(context));
    }
}
