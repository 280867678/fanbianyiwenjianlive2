package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.widget.C0501c;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p038l.C1143h;

/* renamed from: com.google.android.flexbox.d */
/* loaded from: classes.dex */
public class C4723d {

    /* renamed from: a */
    private final AbstractC4720a f18103a;

    /* renamed from: b */
    private boolean[] f18104b;

    /* renamed from: c */
    int[] f18105c;

    /* renamed from: d */
    long[] f18106d;

    /* renamed from: e */
    private long[] f18107e;

    /* renamed from: com.google.android.flexbox.d$b */
    /* loaded from: classes.dex */
    public static class C4725b {

        /* renamed from: a */
        List<C4722c> f18108a;

        /* renamed from: b */
        int f18109b;

        /* renamed from: a */
        public void m11440a() {
            this.f18108a = null;
            this.f18109b = 0;
        }
    }

    /* renamed from: com.google.android.flexbox.d$c */
    /* loaded from: classes.dex */
    public static class C4726c implements Comparable<C4726c> {

        /* renamed from: a */
        int f18110a;

        /* renamed from: b */
        int f18111b;

        private C4726c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C4726c c4726c) {
            int i = this.f18111b;
            int i2 = c4726c.f18111b;
            return i != i2 ? i - i2 : this.f18110a - c4726c.f18110a;
        }

