package com.github.anzewei.parallaxbacklayout.p176a;

import android.graphics.Canvas;
import android.view.View;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;

/* renamed from: com.github.anzewei.parallaxbacklayout.a.c */
/* loaded from: classes.dex */
public class ParallaxTransform implements ITransform {
    @Override // com.github.anzewei.parallaxbacklayout.p176a.ITransform
    /* renamed from: a */
    public void mo26516a(Canvas canvas, ParallaxBackLayout parallaxBackLayout, View view) {
        int edgeFlag = parallaxBackLayout.getEdgeFlag();
        int width = parallaxBackLayout.getWidth();
        int height = parallaxBackLayout.getHeight();
        int systemLeft = parallaxBackLayout.getSystemLeft();
        int systemTop = parallaxBackLayout.getSystemTop();
        if (edgeFlag == 1) {
            int left = (view.getLeft() - width) / 2;
            canvas.translate(left, 0.0f);
            canvas.clipRect(0, 0, left + width, view.getBottom());
        } else if (edgeFlag == 4) {
            int top2 = (view.getTop() - view.getHeight()) / 2;
            canvas.translate(0.0f, top2);
            canvas.clipRect(0, 0, view.getRight(), view.getHeight() + top2 + systemTop);
        } else if (edgeFlag == 2) {
            int left2 = ((view.getLeft() + view.getWidth()) - systemLeft) / 2;
            canvas.translate(left2, 0.0f);
            canvas.clipRect(left2 + systemLeft, 0, width, view.getBottom());
        } else if (edgeFlag == 8) {
            int bottom = (view.getBottom() - systemTop) / 2;
            canvas.translate(0.0f, bottom);
            canvas.clipRect(0, bottom + systemTop, view.getRight(), height);
        }
    }
}
