package com.slzhibo.library.p095ui.view.widget.bgabanner.transformer;

import android.support.p002v4.view.ViewCompat;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.RotatePageTransformer */
public class RotatePageTransformer extends BGAPageTransformer {
    private float mMaxRotation = 15.0f;

    @Override // com.slzhibo.library.p095ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleInvisiblePage(View view, float f) {
        ViewCompat.setPivotX(view, ((float) view.getMeasuredWidth()) * 0.5f);
        ViewCompat.setPivotY(view, (float) view.getMeasuredHeight());
        ViewCompat.setRotation(view, 0.0f);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleLeftPage(View view, float f) {
        float f2 = this.mMaxRotation * f;
        ViewCompat.setPivotX(view, ((float) view.getMeasuredWidth()) * 0.5f);
        ViewCompat.setPivotY(view, (float) view.getMeasuredHeight());
        ViewCompat.setRotation(view, f2);
    }

    @Override // com.slzhibo.library.p095ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleRightPage(View view, float f) {
        handleLeftPage(view, f);
    }
}
