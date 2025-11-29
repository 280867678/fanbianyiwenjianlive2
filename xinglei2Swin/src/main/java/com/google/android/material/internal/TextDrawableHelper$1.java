package com.google.android.material.internal;

import android.graphics.Typeface;
import androidx.annotation.NonNull;
import com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate;
import com.google.android.material.resources.TextAppearanceFontCallback;

class TextDrawableHelper$1 extends TextAppearanceFontCallback {
    final /* synthetic */ TextDrawableHelper this$0;

    TextDrawableHelper$1(TextDrawableHelper textDrawableHelper) {
        this.this$0 = textDrawableHelper;
    }

    public void onFontRetrieved(@NonNull Typeface typeface, boolean z) {
        if (!z) {
            TextDrawableHelper.access$002(this.this$0, true);
            TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.access$100(this.this$0).get();
            if (textDrawableDelegate != null) {
                textDrawableDelegate.onTextSizeChange();
            }
        }
    }

    public void onFontRetrievalFailed(int i) {
        TextDrawableHelper.access$002(this.this$0, true);
        TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.access$100(this.this$0).get();
        if (textDrawableDelegate != null) {
            textDrawableDelegate.onTextSizeChange();
        }
    }
}
