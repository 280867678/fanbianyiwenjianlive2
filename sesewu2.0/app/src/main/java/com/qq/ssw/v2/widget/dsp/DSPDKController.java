package com.qq.ssw.v2.widget.dsp;

import android.content.Context;
import android.util.AttributeSet;
import xyz.doikki.videoplayer.controller.BaseVideoController;

/* renamed from: com.qq.ssw.v2.widget.dsp.DSPDKController */
/* loaded from: classes.dex */
public class DSPDKController extends BaseVideoController {
    public DSPDKController(Context context) {
        super(context);
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public int getLayoutId() {
        return 0;
    }

    @Override // xyz.doikki.videoplayer.controller.BaseVideoController
    public boolean showNetWarning() {
        return false;
    }

    public DSPDKController(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DSPDKController(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
