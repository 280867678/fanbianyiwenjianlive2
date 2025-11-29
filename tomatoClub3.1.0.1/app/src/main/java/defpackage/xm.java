package defpackage;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* compiled from: RefreshKernel.java */
/* renamed from: xm  reason: default package */
/* loaded from: classes2.dex */
public interface xm {
    ValueAnimator a(int i);

    xm a();

    xm a(int i, boolean z);

    xm a(@NonNull RefreshState refreshState);

    xm a(@NonNull wm wmVar, int i);

    xm a(@NonNull wm wmVar, boolean z);

    xm a(boolean z);

    xm b(int i);

    @NonNull
    ym b();
}