        public String toString() {
            return "Order{order=" + this.f18111b + ", index=" + this.f18110a + '}';
        }
    }

    public C4723d(AbstractC4720a abstractC4720a) {
        this.f18103a = abstractC4720a;
    }

    /* renamed from: A */
    private int m11492A(int i, AbstractC4721b abstractC4721b, int i2) {
        int mo11508g;
        AbstractC4720a abstractC4720a = this.f18103a;
        int mo11519e = abstractC4720a.mo11519e(i, abstractC4720a.getPaddingLeft() + this.f18103a.getPaddingRight() + abstractC4721b.mo11505j() + abstractC4721b.mo11500u() + i2, abstractC4721b.mo11511a());
        int size = View.MeasureSpec.getSize(mo11519e);
        if (size > abstractC4721b.mo11512B()) {
            mo11508g = abstractC4721b.mo11512B();
        } else if (size >= abstractC4721b.mo11508g()) {
            return mo11519e;
        } else {
            mo11508g = abstractC4721b.mo11508g();
        }
        return View.MeasureSpec.makeMeasureSpec(mo11508g, View.MeasureSpec.getMode(mo11519e));
    }

    /* renamed from: B */
    private int m11491B(AbstractC4721b abstractC4721b, boolean z) {
        return z ? abstractC4721b.mo11506i() : abstractC4721b.mo11500u();
    }

    /* renamed from: C */
    private int m11490C(AbstractC4721b abstractC4721b, boolean z) {
        return z ? abstractC4721b.mo11500u() : abstractC4721b.mo11506i();
    }

    /* renamed from: D */
    private int m11489D(AbstractC4721b abstractC4721b, boolean z) {
        return z ? abstractC4721b.mo11504l() : abstractC4721b.mo11505j();
    }

    /* renamed from: E */
    private int m11488E(AbstractC4721b abstractC4721b, boolean z) {
        return z ? abstractC4721b.mo11505j() : abstractC4721b.mo11504l();
    }

    /* renamed from: F */
    private int m11487F(AbstractC4721b abstractC4721b, boolean z) {
        return z ? abstractC4721b.getHeight() : abstractC4721b.mo11511a();
    }

    /* renamed from: G */
    private int m11486G(AbstractC4721b abstractC4721b, boolean z) {
        return z ? abstractC4721b.mo11511a() : abstractC4721b.getHeight();
    }

    /* renamed from: H */
    private int m11485H(boolean z) {
        return z ? this.f18103a.getPaddingBottom() : this.f18103a.getPaddingEnd();
    }

    /* renamed from: I */
    private int m11484I(boolean z) {
        return z ? this.f18103a.getPaddingEnd() : this.f18103a.getPaddingBottom();
    }

    /* renamed from: J */
    private int m11483J(boolean z) {
        return z ? this.f18103a.getPaddingTop() : this.f18103a.getPaddingStart();
    }

    /* renamed from: K */
    private int m11482K(boolean z) {
        return z ? this.f18103a.getPaddingStart() : this.f18103a.getPaddingTop();
    }

    /* renamed from: L */
    private int m11481L(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: M */
    private int m11480M(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: N */
    private boolean m11479N(int i, int i2, C4722c c4722c) {
        return i == i2 - 1 && c4722c.m11494c() != 0;
    }

    /* renamed from: P */
    private boolean m11477P(View view, int i, int i2, int i3, int i4, AbstractC4721b abstractC4721b, int i5, int i6, int i7) {
        if (this.f18103a.getFlexWrap() == 0) {
            return false;
        }
        if (abstractC4721b.mo11498x()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f18103a.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int mo11516i = this.f18103a.mo11516i(view, i5, i6);
        if (mo11516i > 0) {
            i4 += mo11516i;
        }
        return i2 < i3 + i4;
    }

    /* renamed from: T */
    private void m11473T(int i, int i2, C4722c c4722c, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = c4722c.f18089e;
        float f = c4722c.f18095k;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i8) {
            return;
        }
        float f3 = (i8 - i3) / f;
        c4722c.f18089e = i4 + c4722c.f18090f;
        if (!z) {
            c4722c.f18091g = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < c4722c.f18092h) {
            int i11 = c4722c.f18099o + i9;
            View mo11520d = this.f18103a.mo11520d(i11);
            if (mo11520d == null || mo11520d.getVisibility() == 8) {
                i5 = i8;
                i6 = i9;
            } else {
                AbstractC4721b abstractC4721b = (AbstractC4721b) mo11520d.getLayoutParams();
                int flexDirection = this.f18103a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i5 = i8;
                    int i12 = i9;
                    int measuredWidth = mo11520d.getMeasuredWidth();
                    long[] jArr = this.f18107e;
                    if (jArr != null) {
                        measuredWidth = m11442y(jArr[i11]);
                    }
                    int measuredHeight = mo11520d.getMeasuredHeight();
                    long[] jArr2 = this.f18107e;
                    if (jArr2 != null) {
                        measuredHeight = m11443x(jArr2[i11]);
                    }
                    if (this.f18104b[i11] || abstractC4721b.mo11509e() <= 0.0f) {
                        i6 = i12;
                    } else {
                        float mo11509e = measuredWidth - (abstractC4721b.mo11509e() * f3);
                        i6 = i12;
                        if (i6 == c4722c.f18092h - 1) {
                            mo11509e += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(mo11509e);
                        if (round < abstractC4721b.mo11508g()) {
                            round = abstractC4721b.mo11508g();
                            this.f18104b[i11] = true;
                            c4722c.f18095k -= abstractC4721b.mo11509e();
                            z2 = true;
                        } else {
                            f4 += mo11509e - round;
                            double d = f4;
                            if (d > 1.0d) {
                                round++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f4 += 1.0f;
                            }
                        }
                        int m11441z = m11441z(i2, abstractC4721b, c4722c.f18097m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        mo11520d.measure(makeMeasureSpec, m11441z);
                        int measuredWidth2 = mo11520d.getMeasuredWidth();
                        int measuredHeight2 = mo11520d.getMeasuredHeight();
                        m11467Z(i11, makeMeasureSpec, m11441z, mo11520d);
                        this.f18103a.mo11518f(i11, mo11520d);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i10, measuredHeight + abstractC4721b.mo11504l() + abstractC4721b.mo11506i() + this.f18103a.mo11513l(mo11520d));
                    c4722c.f18089e += measuredWidth + abstractC4721b.mo11505j() + abstractC4721b.mo11500u();
                    i7 = max;
                } else {
                    int measuredHeight3 = mo11520d.getMeasuredHeight();
                    long[] jArr3 = this.f18107e;
                    if (jArr3 != null) {
                        measuredHeight3 = m11443x(jArr3[i11]);
                    }
                    int measuredWidth3 = mo11520d.getMeasuredWidth();
                    long[] jArr4 = this.f18107e;
                    if (jArr4 != null) {
                        measuredWidth3 = m11442y(jArr4[i11]);
                    }
                    if (this.f18104b[i11] || abstractC4721b.mo11509e() <= f2) {
                        i5 = i8;
                        i6 = i9;
                    } else {
                        float mo11509e2 = measuredHeight3 - (abstractC4721b.mo11509e() * f3);
                        if (i9 == c4722c.f18092h - 1) {
                            mo11509e2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(mo11509e2);
                        if (round2 < abstractC4721b.mo11499w()) {
                            round2 = abstractC4721b.mo11499w();
                            this.f18104b[i11] = true;
                            c4722c.f18095k -= abstractC4721b.mo11509e();
                            i5 = i8;
                            i6 = i9;
                            z2 = true;
                        } else {
                            f4 += mo11509e2 - round2;
                            i5 = i8;
                            i6 = i9;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                round2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                round2--;
                                f4 += 1.0f;
                            }
                        }
                        int m11492A = m11492A(i, abstractC4721b, c4722c.f18097m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        mo11520d.measure(m11492A, makeMeasureSpec2);
                        measuredWidth3 = mo11520d.getMeasuredWidth();
                        int measuredHeight4 = mo11520d.getMeasuredHeight();
                        m11467Z(i11, m11492A, makeMeasureSpec2, mo11520d);
                        this.f18103a.mo11518f(i11, mo11520d);
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i10, measuredWidth3 + abstractC4721b.mo11505j() + abstractC4721b.mo11500u() + this.f18103a.mo11513l(mo11520d));
                    c4722c.f18089e += measuredHeight3 + abstractC4721b.mo11504l() + abstractC4721b.mo11506i();
                }
                c4722c.f18091g = Math.max(c4722c.f18091g, i7);
                i10 = i7;
            }
            i9 = i6 + 1;
            i8 = i5;
            f2 = 0.0f;
        }
        int i13 = i8;
        if (!z2 || i13 == c4722c.f18089e) {
            return;
        }
        m11473T(i, i2, c4722c, i3, i4, true);
    }

    /* renamed from: U */
    private int[] m11472U(int i, List<C4726c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (C4726c c4726c : list) {
            int i3 = c4726c.f18110a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c4726c.f18111b);
            i2++;
        }
        return iArr;
    }

    /* renamed from: V */
    private void m11471V(View view, int i, int i2) {
        AbstractC4721b abstractC4721b = (AbstractC4721b) view.getLayoutParams();
        int min = Math.min(Math.max(((i - abstractC4721b.mo11505j()) - abstractC4721b.mo11500u()) - this.f18103a.mo11513l(view), abstractC4721b.mo11508g()), abstractC4721b.mo11512B());
        long[] jArr = this.f18107e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m11443x(jArr[i2]) : view.getMeasuredHeight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        m11467Z(i2, makeMeasureSpec2, makeMeasureSpec, view);
        this.f18103a.mo11518f(i2, view);
    }

    /* renamed from: W */
    private void m11470W(View view, int i, int i2) {
        AbstractC4721b abstractC4721b = (AbstractC4721b) view.getLayoutParams();
        int min = Math.min(Math.max(((i - abstractC4721b.mo11504l()) - abstractC4721b.mo11506i()) - this.f18103a.mo11513l(view), abstractC4721b.mo11499w()), abstractC4721b.mo11497y());
        long[] jArr = this.f18107e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m11442y(jArr[i2]) : view.getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        m11467Z(i2, makeMeasureSpec, makeMeasureSpec2, view);
        this.f18103a.mo11518f(i2, view);
    }

    /* renamed from: Z */
    private void m11467Z(int i, int i2, int i3, View view) {
        long[] jArr = this.f18106d;
        if (jArr != null) {
            jArr[i] = m11474S(i2, i3);
        }
        long[] jArr2 = this.f18107e;
        if (jArr2 != null) {
            jArr2[i] = m11474S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    private void m11466a(List<C4722c> list, C4722c c4722c, int i, int i2) {
        c4722c.f18097m = i2;
        this.f18103a.mo11521c(c4722c);
        c4722c.f18100p = i;
        list.add(c4722c);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11458i(View view, int i) {
        boolean z;
        AbstractC4721b abstractC4721b = (AbstractC4721b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < abstractC4721b.mo11508g()) {
            measuredWidth = abstractC4721b.mo11508g();
        } else if (measuredWidth <= abstractC4721b.mo11512B()) {
            z = false;
            if (measuredHeight >= abstractC4721b.mo11499w()) {
                measuredHeight = abstractC4721b.mo11499w();
            } else if (measuredHeight > abstractC4721b.mo11497y()) {
                measuredHeight = abstractC4721b.mo11497y();
            } else {
                z2 = z;
            }
            if (z2) {
                return;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            m11467Z(i, makeMeasureSpec, makeMeasureSpec2, view);
            this.f18103a.mo11518f(i, view);
            return;
        } else {
            measuredWidth = abstractC4721b.mo11512B();
        }
        z = true;
        if (measuredHeight >= abstractC4721b.mo11499w()) {
        }
        if (z2) {
        }
    }

    /* renamed from: k */
    private List<C4722c> m11456k(List<C4722c> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        C4722c c4722c = new C4722c();
        c4722c.f18091g = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(c4722c);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(c4722c);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    private List<C4726c> m11455l(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            C4726c c4726c = new C4726c();
            c4726c.f18111b = ((AbstractC4721b) this.f18103a.mo11517h(i2).getLayoutParams()).getOrder();
            c4726c.f18110a = i2;
            arrayList.add(c4726c);
        }
        return arrayList;
    }

    /* renamed from: r */
    private void m11449r(int i) {
        boolean[] zArr = this.f18104b;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f18104b = new boolean[i];
        } else if (zArr.length >= i) {
            Arrays.fill(zArr, false);
        } else {
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f18104b = new boolean[i];
        }
    }

    /* renamed from: v */
    private void m11445v(CompoundButton compoundButton) {
        AbstractC4721b abstractC4721b = (AbstractC4721b) compoundButton.getLayoutParams();
        int mo11508g = abstractC4721b.mo11508g();
        int mo11499w = abstractC4721b.mo11499w();
        Drawable m25490a = C0501c.m25490a(compoundButton);
        int i = 0;
        int minimumWidth = m25490a == null ? 0 : m25490a.getMinimumWidth();
        if (m25490a != null) {
            i = m25490a.getMinimumHeight();
        }
        if (mo11508g == -1) {
            mo11508g = minimumWidth;
        }
        abstractC4721b.mo11507h(mo11508g);
        if (mo11499w == -1) {
            mo11499w = i;
        }
        abstractC4721b.mo11503m(mo11499w);
    }

    /* renamed from: w */
    private void m11444w(int i, int i2, C4722c c4722c, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        double d2;
        float f = c4722c.f18094j;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = c4722c.f18089e)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        c4722c.f18089e = i4 + c4722c.f18090f;
        if (!z) {
            c4722c.f18091g = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < c4722c.f18092h) {
            int i11 = c4722c.f18099o + i9;
            View mo11520d = this.f18103a.mo11520d(i11);
            if (mo11520d == null || mo11520d.getVisibility() == 8) {
                i6 = i5;
            } else {
                AbstractC4721b abstractC4721b = (AbstractC4721b) mo11520d.getLayoutParams();
                int flexDirection = this.f18103a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i12 = i5;
                    int measuredWidth = mo11520d.getMeasuredWidth();
                    long[] jArr = this.f18107e;
                    if (jArr != null) {
                        measuredWidth = m11442y(jArr[i11]);
                    }
                    int measuredHeight = mo11520d.getMeasuredHeight();
                    long[] jArr2 = this.f18107e;
                    i6 = i12;
                    if (jArr2 != null) {
                        measuredHeight = m11443x(jArr2[i11]);
                    }
                    if (!this.f18104b[i11] && abstractC4721b.mo11502o() > 0.0f) {
                        float mo11502o = measuredWidth + (abstractC4721b.mo11502o() * f3);
                        if (i9 == c4722c.f18092h - 1) {
                            mo11502o += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(mo11502o);
                        if (round > abstractC4721b.mo11512B()) {
                            round = abstractC4721b.mo11512B();
                            this.f18104b[i11] = true;
                            c4722c.f18094j -= abstractC4721b.mo11502o();
                            z2 = true;
                        } else {
                            f4 += mo11502o - round;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                round++;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                round--;
                                d = d3 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int m11441z = m11441z(i2, abstractC4721b, c4722c.f18097m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        mo11520d.measure(makeMeasureSpec, m11441z);
                        int measuredWidth2 = mo11520d.getMeasuredWidth();
                        int measuredHeight2 = mo11520d.getMeasuredHeight();
                        m11467Z(i11, makeMeasureSpec, m11441z, mo11520d);
                        this.f18103a.mo11518f(i11, mo11520d);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i10, measuredHeight + abstractC4721b.mo11504l() + abstractC4721b.mo11506i() + this.f18103a.mo11513l(mo11520d));
                    c4722c.f18089e += measuredWidth + abstractC4721b.mo11505j() + abstractC4721b.mo11500u();
                    i7 = max;
                } else {
                    int measuredHeight3 = mo11520d.getMeasuredHeight();
                    long[] jArr3 = this.f18107e;
                    if (jArr3 != null) {
                        measuredHeight3 = m11443x(jArr3[i11]);
                    }
                    int measuredWidth3 = mo11520d.getMeasuredWidth();
                    long[] jArr4 = this.f18107e;
                    if (jArr4 != null) {
                        measuredWidth3 = m11442y(jArr4[i11]);
                    }
                    if (this.f18104b[i11] || abstractC4721b.mo11502o() <= f2) {
                        i8 = i5;
                    } else {
                        float mo11502o2 = measuredHeight3 + (abstractC4721b.mo11502o() * f3);
                        if (i9 == c4722c.f18092h - 1) {
                            mo11502o2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(mo11502o2);
                        if (round2 > abstractC4721b.mo11497y()) {
                            round2 = abstractC4721b.mo11497y();
                            this.f18104b[i11] = true;
                            c4722c.f18094j -= abstractC4721b.mo11502o();
                            i8 = i5;
                            z2 = true;
                        } else {
                            f4 += mo11502o2 - round2;
                            i8 = i5;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                round2++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                round2--;
                                d2 = d4 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int m11492A = m11492A(i, abstractC4721b, c4722c.f18097m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        mo11520d.measure(m11492A, makeMeasureSpec2);
                        measuredWidth3 = mo11520d.getMeasuredWidth();
                        int measuredHeight4 = mo11520d.getMeasuredHeight();
                        m11467Z(i11, m11492A, makeMeasureSpec2, mo11520d);
                        this.f18103a.mo11518f(i11, mo11520d);
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i10, measuredWidth3 + abstractC4721b.mo11505j() + abstractC4721b.mo11500u() + this.f18103a.mo11513l(mo11520d));
                    c4722c.f18089e += measuredHeight3 + abstractC4721b.mo11504l() + abstractC4721b.mo11506i();
                    i6 = i8;
                }
                c4722c.f18091g = Math.max(c4722c.f18091g, i7);
                i10 = i7;
            }
            i9++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i13 = i5;
        if (!z2 || i13 == c4722c.f18089e) {
            return;
        }
        m11444w(i, i2, c4722c, i3, i4, true);
    }

    /* renamed from: z */
    private int m11441z(int i, AbstractC4721b abstractC4721b, int i2) {
        int mo11499w;
        AbstractC4720a abstractC4720a = this.f18103a;
        int mo11515j = abstractC4720a.mo11515j(i, abstractC4720a.getPaddingTop() + this.f18103a.getPaddingBottom() + abstractC4721b.mo11504l() + abstractC4721b.mo11506i() + i2, abstractC4721b.getHeight());
        int size = View.MeasureSpec.getSize(mo11515j);
        if (size > abstractC4721b.mo11497y()) {
            mo11499w = abstractC4721b.mo11497y();
        } else if (size >= abstractC4721b.mo11499w()) {
            return mo11515j;
        } else {
            mo11499w = abstractC4721b.mo11499w();
        }
        return View.MeasureSpec.makeMeasureSpec(mo11499w, View.MeasureSpec.getMode(mo11515j));
    }

    /* renamed from: O */
    public boolean m11478O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f18103a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View mo11517h = this.f18103a.mo11517h(i);
            if (mo11517h != null && ((AbstractC4721b) mo11517h.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Q */
    public void m11476Q(View view, C4722c c4722c, int i, int i2, int i3, int i4) {
        int mo11506i;
        int mo11506i2;
        int mo11504l;
        int i5;
        AbstractC4721b abstractC4721b = (AbstractC4721b) view.getLayoutParams();
        int alignItems = this.f18103a.getAlignItems();
        if (abstractC4721b.mo11510d() != -1) {
            alignItems = abstractC4721b.mo11510d();
        }
        int i6 = c4722c.f18091g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f18103a.getFlexWrap() != 2) {
                    int i7 = i2 + i6;
                    view.layout(i, (i7 - view.getMeasuredHeight()) - abstractC4721b.mo11506i(), i3, i7 - abstractC4721b.mo11506i());
                    return;
                }
                mo11506i = (i2 - i6) + view.getMeasuredHeight() + abstractC4721b.mo11504l();
                i4 = (i4 - i6) + view.getMeasuredHeight();
                mo11504l = abstractC4721b.mo11504l();
                i5 = i4 + mo11504l;
                view.layout(i, mo11506i, i3, i5);
            } else if (alignItems == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + abstractC4721b.mo11504l()) - abstractC4721b.mo11506i()) / 2;
                int i8 = this.f18103a.getFlexWrap() != 2 ? i2 + measuredHeight : i2 - measuredHeight;
                view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                return;
            } else if (alignItems == 3) {
                int flexWrap = this.f18103a.getFlexWrap();
                int i9 = c4722c.f18096l;
                if (flexWrap != 2) {
                    mo11504l = Math.max(i9 - view.getBaseline(), abstractC4721b.mo11504l());
                    mo11506i = i2 + mo11504l;
                    i5 = i4 + mo11504l;
                    view.layout(i, mo11506i, i3, i5);
                }
                mo11506i2 = Math.max((i9 - view.getMeasuredHeight()) + view.getBaseline(), abstractC4721b.mo11506i());
                mo11506i = i2 - mo11506i2;
                i5 = i4 - mo11506i2;
                view.layout(i, mo11506i, i3, i5);
            } else if (alignItems != 4) {
                return;
            }
        }
        if (this.f18103a.getFlexWrap() != 2) {
            mo11506i = i2 + abstractC4721b.mo11504l();
            mo11504l = abstractC4721b.mo11504l();
            i5 = i4 + mo11504l;
            view.layout(i, mo11506i, i3, i5);
        }
        mo11506i = i2 - abstractC4721b.mo11506i();
        mo11506i2 = abstractC4721b.mo11506i();
        i5 = i4 - mo11506i2;
        view.layout(i, mo11506i, i3, i5);
    }

    /* renamed from: R */
    public void m11475R(View view, C4722c c4722c, boolean z, int i, int i2, int i3, int i4) {
        int mo11500u;
        int mo11505j;
        int i5;
        AbstractC4721b abstractC4721b = (AbstractC4721b) view.getLayoutParams();
        int alignItems = this.f18103a.getAlignItems();
        if (abstractC4721b.mo11510d() != -1) {
            alignItems = abstractC4721b.mo11510d();
        }
        int i6 = c4722c.f18091g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    mo11500u = ((i + i6) - view.getMeasuredWidth()) - abstractC4721b.mo11500u();
                    i3 = (i3 + i6) - view.getMeasuredWidth();
                    mo11505j = abstractC4721b.mo11500u();
                    i5 = i3 - mo11505j;
                    view.layout(mo11500u, i2, i5, i4);
                }
                mo11500u = (i - i6) + view.getMeasuredWidth() + abstractC4721b.mo11505j();
                i3 = (i3 - i6) + view.getMeasuredWidth();
                mo11505j = abstractC4721b.mo11505j();
                i5 = i3 + mo11505j;
                view.layout(mo11500u, i2, i5, i4);
            } else if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                mo11505j = (((i6 - view.getMeasuredWidth()) + C1143h.m22696b(marginLayoutParams)) - C1143h.m22697a(marginLayoutParams)) / 2;
                if (!z) {
                    mo11500u = i + mo11505j;
                    i5 = i3 + mo11505j;
                    view.layout(mo11500u, i2, i5, i4);
                }
                mo11500u = i - mo11505j;
                i5 = i3 - mo11505j;
                view.layout(mo11500u, i2, i5, i4);
            } else if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            mo11500u = i + abstractC4721b.mo11505j();
            mo11505j = abstractC4721b.mo11505j();
            i5 = i3 + mo11505j;
            view.layout(mo11500u, i2, i5, i4);
        }
        mo11500u = i - abstractC4721b.mo11500u();
        mo11505j = abstractC4721b.mo11500u();
        i5 = i3 - mo11505j;
        view.layout(mo11500u, i2, i5, i4);
    }

    /* renamed from: S */
    long m11474S(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    /* renamed from: X */
    public void m11469X() {
        m11468Y(0);
    }

    /* renamed from: Y */
    public void m11468Y(int i) {
        View mo11520d;
        if (i >= this.f18103a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f18103a.getFlexDirection();
        if (this.f18103a.getAlignItems() != 4) {
            for (C4722c c4722c : this.f18103a.getFlexLinesInternal()) {
                for (Integer num : c4722c.f18098n) {
                    View mo11520d2 = this.f18103a.mo11520d(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m11470W(mo11520d2, c4722c.f18091g, num.intValue());
                    } else if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    } else {
                        m11471V(mo11520d2, c4722c.f18091g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f18105c;
        List<C4722c> flexLinesInternal = this.f18103a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            C4722c c4722c2 = flexLinesInternal.get(i2);
            int i3 = c4722c2.f18092h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = c4722c2.f18099o + i4;
                if (i4 < this.f18103a.getFlexItemCount() && (mo11520d = this.f18103a.mo11520d(i5)) != null && mo11520d.getVisibility() != 8) {
                    AbstractC4721b abstractC4721b = (AbstractC4721b) mo11520d.getLayoutParams();
                    if (abstractC4721b.mo11510d() == -1 || abstractC4721b.mo11510d() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m11470W(mo11520d, c4722c2.f18091g, i5);
                        } else if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        } else {
                            m11471V(mo11520d, c4722c2.f18091g, i5);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        if (m11479N(r6, r1, r3) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
        m11466a(r7, r3, r6, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
        r24 = r8;
        r26 = r9;
        r5 = r13;
        r8 = r14;
        r14 = r7;
        r7 = r2;
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0083, code lost:
        if (m11479N(r6, r1, r3) != false) goto L13;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11465b(C4725b c4725b, int i, int i2, int i3, int i4, int i5, List<C4722c> list) {
        int i6;
        C4725b c4725b2;
        int i7;
        int i8;
        int i9;
        List<C4722c> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        C4722c c4722c;
        int i17;
        int i18 = i;
        int i19 = i2;
        int i20 = i5;
        boolean mo11514k = this.f18103a.mo11514k();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        c4725b.f18108a = arrayList;
        boolean z = i20 == -1;
        int m11482K = m11482K(mo11514k);
        int m11484I = m11484I(mo11514k);
        int m11483J = m11483J(mo11514k);
        int m11485H = m11485H(mo11514k);
        C4722c c4722c2 = new C4722c();
        int i21 = i4;
        c4722c2.f18099o = i21;
        int i22 = m11484I + m11482K;
        c4722c2.f18089e = i22;
        int flexItemCount = this.f18103a.getFlexItemCount();
        boolean z2 = z;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = Integer.MIN_VALUE;
        while (true) {
            if (i21 >= flexItemCount) {
                i6 = i24;
                c4725b2 = c4725b;
                break;
            }
            View mo11520d = this.f18103a.mo11520d(i21);
            if (mo11520d != null) {
                if (mo11520d.getVisibility() == 8) {
                    c4722c2.f18093i++;
                    c4722c2.f18092h++;
                } else {
                    if (mo11520d instanceof CompoundButton) {
                        m11445v((CompoundButton) mo11520d);
                    }
                    AbstractC4721b abstractC4721b = (AbstractC4721b) mo11520d.getLayoutParams();
                    int i27 = flexItemCount;
                    if (abstractC4721b.mo11510d() == 4) {
                        c4722c2.f18098n.add(Integer.valueOf(i21));
                    }
                    int m11486G = m11486G(abstractC4721b, mo11514k);
                    if (abstractC4721b.mo11501r() != -1.0f && mode == 1073741824) {
                        m11486G = Math.round(size * abstractC4721b.mo11501r());
                    }
                    if (mo11514k) {
                        int mo11519e = this.f18103a.mo11519e(i18, i22 + m11488E(abstractC4721b, true) + m11490C(abstractC4721b, true), m11486G);
                        i7 = size;
                        i8 = mode;
                        int mo11515j = this.f18103a.mo11515j(i19, m11483J + m11485H + m11489D(abstractC4721b, true) + m11491B(abstractC4721b, true) + i23, m11487F(abstractC4721b, true));
                        mo11520d.measure(mo11519e, mo11515j);
                        m11467Z(i21, mo11519e, mo11515j, mo11520d);
                        i9 = mo11519e;
                    } else {
                        i7 = size;
                        i8 = mode;
                        int mo11519e2 = this.f18103a.mo11519e(i19, m11483J + m11485H + m11489D(abstractC4721b, false) + m11491B(abstractC4721b, false) + i23, m11487F(abstractC4721b, false));
                        int mo11515j2 = this.f18103a.mo11515j(i18, m11488E(abstractC4721b, false) + i22 + m11490C(abstractC4721b, false), m11486G);
                        mo11520d.measure(mo11519e2, mo11515j2);
                        m11467Z(i21, mo11519e2, mo11515j2, mo11520d);
                        i9 = mo11515j2;
                    }
                    this.f18103a.mo11518f(i21, mo11520d);
                    m11458i(mo11520d, i21);
                    i24 = View.combineMeasuredStates(i24, mo11520d.getMeasuredState());
                    int i28 = i23;
                    int i29 = i22;
                    C4722c c4722c3 = c4722c2;
                    int i30 = i21;
                    list2 = arrayList;
                    int i31 = i9;
                    if (m11477P(mo11520d, i8, i7, c4722c2.f18089e, m11490C(abstractC4721b, mo11514k) + m11480M(mo11520d, mo11514k) + m11488E(abstractC4721b, mo11514k), abstractC4721b, i30, i25, arrayList.size())) {
                        if (c4722c3.m11494c() > 0) {
                            if (i30 > 0) {
                                i17 = i30 - 1;
                                c4722c = c4722c3;
                            } else {
                                c4722c = c4722c3;
                                i17 = 0;
                            }
                            m11466a(list2, c4722c, i17, i28);
                            i23 = c4722c.f18091g + i28;
                        } else {
                            i23 = i28;
                        }
                        if (!mo11514k) {
                            i10 = i2;
                            view = mo11520d;
                            i21 = i30;
                            if (abstractC4721b.mo11511a() == -1) {
                                AbstractC4720a abstractC4720a = this.f18103a;
                                view.measure(abstractC4720a.mo11519e(i10, abstractC4720a.getPaddingLeft() + this.f18103a.getPaddingRight() + abstractC4721b.mo11505j() + abstractC4721b.mo11500u() + i23, abstractC4721b.mo11511a()), i31);
                                m11458i(view, i21);
                            }
                            c4722c2 = new C4722c();
                            c4722c2.f18092h = 1;
                            i11 = i29;
                            c4722c2.f18089e = i11;
                            c4722c2.f18099o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        } else if (abstractC4721b.getHeight() == -1) {
                            AbstractC4720a abstractC4720a2 = this.f18103a;
                            i10 = i2;
                            i21 = i30;
                            view = mo11520d;
                            view.measure(i31, abstractC4720a2.mo11515j(i10, abstractC4720a2.getPaddingTop() + this.f18103a.getPaddingBottom() + abstractC4721b.mo11504l() + abstractC4721b.mo11506i() + i23, abstractC4721b.getHeight()));
                            m11458i(view, i21);
                            c4722c2 = new C4722c();
                            c4722c2.f18092h = 1;
                            i11 = i29;
                            c4722c2.f18089e = i11;
                            c4722c2.f18099o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        } else {
                            i10 = i2;
                            view = mo11520d;
                            i21 = i30;
                            c4722c2 = new C4722c();
                            c4722c2.f18092h = 1;
                            i11 = i29;
                            c4722c2.f18089e = i11;
                            c4722c2.f18099o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        }
                    } else {
                        i10 = i2;
                        view = mo11520d;
                        i21 = i30;
                        c4722c2 = c4722c3;
                        i11 = i29;
                        c4722c2.f18092h++;
                        i12 = i25 + 1;
                        i23 = i28;
                        i13 = i26;
                    }
                    c4722c2.f18101q |= abstractC4721b.mo11502o() != 0.0f;
                    c4722c2.f18102r |= abstractC4721b.mo11509e() != 0.0f;
                    int[] iArr = this.f18105c;
                    if (iArr != null) {
                        iArr[i21] = list2.size();
                    }
                    c4722c2.f18089e += m11480M(view, mo11514k) + m11488E(abstractC4721b, mo11514k) + m11490C(abstractC4721b, mo11514k);
                    c4722c2.f18094j += abstractC4721b.mo11502o();
                    c4722c2.f18095k += abstractC4721b.mo11509e();
                    this.f18103a.mo11522b(view, i21, i12, c4722c2);
                    int max = Math.max(i13, m11481L(view, mo11514k) + m11489D(abstractC4721b, mo11514k) + m11491B(abstractC4721b, mo11514k) + this.f18103a.mo11513l(view));
                    c4722c2.f18091g = Math.max(c4722c2.f18091g, max);
                    if (mo11514k) {
                        c4722c2.f18096l = this.f18103a.getFlexWrap() != 2 ? Math.max(c4722c2.f18096l, view.getBaseline() + abstractC4721b.mo11504l()) : Math.max(c4722c2.f18096l, (view.getMeasuredHeight() - view.getBaseline()) + abstractC4721b.mo11506i());
                    }
                    i14 = i27;
                    if (m11479N(i21, i14, c4722c2)) {
                        m11466a(list2, c4722c2, i21, i23);
                        i23 += c4722c2.f18091g;
                    }
                    i15 = i5;
                    if (i15 != -1 && list2.size() > 0) {
                        if (list2.get(list2.size() - 1).f18100p >= i15 && i21 >= i15 && !z2) {
                            i23 = -c4722c2.m11496a();
                            i16 = i3;
                            z2 = true;
                            if (i23 <= i16 && z2) {
                                c4725b2 = c4725b;
                                i6 = i24;
                                break;
                            }
                            i25 = i12;
                            i26 = max;
                        }
                    }
                    i16 = i3;
                    if (i23 <= i16) {
                    }
                    i25 = i12;
                    i26 = max;
                }
            }
            i21++;
            i18 = i;
            flexItemCount = i14;
            i19 = i10;
            i22 = i11;
            arrayList = list2;
            mode = i8;
            i20 = i15;
            size = i7;
        }
        c4725b2.f18109b = i6;
    }

    /* renamed from: c */
    public void m11464c(C4725b c4725b, int i, int i2) {
        m11465b(c4725b, i, i2, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, -1, null);
    }

    /* renamed from: d */
    public void m11463d(C4725b c4725b, int i, int i2, int i3, int i4, List<C4722c> list) {
        m11465b(c4725b, i, i2, i3, i4, -1, list);
    }

    /* renamed from: e */
    public void m11462e(C4725b c4725b, int i, int i2, int i3, int i4, List<C4722c> list) {
        m11465b(c4725b, i, i2, i3, 0, i4, list);
    }

    /* renamed from: f */
    public void m11461f(C4725b c4725b, int i, int i2) {
        m11465b(c4725b, i2, i, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, -1, null);
    }

    /* renamed from: g */
    public void m11460g(C4725b c4725b, int i, int i2, int i3, int i4, List<C4722c> list) {
        m11465b(c4725b, i2, i, i3, i4, -1, list);
    }

    /* renamed from: h */
    public void m11459h(C4725b c4725b, int i, int i2, int i3, int i4, List<C4722c> list) {
        m11465b(c4725b, i2, i, i3, 0, i4, list);
    }

    /* renamed from: j */
    public void m11457j(List<C4722c> list, int i) {
        int i2 = this.f18105c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.f18105c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f18106d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    /* renamed from: m */
    public int[] m11454m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f18103a.getFlexItemCount();
        return m11472U(flexItemCount, m11455l(flexItemCount), sparseIntArray);
    }

    /* renamed from: n */
    public int[] m11453n(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f18103a.getFlexItemCount();
        List<C4726c> m11455l = m11455l(flexItemCount);
        C4726c c4726c = new C4726c();
        if (view == null || !(layoutParams instanceof AbstractC4721b)) {
            c4726c.f18111b = 1;
        } else {
            c4726c.f18111b = ((AbstractC4721b) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= this.f18103a.getFlexItemCount()) {
            c4726c.f18110a = flexItemCount;
        } else {
            c4726c.f18110a = i;
            while (i < flexItemCount) {
                m11455l.get(i).f18110a++;
                i++;
            }
        }
        m11455l.add(c4726c);
        return m11472U(flexItemCount + 1, m11455l, sparseIntArray);
    }

    /* renamed from: o */
    public void m11452o(int i, int i2, int i3) {
        int i4;
        int i5;
        ArrayList arrayList;
        int flexDirection = this.f18103a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            i4 = mode;
            i5 = size;
        } else if (flexDirection != 2 && flexDirection != 3) {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        } else {
            i4 = View.MeasureSpec.getMode(i);
            i5 = View.MeasureSpec.getSize(i);
        }
        List<C4722c> flexLinesInternal = this.f18103a.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.f18103a.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f18091g = i5 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f18103a.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i5 - sumOfCrossSize;
                    C4722c c4722c = new C4722c();
                    c4722c.f18091g = i7;
                    flexLinesInternal.add(0, c4722c);
                    return;
                }
                if (alignContent != 2) {
                    if (alignContent != 3) {
                        if (alignContent != 4) {
                            if (alignContent != 5 || sumOfCrossSize >= i5) {
                                return;
                            }
                            float size2 = (i5 - sumOfCrossSize) / flexLinesInternal.size();
                            int size3 = flexLinesInternal.size();
                            float f = 0.0f;
                            while (i6 < size3) {
                                C4722c c4722c2 = flexLinesInternal.get(i6);
                                float f2 = c4722c2.f18091g + size2;
                                if (i6 == flexLinesInternal.size() - 1) {
                                    f2 += f;
                                    f = 0.0f;
                                }
                                int round = Math.round(f2);
                                f += f2 - round;
                                if (f > 1.0f) {
                                    round++;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    round--;
                                    f += 1.0f;
                                }
                                c4722c2.f18091g = round;
                                i6++;
                            }
                            return;
                        } else if (sumOfCrossSize < i5) {
                            int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                            arrayList = new ArrayList();
                            C4722c c4722c3 = new C4722c();
                            c4722c3.f18091g = size4;
                            for (C4722c c4722c4 : flexLinesInternal) {
                                arrayList.add(c4722c3);
                                arrayList.add(c4722c4);
                                arrayList.add(c4722c3);
                            }
                        }
                    } else if (sumOfCrossSize >= i5) {
                        return;
                    } else {
                        float size5 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        arrayList = new ArrayList();
                        int size6 = flexLinesInternal.size();
                        float f3 = 0.0f;
                        while (i6 < size6) {
                            arrayList.add(flexLinesInternal.get(i6));
                            if (i6 != flexLinesInternal.size() - 1) {
                                C4722c c4722c5 = new C4722c();
                                if (i6 == flexLinesInternal.size() - 2) {
                                    c4722c5.f18091g = Math.round(f3 + size5);
                                    f3 = 0.0f;
                                } else {
                                    c4722c5.f18091g = Math.round(size5);
                                }
                                int i8 = c4722c5.f18091g;
                                f3 += size5 - i8;
                                if (f3 > 1.0f) {
                                    c4722c5.f18091g = i8 + 1;
                                    f3 -= 1.0f;
                                } else if (f3 < -1.0f) {
                                    c4722c5.f18091g = i8 - 1;
                                    f3 += 1.0f;
                                }
                                arrayList.add(c4722c5);
                            }
                            i6++;
                        }
                    }
                    this.f18103a.setFlexLines(arrayList);
                    return;
                }
                this.f18103a.setFlexLines(m11456k(flexLinesInternal, i5, sumOfCrossSize));
            }
        }
    }

    /* renamed from: p */
    public void m11451p(int i, int i2) {
        m11450q(i, i2, 0);
    }

    /* renamed from: q */
    public void m11450q(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        m11449r(this.f18103a.getFlexItemCount());
        if (i3 >= this.f18103a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f18103a.getFlexDirection();
        int flexDirection2 = this.f18103a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.f18103a.getLargestMainSize();
            if (mode != 1073741824 && largestMainSize <= size) {
                size = largestMainSize;
            }
            paddingLeft = this.f18103a.getPaddingLeft();
            paddingRight = this.f18103a.getPaddingRight();
        } else if (flexDirection2 != 2 && flexDirection2 != 3) {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f18103a.getLargestMainSize();
            }
            paddingLeft = this.f18103a.getPaddingTop();
            paddingRight = this.f18103a.getPaddingBottom();
        }
        int i4 = paddingLeft + paddingRight;
        int i5 = 0;
        int[] iArr = this.f18105c;
        if (iArr != null) {
            i5 = iArr[i3];
        }
        List<C4722c> flexLinesInternal = this.f18103a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i6 = i5; i6 < size2; i6++) {
            C4722c c4722c = flexLinesInternal.get(i6);
            int i7 = c4722c.f18089e;
            if (i7 < size && c4722c.f18101q) {
                m11444w(i, i2, c4722c, size, i4, false);
            } else if (i7 > size && c4722c.f18102r) {
                m11473T(i, i2, c4722c, size, i4, false);
            }
        }
    }

    /* renamed from: s */
    public void m11448s(int i) {
        int[] iArr = this.f18105c;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f18105c = new int[i];
        } else if (iArr.length >= i) {
        } else {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f18105c = Arrays.copyOf(iArr, i);
        }
    }

    /* renamed from: t */
    public void m11447t(int i) {
        long[] jArr = this.f18106d;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f18106d = new long[i];
        } else if (jArr.length >= i) {
        } else {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f18106d = Arrays.copyOf(jArr, i);
        }
    }

    /* renamed from: u */
    public void m11446u(int i) {
        long[] jArr = this.f18107e;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f18107e = new long[i];
        } else if (jArr.length >= i) {
        } else {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f18107e = Arrays.copyOf(jArr, i);
        }
    }

    /* renamed from: x */
    public int m11443x(long j) {
        return (int) (j >> 32);
    }

    /* renamed from: y */
    public int m11442y(long j) {
        return (int) j;
    }
}
