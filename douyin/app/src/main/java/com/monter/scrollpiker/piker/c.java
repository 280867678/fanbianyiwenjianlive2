package com.monter.scrollpiker.piker;

import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: IViewProvider.java */
/* loaded from: classes2.dex */
public interface c<T> {
    @LayoutRes
    int a();

    void a(@NonNull View view, int i);

    void a(@NonNull View view, @Nullable T t);

    void a(@NonNull View view, boolean z);
}
