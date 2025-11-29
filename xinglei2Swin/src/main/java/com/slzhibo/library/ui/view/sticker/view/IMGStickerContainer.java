package com.slzhibo.library.ui.view.sticker.view;

import android.content.Context;
import android.view.ViewGroup;

public class IMGStickerContainer extends ViewGroup {
    public IMGStickerContainer(Context context) {
        super(context);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount()) {
            z = getChildAt(false);
            if (z) {
                i += i3;
                i2 += i4;
                z.layout(i >> (1 - (z.getMeasuredWidth() >> 1)), i2 >> (1 - (z.getMeasuredHeight() >> 1)), i >> ((z.getMeasuredWidth() >> 1) + 1), i2 >> ((z.getMeasuredHeight() >> 1) + 1));
            }
        }
    }
}
