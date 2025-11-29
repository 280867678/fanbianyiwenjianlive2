package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface Transition<R> {

    /* loaded from: classes.dex */
    public interface ViewAdapter {
        @Nullable
        /* renamed from: d */
        Drawable mo32121d();

        /* renamed from: d */
        void mo32120d(Drawable drawable);

        View getView();
    }

    /* renamed from: a */
    boolean mo32117a(R r, ViewAdapter viewAdapter);
}
