package com.scwang.smart.refresh.layout.api;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.RefreshState;

/* loaded from: classes2.dex */
public interface RefreshKernel {
    /* renamed from: a */
    ValueAnimator mo8517a(int i);

    /* renamed from: a */
    RefreshKernel mo8518a();

    /* renamed from: a */
    RefreshKernel mo8516a(int i, boolean z);

    /* renamed from: a */
    RefreshKernel mo8515a(@NonNull RefreshComponent refreshComponent, int i);

    /* renamed from: a */
    RefreshKernel mo8514a(@NonNull RefreshComponent refreshComponent, boolean z);

    /* renamed from: a */
    RefreshKernel mo8513a(@NonNull RefreshState refreshState);

    @NonNull
    /* renamed from: b */
    RefreshLayout mo8512b();
}
