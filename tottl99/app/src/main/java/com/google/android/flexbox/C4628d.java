package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.widget.C0490c;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p038l.C1117h;

/* renamed from: com.google.android.flexbox.d */
/* loaded from: classes.dex */
public class C4628d {

    /* renamed from: a */
    private final AbstractC4625a f17917a;

    /* renamed from: b */
    private boolean[] f17918b;

    /* renamed from: c */
    int[] f17919c;

    /* renamed from: d */
    long[] f17920d;

    /* renamed from: e */
    private long[] f17921e;

    /* renamed from: com.google.android.flexbox.d$b */
    /* loaded from: classes.dex */
    public static class C4630b {

        /* renamed from: a */
        List<C4627c> f17922a;

        /* renamed from: b */
        int f17923b;

        /* renamed from: a */
        public void mo16114a() {
            this.f17922a = null;
            this.f17923b = 0;
        }
    }

    /* renamed from: com.google.android.flexbox.d$c */
    /* loaded from: classes.dex */
    public static class C4631c implements Comparable<C4631c> {

        /* renamed from: a */
        int f17924a;

        /* renamed from: b */
        int f17925b;

        private C4631c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C4631c c4631c) {
            int i = this.f17925b;
            int i2 = c4631c.f17925b;
            return i != i2 ? i - i2 : this.f17924a - c4631c.f17924a;
        }

