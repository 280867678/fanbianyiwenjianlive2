package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.view.View;

/* loaded from: classes3.dex */
public interface Transition<R> {

    /* loaded from: classes3.dex */
    public interface ViewAdapter {
        @AbstractC0209ag
        Drawable getCurrentDrawable();

        View getView();

        void setDrawable(Drawable drawable);
    }

    boolean transition(R r, ViewAdapter viewAdapter);
}
