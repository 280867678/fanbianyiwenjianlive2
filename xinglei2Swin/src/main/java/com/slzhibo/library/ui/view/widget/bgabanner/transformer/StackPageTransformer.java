package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.view.View;
import androidx.core.view.ViewCompat;

public class StackPageTransformer extends BGAPageTransformer {
    public void handleInvisiblePage(View view, float f) {
    }

    public void handleLeftPage(View view, float f) {
    }

    public void handleRightPage(View view, float f) {
        ViewCompat.setTranslationX(view, ((float) (-view.getWidth())) * f);
    }
}