        public String toString() {
            return "Order{order=" + this.f17925b + ", index=" + this.f17924a + '}';
        }
    }

    public C4628d(AbstractC4625a abstractC4625a) {
        this.f17917a = abstractC4625a;
    }

    /* renamed from: A */
    private int m20262A(int i, AbstractC4626b abstractC4626b, int i2) {
        int mo16041g;
        AbstractC4625a abstractC4625a = this.f17917a;
        int mo15994e = abstractC4625a.mo15994e(i, abstractC4625a.getPaddingLeft() + this.f17917a.getPaddingRight() + abstractC4626b.mo16046j() + abstractC4626b.mo16051u() + i2, abstractC4626b.mo16037a());
        int size = View.MeasureSpec.getSize(mo15994e);
        if (size > abstractC4626b.mo16036B()) {
            mo16041g = abstractC4626b.mo16036B();
        } else if (size >= abstractC4626b.mo16041g()) {
            return mo15994e;
        } else {
            mo16041g = abstractC4626b.mo16041g();
        }
        return View.MeasureSpec.makeMeasureSpec(mo16041g, View.MeasureSpec.getMode(mo15994e));
    }

    /* renamed from: B */
    private int m20263B(AbstractC4626b abstractC4626b, boolean z) {
        return z ? abstractC4626b.mo16045i() : abstractC4626b.mo16051u();
    }

    /* renamed from: C */
    private int m20264C(AbstractC4626b abstractC4626b, boolean z) {
        return z ? abstractC4626b.mo16051u() : abstractC4626b.mo16045i();
    }

    /* renamed from: D */
    private int m20265D(AbstractC4626b abstractC4626b, boolean z) {
        return z ? abstractC4626b.mo16047m() : abstractC4626b.mo16046j();
    }

    /* renamed from: E */
    private int m20266E(AbstractC4626b abstractC4626b, boolean z) {
        return z ? abstractC4626b.mo16046j() : abstractC4626b.mo16047m();
    }

    /* renamed from: F */
    private int m20267F(AbstractC4626b abstractC4626b, boolean z) {
        return z ? abstractC4626b.getHeight() : abstractC4626b.mo16037a();
    }

    /* renamed from: G */
    private int m20268G(AbstractC4626b abstractC4626b, boolean z) {
        return z ? abstractC4626b.mo16037a() : abstractC4626b.getHeight();
    }

    /* renamed from: H */
    private int m20269H(boolean z) {
        return z ? this.f17917a.getPaddingBottom() : this.f17917a.getPaddingEnd();
    }

    /* renamed from: I */
    private int m20270I(boolean z) {
        return z ? this.f17917a.getPaddingEnd() : this.f17917a.getPaddingBottom();
    }

    /* renamed from: J */
    private int m20271J(boolean z) {
        return z ? this.f17917a.getPaddingTop() : this.f17917a.getPaddingStart();
    }

    /* renamed from: K */
    private int m20272K(boolean z) {
        return z ? this.f17917a.getPaddingStart() : this.f17917a.getPaddingTop();
    }

    /* renamed from: L */
    private int m20273L(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: M */
    private int m20274M(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: N */
    private boolean m20275N(int i, int i2, C4627c c4627c) {
        return i == i2 - 1 && c4627c.mo16088c() != 0;
    }

    /* renamed from: P */
    private boolean m20276P(View view, int i, int i2, int i3, int i4, AbstractC4626b abstractC4626b, int i5, int i6, int i7) {
        if (this.f17917a.getFlexWrap() == 0) {
            return false;
        }
        if (abstractC4626b.mo16054x()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f17917a.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int mo16014i = this.f17917a.mo16014i(view, i5, i6);
        if (mo16014i > 0) {
            i4 += mo16014i;
        }
        return i2 < i3 + i4;
    }

    /* renamed from: T */
    private void m20277T(int i, int i2, C4627c c4627c, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = c4627c.f17903e;
        float f = c4627c.f17909k;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i8) {
            return;
        }
        float f3 = (i8 - i3) / f;
        c4627c.f17903e = i4 + c4627c.f17904f;
        if (!z) {
            c4627c.f17905g = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < c4627c.f17906h) {
            int i11 = c4627c.f17913o + i9;
            View mo15993d = this.f17917a.mo15993d(i11);
            if (mo15993d == null || mo15993d.getVisibility() == 8) {
                i5 = i8;
                i6 = i9;
            } else {
                AbstractC4626b abstractC4626b = (AbstractC4626b) mo15993d.getLayoutParams();
                int flexDirection = this.f17917a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i5 = i8;
                    int i12 = i9;
                    int measuredWidth = mo15993d.getMeasuredWidth();
                    long[] jArr = this.f17921e;
                    if (jArr != null) {
                        measuredWidth = mo16113y(jArr[i11]);
                    }
                    int measuredHeight = mo15993d.getMeasuredHeight();
                    long[] jArr2 = this.f17921e;
                    if (jArr2 != null) {
                        measuredHeight = mo16112x(jArr2[i11]);
                    }
                    if (this.f17918b[i11] || abstractC4626b.mo16040e() <= 0.0f) {
                        i6 = i12;
                    } else {
                        float mo16040e = measuredWidth - (abstractC4626b.mo16040e() * f3);
                        i6 = i12;
                        if (i6 == c4627c.f17906h - 1) {
                            mo16040e += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(mo16040e);
                        if (round < abstractC4626b.mo16041g()) {
                            round = abstractC4626b.mo16041g();
                            this.f17918b[i11] = true;
                            c4627c.f17909k -= abstractC4626b.mo16040e();
                            z2 = true;
                        } else {
                            f4 += mo16040e - round;
                            double d = f4;
                            if (d > 1.0d) {
                                round++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f4 += 1.0f;
                            }
                        }
                        int m20289z = m20289z(i2, abstractC4626b, c4627c.f17911m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        mo15993d.measure(makeMeasureSpec, m20289z);
                        int measuredWidth2 = mo15993d.getMeasuredWidth();
                        int measuredHeight2 = mo15993d.getMeasuredHeight();
                        m20281Z(i11, makeMeasureSpec, m20289z, mo15993d);
                        this.f17917a.mo15995f(i11, mo15993d);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i10, measuredHeight + abstractC4626b.mo16047m() + abstractC4626b.mo16045i() + this.f17917a.mo16017l(mo15993d));
                    c4627c.f17903e += measuredWidth + abstractC4626b.mo16046j() + abstractC4626b.mo16051u();
                    i7 = max;
                } else {
                    int measuredHeight3 = mo15993d.getMeasuredHeight();
                    long[] jArr3 = this.f17921e;
                    if (jArr3 != null) {
                        measuredHeight3 = mo16112x(jArr3[i11]);
                    }
                    int measuredWidth3 = mo15993d.getMeasuredWidth();
                    long[] jArr4 = this.f17921e;
                    if (jArr4 != null) {
                        measuredWidth3 = mo16113y(jArr4[i11]);
                    }
                    if (this.f17918b[i11] || abstractC4626b.mo16040e() <= f2) {
                        i5 = i8;
                        i6 = i9;
                    } else {
                        float mo16040e2 = measuredHeight3 - (abstractC4626b.mo16040e() * f3);
                        if (i9 == c4627c.f17906h - 1) {
                            mo16040e2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(mo16040e2);
                        if (round2 < abstractC4626b.mo16052w()) {
                            round2 = abstractC4626b.mo16052w();
                            this.f17918b[i11] = true;
                            c4627c.f17909k -= abstractC4626b.mo16040e();
                            i5 = i8;
                            i6 = i9;
                            z2 = true;
                        } else {
                            f4 += mo16040e2 - round2;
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
                        int m20262A = m20262A(i, abstractC4626b, c4627c.f17911m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        mo15993d.measure(m20262A, makeMeasureSpec2);
                        measuredWidth3 = mo15993d.getMeasuredWidth();
                        int measuredHeight4 = mo15993d.getMeasuredHeight();
                        m20281Z(i11, m20262A, makeMeasureSpec2, mo15993d);
                        this.f17917a.mo15995f(i11, mo15993d);
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i10, measuredWidth3 + abstractC4626b.mo16046j() + abstractC4626b.mo16051u() + this.f17917a.mo16017l(mo15993d));
                    c4627c.f17903e += measuredHeight3 + abstractC4626b.mo16047m() + abstractC4626b.mo16045i();
                }
                c4627c.f17905g = Math.max(c4627c.f17905g, i7);
                i10 = i7;
            }
            i9 = i6 + 1;
            i8 = i5;
            f2 = 0.0f;
        }
        int i13 = i8;
        if (!z2 || i13 == c4627c.f17903e) {
            return;
        }
        m20277T(i, i2, c4627c, i3, i4, true);
    }

    /* renamed from: U */
    private int[] m20278U(int i, List<C4631c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (C4631c c4631c : list) {
            int i3 = c4631c.f17924a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c4631c.f17925b);
            i2++;
        }
        return iArr;
    }

    /* renamed from: V */
    private void m20279V(View view, int i, int i2) {
        AbstractC4626b abstractC4626b = (AbstractC4626b) view.getLayoutParams();
        int min = Math.min(Math.max(((i - abstractC4626b.mo16046j()) - abstractC4626b.mo16051u()) - this.f17917a.mo16017l(view), abstractC4626b.mo16041g()), abstractC4626b.mo16036B());
        long[] jArr = this.f17921e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? mo16112x(jArr[i2]) : view.getMeasuredHeight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        m20281Z(i2, makeMeasureSpec2, makeMeasureSpec, view);
        this.f17917a.mo15995f(i2, view);
    }

    /* renamed from: W */
    private void m20280W(View view, int i, int i2) {
        AbstractC4626b abstractC4626b = (AbstractC4626b) view.getLayoutParams();
        int min = Math.min(Math.max(((i - abstractC4626b.mo16047m()) - abstractC4626b.mo16045i()) - this.f17917a.mo16017l(view), abstractC4626b.mo16052w()), abstractC4626b.mo16055y());
        long[] jArr = this.f17921e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? mo16113y(jArr[i2]) : view.getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        m20281Z(i2, makeMeasureSpec, makeMeasureSpec2, view);
        this.f17917a.mo15995f(i2, view);
    }

    /* renamed from: Z */
    private void m20281Z(int i, int i2, int i3, View view) {
        long[] jArr = this.f17920d;
        if (jArr != null) {
            jArr[i] = mo16093S(i2, i3);
        }
        long[] jArr2 = this.f17921e;
        if (jArr2 != null) {
            jArr2[i] = mo16093S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    private void m20282a(List<C4627c> list, C4627c c4627c, int i, int i2) {
        c4627c.f17911m = i2;
        this.f17917a.mo15991c(c4627c);
        c4627c.f17914p = i;
        list.add(c4627c);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20283i(View view, int i) {
        boolean z;
        AbstractC4626b abstractC4626b = (AbstractC4626b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < abstractC4626b.mo16041g()) {
            measuredWidth = abstractC4626b.mo16041g();
        } else if (measuredWidth <= abstractC4626b.mo16036B()) {
            z = false;
            if (measuredHeight >= abstractC4626b.mo16052w()) {
                measuredHeight = abstractC4626b.mo16052w();
            } else if (measuredHeight > abstractC4626b.mo16055y()) {
                measuredHeight = abstractC4626b.mo16055y();
            } else {
                z2 = z;
            }
            if (z2) {
                return;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            m20281Z(i, makeMeasureSpec, makeMeasureSpec2, view);
            this.f17917a.mo15995f(i, view);
            return;
        } else {
            measuredWidth = abstractC4626b.mo16036B();
        }
        z = true;
        if (measuredHeight >= abstractC4626b.mo16052w()) {
        }
        if (z2) {
        }
    }

    /* renamed from: k */
    private List<C4627c> m20284k(List<C4627c> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        C4627c c4627c = new C4627c();
        c4627c.f17905g = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(c4627c);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(c4627c);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    private List<C4631c> m20285l(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            C4631c c4631c = new C4631c();
            c4631c.f17925b = ((AbstractC4626b) this.f17917a.mo16013h(i2).getLayoutParams()).getOrder();
            c4631c.f17924a = i2;
            arrayList.add(c4631c);
        }
        return arrayList;
    }

    /* renamed from: r */
    private void m20286r(int i) {
        boolean[] zArr = this.f17918b;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17918b = new boolean[i];
        } else if (zArr.length >= i) {
            Arrays.fill(zArr, false);
        } else {
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17918b = new boolean[i];
        }
    }

    /* renamed from: v */
    private void m20287v(CompoundButton compoundButton) {
        AbstractC4626b abstractC4626b = (AbstractC4626b) compoundButton.getLayoutParams();
        int mo16041g = abstractC4626b.mo16041g();
        int mo16052w = abstractC4626b.mo16052w();
        Drawable m2675a = C0490c.m2675a(compoundButton);
        int i = 0;
        int minimumWidth = m2675a == null ? 0 : m2675a.getMinimumWidth();
        if (m2675a != null) {
            i = m2675a.getMinimumHeight();
        }
        if (mo16041g == -1) {
            mo16041g = minimumWidth;
        }
        abstractC4626b.mo16044h(mo16041g);
        if (mo16052w == -1) {
            mo16052w = i;
        }
        abstractC4626b.mo16048n(mo16052w);
    }

    /* renamed from: w */
    private void m20288w(int i, int i2, C4627c c4627c, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        double d2;
        float f = c4627c.f17908j;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = c4627c.f17903e)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        c4627c.f17903e = i4 + c4627c.f17904f;
        if (!z) {
            c4627c.f17905g = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < c4627c.f17906h) {
            int i11 = c4627c.f17913o + i9;
            View mo15993d = this.f17917a.mo15993d(i11);
            if (mo15993d == null || mo15993d.getVisibility() == 8) {
                i6 = i5;
            } else {
                AbstractC4626b abstractC4626b = (AbstractC4626b) mo15993d.getLayoutParams();
                int flexDirection = this.f17917a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i12 = i5;
                    int measuredWidth = mo15993d.getMeasuredWidth();
                    long[] jArr = this.f17921e;
                    if (jArr != null) {
                        measuredWidth = mo16113y(jArr[i11]);
                    }
                    int measuredHeight = mo15993d.getMeasuredHeight();
                    long[] jArr2 = this.f17921e;
                    i6 = i12;
                    if (jArr2 != null) {
                        measuredHeight = mo16112x(jArr2[i11]);
                    }
                    if (!this.f17918b[i11] && abstractC4626b.mo16049o() > 0.0f) {
                        float mo16049o = measuredWidth + (abstractC4626b.mo16049o() * f3);
                        if (i9 == c4627c.f17906h - 1) {
                            mo16049o += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(mo16049o);
                        if (round > abstractC4626b.mo16036B()) {
                            round = abstractC4626b.mo16036B();
                            this.f17918b[i11] = true;
                            c4627c.f17908j -= abstractC4626b.mo16049o();
                            z2 = true;
                        } else {
                            f4 += mo16049o - round;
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
                        int m20289z = m20289z(i2, abstractC4626b, c4627c.f17911m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        mo15993d.measure(makeMeasureSpec, m20289z);
                        int measuredWidth2 = mo15993d.getMeasuredWidth();
                        int measuredHeight2 = mo15993d.getMeasuredHeight();
                        m20281Z(i11, makeMeasureSpec, m20289z, mo15993d);
                        this.f17917a.mo15995f(i11, mo15993d);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i10, measuredHeight + abstractC4626b.mo16047m() + abstractC4626b.mo16045i() + this.f17917a.mo16017l(mo15993d));
                    c4627c.f17903e += measuredWidth + abstractC4626b.mo16046j() + abstractC4626b.mo16051u();
                    i7 = max;
                } else {
                    int measuredHeight3 = mo15993d.getMeasuredHeight();
                    long[] jArr3 = this.f17921e;
                    if (jArr3 != null) {
                        measuredHeight3 = mo16112x(jArr3[i11]);
                    }
                    int measuredWidth3 = mo15993d.getMeasuredWidth();
                    long[] jArr4 = this.f17921e;
                    if (jArr4 != null) {
                        measuredWidth3 = mo16113y(jArr4[i11]);
                    }
                    if (this.f17918b[i11] || abstractC4626b.mo16049o() <= f2) {
                        i8 = i5;
                    } else {
                        float mo16049o2 = measuredHeight3 + (abstractC4626b.mo16049o() * f3);
                        if (i9 == c4627c.f17906h - 1) {
                            mo16049o2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(mo16049o2);
                        if (round2 > abstractC4626b.mo16055y()) {
                            round2 = abstractC4626b.mo16055y();
                            this.f17918b[i11] = true;
                            c4627c.f17908j -= abstractC4626b.mo16049o();
                            i8 = i5;
                            z2 = true;
                        } else {
                            f4 += mo16049o2 - round2;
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
                        int m20262A = m20262A(i, abstractC4626b, c4627c.f17911m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        mo15993d.measure(m20262A, makeMeasureSpec2);
                        measuredWidth3 = mo15993d.getMeasuredWidth();
                        int measuredHeight4 = mo15993d.getMeasuredHeight();
                        m20281Z(i11, m20262A, makeMeasureSpec2, mo15993d);
                        this.f17917a.mo15995f(i11, mo15993d);
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i10, measuredWidth3 + abstractC4626b.mo16046j() + abstractC4626b.mo16051u() + this.f17917a.mo16017l(mo15993d));
                    c4627c.f17903e += measuredHeight3 + abstractC4626b.mo16047m() + abstractC4626b.mo16045i();
                    i6 = i8;
                }
                c4627c.f17905g = Math.max(c4627c.f17905g, i7);
                i10 = i7;
            }
            i9++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i13 = i5;
        if (!z2 || i13 == c4627c.f17903e) {
            return;
        }
        m20288w(i, i2, c4627c, i3, i4, true);
    }

    /* renamed from: z */
    private int m20289z(int i, AbstractC4626b abstractC4626b, int i2) {
        int mo16052w;
        AbstractC4625a abstractC4625a = this.f17917a;
        int mo16015j = abstractC4625a.mo16015j(i, abstractC4625a.getPaddingTop() + this.f17917a.getPaddingBottom() + abstractC4626b.mo16047m() + abstractC4626b.mo16045i() + i2, abstractC4626b.getHeight());
        int size = View.MeasureSpec.getSize(mo16015j);
        if (size > abstractC4626b.mo16055y()) {
            mo16052w = abstractC4626b.mo16055y();
        } else if (size >= abstractC4626b.mo16052w()) {
            return mo16015j;
        } else {
            mo16052w = abstractC4626b.mo16052w();
        }
        return View.MeasureSpec.makeMeasureSpec(mo16052w, View.MeasureSpec.getMode(mo16015j));
    }

    /* renamed from: O */
    public boolean mo16090O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17917a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View mo16013h = this.f17917a.mo16013h(i);
            if (mo16013h != null && ((AbstractC4626b) mo16013h.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Q */
    public void mo16091Q(View view, C4627c c4627c, int i, int i2, int i3, int i4) {
        int mo16045i;
        int mo16045i2;
        int mo16047m;
        int i5;
        AbstractC4626b abstractC4626b = (AbstractC4626b) view.getLayoutParams();
        int alignItems = this.f17917a.getAlignItems();
        if (abstractC4626b.mo16038d() != -1) {
            alignItems = abstractC4626b.mo16038d();
        }
        int i6 = c4627c.f17905g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f17917a.getFlexWrap() != 2) {
                    int i7 = i2 + i6;
                    view.layout(i, (i7 - view.getMeasuredHeight()) - abstractC4626b.mo16045i(), i3, i7 - abstractC4626b.mo16045i());
                    return;
                }
                mo16045i = (i2 - i6) + view.getMeasuredHeight() + abstractC4626b.mo16047m();
                i4 = (i4 - i6) + view.getMeasuredHeight();
                mo16047m = abstractC4626b.mo16047m();
                i5 = i4 + mo16047m;
                view.layout(i, mo16045i, i3, i5);
            } else if (alignItems == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + abstractC4626b.mo16047m()) - abstractC4626b.mo16045i()) / 2;
                int i8 = this.f17917a.getFlexWrap() != 2 ? i2 + measuredHeight : i2 - measuredHeight;
                view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                return;
            } else if (alignItems == 3) {
                int flexWrap = this.f17917a.getFlexWrap();
                int i9 = c4627c.f17910l;
                if (flexWrap != 2) {
                    mo16047m = Math.max(i9 - view.getBaseline(), abstractC4626b.mo16047m());
                    mo16045i = i2 + mo16047m;
                    i5 = i4 + mo16047m;
                    view.layout(i, mo16045i, i3, i5);
                }
                mo16045i2 = Math.max((i9 - view.getMeasuredHeight()) + view.getBaseline(), abstractC4626b.mo16045i());
                mo16045i = i2 - mo16045i2;
                i5 = i4 - mo16045i2;
                view.layout(i, mo16045i, i3, i5);
            } else if (alignItems != 4) {
                return;
            }
        }
        if (this.f17917a.getFlexWrap() != 2) {
            mo16045i = i2 + abstractC4626b.mo16047m();
            mo16047m = abstractC4626b.mo16047m();
            i5 = i4 + mo16047m;
            view.layout(i, mo16045i, i3, i5);
        }
        mo16045i = i2 - abstractC4626b.mo16045i();
        mo16045i2 = abstractC4626b.mo16045i();
        i5 = i4 - mo16045i2;
        view.layout(i, mo16045i, i3, i5);
    }

    /* renamed from: R */
    public void mo16092R(View view, C4627c c4627c, boolean z, int i, int i2, int i3, int i4) {
        int mo16051u;
        int mo16046j;
        int i5;
        AbstractC4626b abstractC4626b = (AbstractC4626b) view.getLayoutParams();
        int alignItems = this.f17917a.getAlignItems();
        if (abstractC4626b.mo16038d() != -1) {
            alignItems = abstractC4626b.mo16038d();
        }
        int i6 = c4627c.f17905g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    mo16051u = ((i + i6) - view.getMeasuredWidth()) - abstractC4626b.mo16051u();
                    i3 = (i3 + i6) - view.getMeasuredWidth();
                    mo16046j = abstractC4626b.mo16051u();
                    i5 = i3 - mo16046j;
                    view.layout(mo16051u, i2, i5, i4);
                }
                mo16051u = (i - i6) + view.getMeasuredWidth() + abstractC4626b.mo16046j();
                i3 = (i3 - i6) + view.getMeasuredWidth();
                mo16046j = abstractC4626b.mo16046j();
                i5 = i3 + mo16046j;
                view.layout(mo16051u, i2, i5, i4);
            } else if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                mo16046j = (((i6 - view.getMeasuredWidth()) + C1117h.m6196b(marginLayoutParams)) - C1117h.m6195a(marginLayoutParams)) / 2;
                if (!z) {
                    mo16051u = i + mo16046j;
                    i5 = i3 + mo16046j;
                    view.layout(mo16051u, i2, i5, i4);
                }
                mo16051u = i - mo16046j;
                i5 = i3 - mo16046j;
                view.layout(mo16051u, i2, i5, i4);
            } else if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            mo16051u = i + abstractC4626b.mo16046j();
            mo16046j = abstractC4626b.mo16046j();
            i5 = i3 + mo16046j;
            view.layout(mo16051u, i2, i5, i4);
        }
        mo16051u = i - abstractC4626b.mo16051u();
        mo16046j = abstractC4626b.mo16051u();
        i5 = i3 - mo16046j;
        view.layout(mo16051u, i2, i5, i4);
    }

    /* renamed from: S */
    long mo16093S(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    /* renamed from: X */
    public void mo16094X() {
        mo16095Y(0);
    }

    /* renamed from: Y */
    public void mo16095Y(int i) {
        View mo15993d;
        if (i >= this.f17917a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f17917a.getFlexDirection();
        if (this.f17917a.getAlignItems() != 4) {
            for (C4627c c4627c : this.f17917a.getFlexLinesInternal()) {
                for (Integer num : c4627c.f17912n) {
                    View mo15993d2 = this.f17917a.mo15993d(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m20280W(mo15993d2, c4627c.f17905g, num.intValue());
                    } else if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    } else {
                        m20279V(mo15993d2, c4627c.f17905g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f17919c;
        List<C4627c> flexLinesInternal = this.f17917a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            C4627c c4627c2 = flexLinesInternal.get(i2);
            int i3 = c4627c2.f17906h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = c4627c2.f17913o + i4;
                if (i4 < this.f17917a.getFlexItemCount() && (mo15993d = this.f17917a.mo15993d(i5)) != null && mo15993d.getVisibility() != 8) {
                    AbstractC4626b abstractC4626b = (AbstractC4626b) mo15993d.getLayoutParams();
                    if (abstractC4626b.mo16038d() == -1 || abstractC4626b.mo16038d() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m20280W(mo15993d, c4627c2.f17905g, i5);
                        } else if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        } else {
                            m20279V(mo15993d, c4627c2.f17905g, i5);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        if (m20275N(r6, r1, r3) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
        m20282a(r7, r3, r6, r0);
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
        if (m20275N(r6, r1, r3) != false) goto L13;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo16096b(C4630b c4630b, int i, int i2, int i3, int i4, int i5, List<C4627c> list) {
        int i6;
        C4630b c4630b2;
        int i7;
        int i8;
        int i9;
        List<C4627c> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        C4627c c4627c;
        int i17;
        int i18 = i;
        int i19 = i2;
        int i20 = i5;
        boolean mo16016k = this.f17917a.mo16016k();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        c4630b.f17922a = arrayList;
        boolean z = i20 == -1;
        int m20272K = m20272K(mo16016k);
        int m20270I = m20270I(mo16016k);
        int m20271J = m20271J(mo16016k);
        int m20269H = m20269H(mo16016k);
        C4627c c4627c2 = new C4627c();
        int i21 = i4;
        c4627c2.f17913o = i21;
        int i22 = m20270I + m20272K;
        c4627c2.f17903e = i22;
        int flexItemCount = this.f17917a.getFlexItemCount();
        boolean z2 = z;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = Integer.MIN_VALUE;
        while (true) {
            if (i21 >= flexItemCount) {
                i6 = i24;
                c4630b2 = c4630b;
                break;
            }
            View mo15993d = this.f17917a.mo15993d(i21);
            if (mo15993d != null) {
                if (mo15993d.getVisibility() == 8) {
                    c4627c2.f17907i++;
                    c4627c2.f17906h++;
                } else {
                    if (mo15993d instanceof CompoundButton) {
                        m20287v((CompoundButton) mo15993d);
                    }
                    AbstractC4626b abstractC4626b = (AbstractC4626b) mo15993d.getLayoutParams();
                    int i27 = flexItemCount;
                    if (abstractC4626b.mo16038d() == 4) {
                        c4627c2.f17912n.add(Integer.valueOf(i21));
                    }
                    int m20268G = m20268G(abstractC4626b, mo16016k);
                    if (abstractC4626b.mo16050r() != -1.0f && mode == 1073741824) {
                        m20268G = Math.round(size * abstractC4626b.mo16050r());
                    }
                    if (mo16016k) {
                        int mo15994e = this.f17917a.mo15994e(i18, i22 + m20266E(abstractC4626b, true) + m20264C(abstractC4626b, true), m20268G);
                        i7 = size;
                        i8 = mode;
                        int mo16015j = this.f17917a.mo16015j(i19, m20271J + m20269H + m20265D(abstractC4626b, true) + m20263B(abstractC4626b, true) + i23, m20267F(abstractC4626b, true));
                        mo15993d.measure(mo15994e, mo16015j);
                        m20281Z(i21, mo15994e, mo16015j, mo15993d);
                        i9 = mo15994e;
                    } else {
                        i7 = size;
                        i8 = mode;
                        int mo15994e2 = this.f17917a.mo15994e(i19, m20271J + m20269H + m20265D(abstractC4626b, false) + m20263B(abstractC4626b, false) + i23, m20267F(abstractC4626b, false));
                        int mo16015j2 = this.f17917a.mo16015j(i18, m20266E(abstractC4626b, false) + i22 + m20264C(abstractC4626b, false), m20268G);
                        mo15993d.measure(mo15994e2, mo16015j2);
                        m20281Z(i21, mo15994e2, mo16015j2, mo15993d);
                        i9 = mo16015j2;
                    }
                    this.f17917a.mo15995f(i21, mo15993d);
                    m20283i(mo15993d, i21);
                    i24 = View.combineMeasuredStates(i24, mo15993d.getMeasuredState());
                    int i28 = i23;
                    int i29 = i22;
                    C4627c c4627c3 = c4627c2;
                    int i30 = i21;
                    list2 = arrayList;
                    int i31 = i9;
                    if (m20276P(mo15993d, i8, i7, c4627c2.f17903e, m20264C(abstractC4626b, mo16016k) + m20274M(mo15993d, mo16016k) + m20266E(abstractC4626b, mo16016k), abstractC4626b, i30, i25, arrayList.size())) {
                        if (c4627c3.mo16088c() > 0) {
                            if (i30 > 0) {
                                i17 = i30 - 1;
                                c4627c = c4627c3;
                            } else {
                                c4627c = c4627c3;
                                i17 = 0;
                            }
                            m20282a(list2, c4627c, i17, i28);
                            i23 = c4627c.f17905g + i28;
                        } else {
                            i23 = i28;
                        }
                        if (!mo16016k) {
                            i10 = i2;
                            view = mo15993d;
                            i21 = i30;
                            if (abstractC4626b.mo16037a() == -1) {
                                AbstractC4625a abstractC4625a = this.f17917a;
                                view.measure(abstractC4625a.mo15994e(i10, abstractC4625a.getPaddingLeft() + this.f17917a.getPaddingRight() + abstractC4626b.mo16046j() + abstractC4626b.mo16051u() + i23, abstractC4626b.mo16037a()), i31);
                                m20283i(view, i21);
                            }
                            c4627c2 = new C4627c();
                            c4627c2.f17906h = 1;
                            i11 = i29;
                            c4627c2.f17903e = i11;
                            c4627c2.f17913o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        } else if (abstractC4626b.getHeight() == -1) {
                            AbstractC4625a abstractC4625a2 = this.f17917a;
                            i10 = i2;
                            i21 = i30;
                            view = mo15993d;
                            view.measure(i31, abstractC4625a2.mo16015j(i10, abstractC4625a2.getPaddingTop() + this.f17917a.getPaddingBottom() + abstractC4626b.mo16047m() + abstractC4626b.mo16045i() + i23, abstractC4626b.getHeight()));
                            m20283i(view, i21);
                            c4627c2 = new C4627c();
                            c4627c2.f17906h = 1;
                            i11 = i29;
                            c4627c2.f17903e = i11;
                            c4627c2.f17913o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        } else {
                            i10 = i2;
                            view = mo15993d;
                            i21 = i30;
                            c4627c2 = new C4627c();
                            c4627c2.f17906h = 1;
                            i11 = i29;
                            c4627c2.f17903e = i11;
                            c4627c2.f17913o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        }
                    } else {
                        i10 = i2;
                        view = mo15993d;
                        i21 = i30;
                        c4627c2 = c4627c3;
                        i11 = i29;
                        c4627c2.f17906h++;
                        i12 = i25 + 1;
                        i23 = i28;
                        i13 = i26;
                    }
                    c4627c2.f17915q |= abstractC4626b.mo16049o() != 0.0f;
                    c4627c2.f17916r |= abstractC4626b.mo16040e() != 0.0f;
                    int[] iArr = this.f17919c;
                    if (iArr != null) {
                        iArr[i21] = list2.size();
                    }
                    c4627c2.f17903e += m20274M(view, mo16016k) + m20266E(abstractC4626b, mo16016k) + m20264C(abstractC4626b, mo16016k);
                    c4627c2.f17908j += abstractC4626b.mo16049o();
                    c4627c2.f17909k += abstractC4626b.mo16040e();
                    this.f17917a.mo15990b(view, i21, i12, c4627c2);
                    int max = Math.max(i13, m20273L(view, mo16016k) + m20265D(abstractC4626b, mo16016k) + m20263B(abstractC4626b, mo16016k) + this.f17917a.mo16017l(view));
                    c4627c2.f17905g = Math.max(c4627c2.f17905g, max);
                    if (mo16016k) {
                        c4627c2.f17910l = this.f17917a.getFlexWrap() != 2 ? Math.max(c4627c2.f17910l, view.getBaseline() + abstractC4626b.mo16047m()) : Math.max(c4627c2.f17910l, (view.getMeasuredHeight() - view.getBaseline()) + abstractC4626b.mo16045i());
                    }
                    i14 = i27;
                    if (m20275N(i21, i14, c4627c2)) {
                        m20282a(list2, c4627c2, i21, i23);
                        i23 += c4627c2.f17905g;
                    }
                    i15 = i5;
                    if (i15 != -1 && list2.size() > 0) {
                        if (list2.get(list2.size() - 1).f17914p >= i15 && i21 >= i15 && !z2) {
                            i23 = -c4627c2.mo16086a();
                            i16 = i3;
                            z2 = true;
                            if (i23 <= i16 && z2) {
                                c4630b2 = c4630b;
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
        c4630b2.f17923b = i6;
    }

    /* renamed from: c */
    public void mo16097c(C4630b c4630b, int i, int i2) {
        mo16096b(c4630b, i, i2, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, -1, null);
    }

    /* renamed from: d */
    public void mo16098d(C4630b c4630b, int i, int i2, int i3, int i4, List<C4627c> list) {
        mo16096b(c4630b, i, i2, i3, i4, -1, list);
    }

    /* renamed from: e */
    public void mo16099e(C4630b c4630b, int i, int i2, int i3, int i4, List<C4627c> list) {
        mo16096b(c4630b, i, i2, i3, 0, i4, list);
    }

    /* renamed from: f */
    public void mo16100f(C4630b c4630b, int i, int i2) {
        mo16096b(c4630b, i2, i, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, -1, null);
    }

    /* renamed from: g */
    public void mo16101g(C4630b c4630b, int i, int i2, int i3, int i4, List<C4627c> list) {
        mo16096b(c4630b, i2, i, i3, i4, -1, list);
    }

    /* renamed from: h */
    public void mo16102h(C4630b c4630b, int i, int i2, int i3, int i4, List<C4627c> list) {
        mo16096b(c4630b, i2, i, i3, 0, i4, list);
    }

    /* renamed from: j */
    public void mo16103j(List<C4627c> list, int i) {
        int i2 = this.f17919c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.f17919c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f17920d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    /* renamed from: m */
    public int[] mo16104m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17917a.getFlexItemCount();
        return m20278U(flexItemCount, m20285l(flexItemCount), sparseIntArray);
    }

    /* renamed from: n */
    public int[] mo16105n(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17917a.getFlexItemCount();
        List<C4631c> m20285l = m20285l(flexItemCount);
        C4631c c4631c = new C4631c();
        if (view == null || !(layoutParams instanceof AbstractC4626b)) {
            c4631c.f17925b = 1;
        } else {
            c4631c.f17925b = ((AbstractC4626b) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= this.f17917a.getFlexItemCount()) {
            c4631c.f17924a = flexItemCount;
        } else {
            c4631c.f17924a = i;
            while (i < flexItemCount) {
                m20285l.get(i).f17924a++;
                i++;
            }
        }
        m20285l.add(c4631c);
        return m20278U(flexItemCount + 1, m20285l, sparseIntArray);
    }

    /* renamed from: o */
    public void mo16106o(int i, int i2, int i3) {
        int i4;
        int i5;
        ArrayList arrayList;
        int flexDirection = this.f17917a.getFlexDirection();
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
        List<C4627c> flexLinesInternal = this.f17917a.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.f17917a.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f17905g = i5 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f17917a.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i5 - sumOfCrossSize;
                    C4627c c4627c = new C4627c();
                    c4627c.f17905g = i7;
                    flexLinesInternal.add(0, c4627c);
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
                                C4627c c4627c2 = flexLinesInternal.get(i6);
                                float f2 = c4627c2.f17905g + size2;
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
                                c4627c2.f17905g = round;
                                i6++;
                            }
                            return;
                        } else if (sumOfCrossSize < i5) {
                            int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                            arrayList = new ArrayList();
                            C4627c c4627c3 = new C4627c();
                            c4627c3.f17905g = size4;
                            for (C4627c c4627c4 : flexLinesInternal) {
                                arrayList.add(c4627c3);
                                arrayList.add(c4627c4);
                                arrayList.add(c4627c3);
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
                                C4627c c4627c5 = new C4627c();
                                if (i6 == flexLinesInternal.size() - 2) {
                                    c4627c5.f17905g = Math.round(f3 + size5);
                                    f3 = 0.0f;
                                } else {
                                    c4627c5.f17905g = Math.round(size5);
                                }
                                int i8 = c4627c5.f17905g;
                                f3 += size5 - i8;
                                if (f3 > 1.0f) {
                                    c4627c5.f17905g = i8 + 1;
                                    f3 -= 1.0f;
                                } else if (f3 < -1.0f) {
                                    c4627c5.f17905g = i8 - 1;
                                    f3 += 1.0f;
                                }
                                arrayList.add(c4627c5);
                            }
                            i6++;
                        }
                    }
                    this.f17917a.setFlexLines(arrayList);
                    return;
                }
                this.f17917a.setFlexLines(m20284k(flexLinesInternal, i5, sumOfCrossSize));
            }
        }
    }

    /* renamed from: p */
    public void mo16107p(int i, int i2) {
        mo16108q(i, i2, 0);
    }

    /* renamed from: q */
    public void mo16108q(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        m20286r(this.f17917a.getFlexItemCount());
        if (i3 >= this.f17917a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f17917a.getFlexDirection();
        int flexDirection2 = this.f17917a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.f17917a.getLargestMainSize();
            if (mode != 1073741824 && largestMainSize <= size) {
                size = largestMainSize;
            }
            paddingLeft = this.f17917a.getPaddingLeft();
            paddingRight = this.f17917a.getPaddingRight();
        } else if (flexDirection2 != 2 && flexDirection2 != 3) {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f17917a.getLargestMainSize();
            }
            paddingLeft = this.f17917a.getPaddingTop();
            paddingRight = this.f17917a.getPaddingBottom();
        }
        int i4 = paddingLeft + paddingRight;
        int i5 = 0;
        int[] iArr = this.f17919c;
        if (iArr != null) {
            i5 = iArr[i3];
        }
        List<C4627c> flexLinesInternal = this.f17917a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i6 = i5; i6 < size2; i6++) {
            C4627c c4627c = flexLinesInternal.get(i6);
            int i7 = c4627c.f17903e;
            if (i7 < size && c4627c.f17915q) {
                m20288w(i, i2, c4627c, size, i4, false);
            } else if (i7 > size && c4627c.f17916r) {
                m20277T(i, i2, c4627c, size, i4, false);
            }
        }
    }

    /* renamed from: s */
    public void mo16109s(int i) {
        int[] iArr = this.f17919c;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17919c = new int[i];
        } else if (iArr.length >= i) {
        } else {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17919c = Arrays.copyOf(iArr, i);
        }
    }

    /* renamed from: t */
    public void mo16110t(int i) {
        long[] jArr = this.f17920d;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17920d = new long[i];
        } else if (jArr.length >= i) {
        } else {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17920d = Arrays.copyOf(jArr, i);
        }
    }

    /* renamed from: u */
    public void mo16111u(int i) {
        long[] jArr = this.f17921e;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17921e = new long[i];
        } else if (jArr.length >= i) {
        } else {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17921e = Arrays.copyOf(jArr, i);
        }
    }

    /* renamed from: x */
    public int mo16112x(long j) {
        return (int) (j >> 32);
    }

    /* renamed from: y */
    public int mo16113y(long j) {
        return (int) j;
    }
}
