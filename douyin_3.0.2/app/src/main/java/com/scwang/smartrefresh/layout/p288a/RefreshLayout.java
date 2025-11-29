package com.scwang.smartrefresh.layout.p288a;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnMultiPurposeListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshLoadMoreListener;

/* renamed from: com.scwang.smartrefresh.layout.a.j */
/* loaded from: classes2.dex */
public interface RefreshLayout {
    /* renamed from: A */
    RefreshLayout mo5957A(boolean z);

    /* renamed from: B */
    RefreshLayout mo5956B(boolean z);

    /* renamed from: C */
    RefreshLayout mo5955C(boolean z);

    @Deprecated
    /* renamed from: D */
    RefreshLayout mo5954D(boolean z);

    /* renamed from: E */
    RefreshLayout mo5953E(boolean z);

    /* renamed from: F */
    RefreshLayout mo5952F(boolean z);

    /* renamed from: G */
    RefreshLayout mo5951G(boolean z);

    /* renamed from: H */
    RefreshLayout mo5950H(boolean z);

    /* renamed from: I */
    RefreshLayout mo5949I(boolean z);

    /* renamed from: J */
    RefreshLayout mo5948J(boolean z);

    /* renamed from: K */
    RefreshLayout mo5947K(boolean z);

    /* renamed from: L */
    RefreshLayout mo5946L(boolean z);

    /* renamed from: M */
    RefreshLayout mo5945M(boolean z);

    /* renamed from: N */
    RefreshLayout mo5944N(boolean z);

    /* renamed from: O */
    RefreshLayout mo5943O(boolean z);

    /* renamed from: a */
    boolean mo5942a(int i, int i2, float f, boolean z);

    /* renamed from: b */
    RefreshLayout mo5940b(int i, boolean z);

    /* renamed from: b */
    RefreshLayout mo5939b(int i, boolean z, boolean z2);

    /* renamed from: b */
    RefreshLayout mo5938b(@NonNull View view);

    /* renamed from: b */
    RefreshLayout mo5937b(@NonNull View view, int i, int i2);

    /* renamed from: b */
    RefreshLayout mo5936b(@NonNull Interpolator interpolator);

    /* renamed from: b */
    RefreshLayout mo5935b(@NonNull RefreshFooter fVar);

    /* renamed from: b */
    RefreshLayout mo5934b(@NonNull RefreshFooter fVar, int i, int i2);

    /* renamed from: b */
    RefreshLayout mo5933b(@NonNull RefreshHeader gVar);

    /* renamed from: b */
    RefreshLayout mo5932b(@NonNull RefreshHeader gVar, int i, int i2);

    /* renamed from: b */
    RefreshLayout mo5931b(ScrollBoundaryDecider kVar);

    /* renamed from: b */
    RefreshLayout mo5930b(OnLoadMoreListener bVar);

    /* renamed from: b */
    RefreshLayout mo5929b(OnMultiPurposeListener cVar);

    /* renamed from: b */
    RefreshLayout mo5928b(OnRefreshListener dVar);

    /* renamed from: b */
    RefreshLayout mo5927b(OnRefreshLoadMoreListener eVar);

    /* renamed from: b */
    boolean mo5941b(int i, int i2, float f, boolean z);

    /* renamed from: c */
    RefreshLayout mo5926c(@ColorRes int... iArr);

    /* renamed from: d */
    RefreshLayout mo5925d(@ColorInt int... iArr);

    @Deprecated
    /* renamed from: e */
    boolean mo5924e(int i);

    /* renamed from: f */
    RefreshLayout mo5923f();

    @Deprecated
    /* renamed from: f */
    boolean mo5922f(int i);

    /* renamed from: g */
    RefreshLayout mo5921g(int i);

    @NonNull
    ViewGroup getLayout();

    @Nullable
    RefreshFooter getRefreshFooter();

    @Nullable
    RefreshHeader getRefreshHeader();

    @NonNull
    RefreshState getState();

    /* renamed from: h */
    RefreshLayout mo5920h(int i);

    /* renamed from: i */
    RefreshLayout mo5919i(int i);

    /* renamed from: j */
    RefreshLayout mo5918j();

    /* renamed from: k */
    boolean mo5917k();

    /* renamed from: l */
    RefreshLayout mo5915l(@FloatRange(from = 0.0d, m38906to = 1.0d) float f);

    /* renamed from: l */
    boolean mo5916l();

    /* renamed from: m */
    RefreshLayout mo5913m(@FloatRange(from = 0.0d, m38906to = 1.0d) float f);

    /* renamed from: m */
    boolean mo5914m();

    /* renamed from: n */
    RefreshLayout mo5911n(@FloatRange(from = 1.0d, m38906to = 10.0d) float f);

    /* renamed from: n */
    RefreshLayout mo5910n(boolean z);

    /* renamed from: n */
    boolean mo5912n();

    /* renamed from: o */
    RefreshLayout mo5909o();

    /* renamed from: o */
    RefreshLayout mo5908o(@FloatRange(from = 1.0d, m38906to = 10.0d) float f);

    /* renamed from: p */
    RefreshLayout mo5907p();

    /* renamed from: p */
    RefreshLayout mo5906p(@FloatRange(from = 0.0d, m38906to = 1.0d) float f);

    /* renamed from: q */
    RefreshLayout mo5905q();

    /* renamed from: q */
    RefreshLayout mo5904q(float f);

    /* renamed from: q */
    RefreshLayout mo5903q(boolean z);

    /* renamed from: r */
    RefreshLayout mo5902r(float f);

    /* renamed from: s */
    RefreshLayout mo5901s(float f);

    /* renamed from: t */
    RefreshLayout mo5900t(float f);

    @Deprecated
    /* renamed from: w */
    RefreshLayout mo5899w(boolean z);

    /* renamed from: x */
    RefreshLayout mo5898x(boolean z);

    /* renamed from: y */
    RefreshLayout mo5897y(boolean z);

    /* renamed from: z */
    RefreshLayout mo5896z(boolean z);
}
