package com.scwang.smartrefresh.layout.p288a;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: com.scwang.smartrefresh.layout.a.i */
/* loaded from: classes2.dex */
public interface RefreshKernel {
    /* renamed from: a */
    ValueAnimator mo5968a(int i);

    /* renamed from: a */
    RefreshKernel mo5967a(int i, boolean z);

    /* renamed from: a */
    RefreshKernel mo5966a(@NonNull RefreshInternal hVar);

    /* renamed from: a */
    RefreshKernel mo5965a(@NonNull RefreshInternal hVar, int i);

    /* renamed from: a */
    RefreshKernel mo5964a(@NonNull RefreshInternal hVar, boolean z);

    /* renamed from: a */
    RefreshKernel mo5963a(@NonNull RefreshState refreshState);

    /* renamed from: a */
    RefreshKernel mo5962a(boolean z);

    @NonNull
    /* renamed from: a */
    RefreshLayout mo5969a();

    @NonNull
    /* renamed from: b */
    RefreshContent mo5961b();

    /* renamed from: b */
    RefreshKernel mo5960b(int i);

    /* renamed from: b */
    RefreshKernel mo5959b(@NonNull RefreshInternal hVar, boolean z);

    /* renamed from: c */
    RefreshKernel mo5958c();
}
