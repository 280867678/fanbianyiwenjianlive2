package com.niming.baseadapter;

import android.view.View;

/* compiled from: IMulItemViewType.java */
/* loaded from: classes2.dex */
public interface j<T> {
    View getItemView(int i);

    int getItemViewType(int i, T t);

    int getViewTypeCount();
}
