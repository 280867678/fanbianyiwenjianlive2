package com.github.anzewei.parallaxbacklayout.p176a;

import android.graphics.Canvas;
import android.view.View;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;

/* renamed from: com.github.anzewei.parallaxbacklayout.a.a */
/* loaded from: classes.dex */
public class CoverTransform implements ITransform {
    @Override // com.github.anzewei.parallaxbacklayout.p176a.ITransform
    /* renamed from: a */
    public void mo26516a(Canvas canvas, ParallaxBackLayout parallaxBackLayout, View view) {
        int edgeFlag = parallaxBackLayout.getEdgeFlag();
        if (edgeFlag == 1) {
            canvas.clipRect(0, 0, view.getLeft(), view.getBottom());
        } else if (edgeFlag == 4) {
            canvas.clipRect(0, 0, view.getRight(), view.getTop() + parallaxBackLayout.getSystemTop());
        } else if (edgeFlag == 2) {
            canvas.clipRect(view.getRight(), 0, parallaxBackLayout.getWidth(), view.getBottom());
        } else if (edgeFlag == 8) {
            canvas.clipRect(0, view.getBottom(), view.getRight(), parallaxBackLayout.getHeight());
        }
    }
}
