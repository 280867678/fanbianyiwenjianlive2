package com.github.anzewei.parallaxbacklayout.p176a;

import android.graphics.Canvas;
import android.view.View;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;

/* renamed from: com.github.anzewei.parallaxbacklayout.a.d */
/* loaded from: classes.dex */
public class SlideTransform implements ITransform {
    @Override // com.github.anzewei.parallaxbacklayout.p176a.ITransform
    /* renamed from: a */
    public void mo26516a(Canvas canvas, ParallaxBackLayout parallaxBackLayout, View view) {
        int edgeFlag = parallaxBackLayout.getEdgeFlag();
        int width = parallaxBackLayout.getWidth();
        int height = parallaxBackLayout.getHeight();
        int systemLeft = parallaxBackLayout.getSystemLeft();
        int systemTop = parallaxBackLayout.getSystemTop();
        if (edgeFlag == 1) {
            canvas.translate((view.getLeft() - view.getWidth()) - systemLeft, 0.0f);
        } else if (edgeFlag == 4) {
            canvas.translate(0.0f, (view.getTop() - view.getHeight()) + systemTop);
        } else if (edgeFlag == 2) {
            canvas.translate(view.getRight() - systemLeft, 0.0f);
            canvas.clipRect(systemLeft, 0, width, height);
        } else if (edgeFlag == 8) {
            canvas.translate(0.0f, view.getBottom() - systemTop);
            canvas.clipRect(0, systemTop, view.getRight(), height);
        }
    }
}
