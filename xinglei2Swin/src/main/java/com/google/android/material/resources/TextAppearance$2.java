package com.google.android.material.resources;

import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;

class TextAppearance$2 extends TextAppearanceFontCallback {
    final /* synthetic */ TextAppearance this$0;
    final /* synthetic */ TextAppearanceFontCallback val$callback;
    final /* synthetic */ TextPaint val$textPaint;

    TextAppearance$2(TextAppearance textAppearance, TextPaint textPaint, TextAppearanceFontCallback textAppearanceFontCallback) {
        this.this$0 = textAppearance;
        this.val$textPaint = textPaint;
        this.val$callback = textAppearanceFontCallback;
    }

    public void onFontRetrieved(@NonNull Typeface typeface, boolean z) {
        this.this$0.updateTextPaintMeasureState(this.val$textPaint, typeface);
        this.val$callback.onFontRetrieved(typeface, z);
    }

    public void onFontRetrievalFailed(int i) {
        this.val$callback.onFontRetrievalFailed(i);
    }
}
