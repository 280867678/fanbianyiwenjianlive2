package com.google.android.material.internal;

import android.graphics.Typeface;
import com.google.android.material.resources.CancelableFontCallback$ApplyFont;

class CollapsingTextHelper$1 implements CancelableFontCallback$ApplyFont {
    final /* synthetic */ CollapsingTextHelper this$0;

    CollapsingTextHelper$1(CollapsingTextHelper collapsingTextHelper) {
        this.this$0 = collapsingTextHelper;
    }

    public void apply(Typeface typeface) {
        this.this$0.setCollapsedTypeface(typeface);
    }
}
