package com.scwang.smartrefresh.layout.b;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.c.b;
import com.scwang.smartrefresh.layout.c.c;
import com.scwang.smartrefresh.layout.c.d;
import com.scwang.smartrefresh.layout.c.e;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* compiled from: RefreshLayout.java */
/* loaded from: classes2.dex */
public interface j {
    j a(@FloatRange(from = 1.0d, to = 10.0d) float f);

    j a(int i, boolean z);

    j a(int i, boolean z, boolean z2);

    j a(@NonNull View view);

    j a(@NonNull View view, int i, int i2);

    j a(@NonNull Interpolator interpolator);

    j a(@NonNull f fVar);

    j a(@NonNull f fVar, int i, int i2);

    j a(@NonNull g gVar);

    j a(@NonNull g gVar, int i, int i2);

    j a(k kVar);

    j a(b bVar);

    j a(c cVar);

    j a(d dVar);

    j a(e eVar);

    @Deprecated
    j a(boolean z);

    j a(@ColorRes int... iArr);

    boolean a();

    @Deprecated
    boolean a(int i);

    boolean a(int i, int i2, float f, boolean z);

    j b();

    j b(@FloatRange(from = 0.0d, to = 1.0d) float f);

    j b(int i);

    j b(boolean z);

    boolean b(int i, int i2, float f, boolean z);

    j c();

    j c(float f);

    j c(boolean z);

    @Deprecated
    boolean c(int i);

    j d();

    j d(@FloatRange(from = 1.0d, to = 10.0d) float f);

    j d(int i);

    j d(boolean z);

    j e(float f);

    j e(int i);

    j e(boolean z);

    boolean e();

    j f();

    j f(float f);

    j f(boolean z);

    j g();

    j g(@FloatRange(from = 0.0d, to = 1.0d) float f);

    j g(boolean z);

    @NonNull
    ViewGroup getLayout();

    @Nullable
    f getRefreshFooter();

    @Nullable
    g getRefreshHeader();

    @NonNull
    RefreshState getState();

    j h(@FloatRange(from = 0.0d, to = 1.0d) float f);

    j h(boolean z);

    boolean h();

    j i(float f);

    j i(boolean z);

    boolean i();

    j j(boolean z);

    j k(boolean z);

    j l(boolean z);

    j m(boolean z);

    j n(boolean z);

    j o(boolean z);

    j p(boolean z);

    j q(boolean z);

    j r(boolean z);

    j s(boolean z);

    j setPrimaryColors(@ColorInt int... iArr);

    @Deprecated
    j t(boolean z);

    j u(boolean z);
}
