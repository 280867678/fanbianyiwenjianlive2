package com.scwang.smartrefresh.layout.p317a;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: com.scwang.smartrefresh.layout.a.i */
/* loaded from: classes2.dex */
public interface RefreshKernel {
    /* renamed from: a */
    ValueAnimator mo5889a(int i);

    /* renamed from: a */
    RefreshKernel mo5888a(int i, boolean z);

    /* renamed from: a */
    RefreshKernel mo5887a(@NonNull RefreshInternal hVar);

    /* renamed from: a */
    RefreshKernel mo5886a(@NonNull RefreshInternal hVar, int i);

    /* renamed from: a */
    RefreshKernel mo5885a(@NonNull RefreshInternal hVar, boolean z);

    /* renamed from: a */
    RefreshKernel mo5884a(@NonNull RefreshState refreshState);

    /* renamed from: a */
    RefreshKernel mo5883a(boolean z);

    @NonNull
    /* renamed from: a */
    RefreshLayout mo5890a();

    @NonNull
    /* renamed from: b */
    RefreshContent mo5882b();

    /* renamed from: b */
    RefreshKernel mo5881b(int i);

    /* renamed from: b */
    RefreshKernel mo5880b(@NonNull RefreshInternal hVar, boolean z);

    /* renamed from: c */
    RefreshKernel mo5879c();
}
