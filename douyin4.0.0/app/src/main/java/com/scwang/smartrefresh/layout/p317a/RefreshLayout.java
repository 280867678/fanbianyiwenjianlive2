package com.scwang.smartrefresh.layout.p317a;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.scwang.smartrefresh.layout.p318b.OnRefreshLoadMoreListener;

/* renamed from: com.scwang.smartrefresh.layout.a.j */
/* loaded from: classes2.dex */
public interface RefreshLayout {
    /* renamed from: A */
    RefreshLayout mo5878A(boolean z);

    /* renamed from: B */
    RefreshLayout mo5877B(boolean z);

    /* renamed from: C */
    RefreshLayout mo5876C(boolean z);

    @Deprecated
    /* renamed from: D */
    RefreshLayout mo5875D(boolean z);

    /* renamed from: E */
    RefreshLayout mo5874E(boolean z);

    /* renamed from: F */
    RefreshLayout mo5873F(boolean z);

    /* renamed from: G */
    RefreshLayout mo5872G(boolean z);

    /* renamed from: H */
    RefreshLayout mo5871H(boolean z);

    /* renamed from: I */
    RefreshLayout mo5870I(boolean z);

    /* renamed from: J */
    RefreshLayout mo5869J(boolean z);

    /* renamed from: K */
    RefreshLayout mo5868K(boolean z);

    /* renamed from: L */
    RefreshLayout mo5867L(boolean z);

    /* renamed from: M */
    RefreshLayout mo5866M(boolean z);

    /* renamed from: N */
    RefreshLayout mo5865N(boolean z);

    /* renamed from: O */
    RefreshLayout mo5864O(boolean z);

    /* renamed from: a */
    boolean mo5863a(int i, int i2, float f, boolean z);

    /* renamed from: b */
    RefreshLayout mo5861b(int i, boolean z);

    /* renamed from: b */
    RefreshLayout mo5860b(int i, boolean z, boolean z2);

    /* renamed from: b */
    RefreshLayout mo5859b(@NonNull View view);

    /* renamed from: b */
    RefreshLayout mo5858b(@NonNull View view, int i, int i2);

    /* renamed from: b */
    RefreshLayout mo5857b(@NonNull Interpolator interpolator);

    /* renamed from: b */
    RefreshLayout mo5856b(@NonNull RefreshFooter fVar);

    /* renamed from: b */
    RefreshLayout mo5855b(@NonNull RefreshFooter fVar, int i, int i2);

    /* renamed from: b */
    RefreshLayout mo5854b(@NonNull RefreshHeader gVar);

    /* renamed from: b */
    RefreshLayout mo5853b(@NonNull RefreshHeader gVar, int i, int i2);

    /* renamed from: b */
    RefreshLayout mo5852b(ScrollBoundaryDecider kVar);

    /* renamed from: b */
    RefreshLayout mo5851b(AbstractC6691b bVar);

    /* renamed from: b */
    RefreshLayout mo5850b(OnMultiPurposeListener cVar);

    /* renamed from: b */
    RefreshLayout mo5849b(OnRefreshListener dVar);

    /* renamed from: b */
    RefreshLayout mo5848b(OnRefreshLoadMoreListener eVar);

    /* renamed from: b */
    boolean mo5862b(int i, int i2, float f, boolean z);

    /* renamed from: c */
    RefreshLayout mo5847c(@ColorRes int... iArr);

    /* renamed from: d */
    RefreshLayout mo5846d(@ColorInt int... iArr);

    @Deprecated
    /* renamed from: e */
    boolean mo5845e(int i);

    /* renamed from: f */
    RefreshLayout mo5844f();

    @Deprecated
    /* renamed from: f */
    boolean mo5843f(int i);

    /* renamed from: g */
    RefreshLayout mo5842g(int i);

    @NonNull
    ViewGroup getLayout();

    @Nullable
    RefreshFooter getRefreshFooter();

    @Nullable
    RefreshHeader getRefreshHeader();

    @NonNull
    RefreshState getState();

    /* renamed from: h */
    RefreshLayout mo5841h(int i);

    /* renamed from: i */
    RefreshLayout mo5840i(int i);

    /* renamed from: j */
    RefreshLayout mo5839j();

    /* renamed from: k */
    boolean mo5838k();

    /* renamed from: l */
    RefreshLayout mo5836l(@FloatRange(from = 0.0d, m43839to = 1.0d) float f);

    /* renamed from: l */
    boolean mo5837l();

    /* renamed from: m */
    RefreshLayout mo5834m(@FloatRange(from = 0.0d, m43839to = 1.0d) float f);

    /* renamed from: m */
    boolean mo5835m();

    /* renamed from: n */
    RefreshLayout mo5832n(@FloatRange(from = 1.0d, m43839to = 10.0d) float f);

    /* renamed from: n */
    RefreshLayout mo5831n(boolean z);

    /* renamed from: n */
    boolean mo5833n();

    /* renamed from: o */
    RefreshLayout mo5830o();

    /* renamed from: o */
    RefreshLayout mo5829o(@FloatRange(from = 1.0d, m43839to = 10.0d) float f);

    /* renamed from: p */
    RefreshLayout mo5828p();

    /* renamed from: p */
    RefreshLayout mo5827p(@FloatRange(from = 0.0d, m43839to = 1.0d) float f);

    /* renamed from: q */
    RefreshLayout mo5826q();

    /* renamed from: q */
    RefreshLayout mo5825q(float f);

    /* renamed from: q */
    RefreshLayout mo5824q(boolean z);

    /* renamed from: r */
    RefreshLayout mo5823r(float f);

    /* renamed from: s */
    RefreshLayout mo5822s(float f);

    /* renamed from: t */
    RefreshLayout mo5821t(float f);

    @Deprecated
    /* renamed from: w */
    RefreshLayout mo5820w(boolean z);

    /* renamed from: x */
    RefreshLayout mo5819x(boolean z);

    /* renamed from: y */
    RefreshLayout mo5818y(boolean z);

    /* renamed from: z */
    RefreshLayout mo5817z(boolean z);
}
