package com.hex.wanshiwu.v2.widget.dsp;

import android.content.Context;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.RenderViewFactory;
import xyz.doikki.videoplayer.render.TextureRenderView;

/* renamed from: com.hex.wanshiwu.v2.widget.dsp.DSPDKRenderViewFactory */
/* loaded from: classes2.dex */
public class DSPDKRenderViewFactory extends RenderViewFactory {
    public static DSPDKRenderViewFactory create() {
        return new DSPDKRenderViewFactory();
    }

    @Override // xyz.doikki.videoplayer.render.RenderViewFactory
    public IRenderView createRenderView(Context context) {
        return new DSPDKRenderView(new TextureRenderView(context));
    }
}
