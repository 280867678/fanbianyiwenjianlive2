package com.monter.scrollpiker.piker;

import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.monter.scrollpiker.piker.c */
/* loaded from: classes2.dex */
public interface IViewProvider<T> {
    @LayoutRes
    /* renamed from: a */
    int mo9903a();

    /* renamed from: a */
    void mo9902a(@NonNull View view, int i);

    /* renamed from: a */
    void mo9901a(@NonNull View view, @Nullable T t);

    /* renamed from: a */
    void mo9900a(@NonNull View view, boolean z);
}
