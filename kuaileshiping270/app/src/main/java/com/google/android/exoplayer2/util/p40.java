package com.google.android.exoplayer2.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public abstract class p40 extends FrameLayout {
    public p40(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    public void OooO00o() {
    }

    public abstract String getTitle();

    public abstract void setChecked(boolean z);

    public abstract void setDefaultDrawable(Drawable drawable);

    public abstract void setHasMessage(boolean z);

    public abstract void setMessageNumber(int i);

    public abstract void setSelectedDrawable(Drawable drawable);

    public abstract void setTitle(String str);
}
