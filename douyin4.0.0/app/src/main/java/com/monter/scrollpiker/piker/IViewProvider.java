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
    int mo12317a();

    /* renamed from: a */
    void mo12316a(@NonNull View view, int i);

    /* renamed from: a */
    void mo12315a(@NonNull View view, @Nullable T t);

    /* renamed from: a */
    void mo12314a(@NonNull View view, boolean z);
}
