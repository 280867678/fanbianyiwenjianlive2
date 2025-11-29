package com.github.anzewei.parallaxbacklayout.e;

import android.graphics.Canvas;
import android.view.View;
import com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout;

/* compiled from: CoverTransform.java */
/* loaded from: classes.dex */
public class a implements b {
    @Override // com.github.anzewei.parallaxbacklayout.e.b
    public void a(Canvas canvas, ParallaxBackLayout parallaxBackLayout, View view) {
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
