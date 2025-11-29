package com.niming.baseadapter;

import android.view.View;

/* renamed from: com.niming.baseadapter.j */
/* loaded from: classes2.dex */
public interface IMulItemViewType<T> {
    View getItemView(int i);

    int getItemViewType(int i, T t);

    int getViewTypeCount();
}
