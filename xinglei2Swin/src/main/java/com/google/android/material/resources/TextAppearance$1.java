package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat.FontCallback;

class TextAppearance$1 extends FontCallback {
    final /* synthetic */ TextAppearance this$0;
    final /* synthetic */ TextAppearanceFontCallback val$callback;

    TextAppearance$1(TextAppearance textAppearance, TextAppearanceFontCallback textAppearanceFontCallback) {
        this.this$0 = textAppearance;
        this.val$callback = textAppearanceFontCallback;
    }

    public void onFontRetrieved(@NonNull Typeface typeface) {
        TextAppearance textAppearance = this.this$0;
        TextAppearance.access$002(textAppearance, Typeface.create(typeface, textAppearance.textStyle));
        TextAppearance.access$102(this.this$0, true);
        this.val$callback.onFontRetrieved(TextAppearance.access$000(this.this$0), false);
    }

    public void onFontRetrievalFailed(int i) {
        TextAppearance.access$102(this.this$0, true);
        this.val$callback.onFontRetrievalFailed(i);
    }
}
