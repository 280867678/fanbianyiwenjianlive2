package com.stx.xhb.androidx.holder;

import android.view.View;

/* loaded from: classes6.dex */
public interface ViewHolder<T> {
    int getLayoutId();

    void onBind(View view, T t, int i);
}
