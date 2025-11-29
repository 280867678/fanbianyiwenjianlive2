package com.scwang.smartrefresh.layout.b;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* compiled from: RefreshKernel.java */
/* loaded from: classes2.dex */
public interface i {
    ValueAnimator a(int i);

    @NonNull
    e a();

    i a(int i, boolean z);

    i a(@NonNull h hVar);

    i a(@NonNull h hVar, int i);

    i a(@NonNull h hVar, boolean z);

    i a(@NonNull RefreshState refreshState);

    i a(boolean z);

    i b();

    i b(int i);

    i b(@NonNull h hVar, boolean z);

    @NonNull
    j c();
}
