package com.slzhibo.library.p095ui.view.widget.bgabanner.transformer;

import android.support.p002v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.CubePageTransformer */
public class CubePageTransformer extends BGAPageTransformer {
    private float mMaxRotation = 90.0f;

    @Override // com.slzhibo.library.p095ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleInvisiblePage(View view, float f) {
        ViewCompat.setPivotX(view, (float) view.getMeasuredWidth());
        ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
        ViewCompat.setRotationY(view, 0.0f);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleLeftPage(View view, float f) {
        ViewCompat.setPivotX(view, (float) view.getMeasuredWidth());
        ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
        ViewCompat.setRotationY(view, this.mMaxRotation * f);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleRightPage(View view, float f) {
        ViewCompat.setPivotX(view, 0.0f);
        ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
        ViewCompat.setRotationY(view, this.mMaxRotation * f);
    }
}
