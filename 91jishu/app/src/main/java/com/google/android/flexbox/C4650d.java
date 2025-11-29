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
import p006b.p028g.p038l.C1135h;

/* renamed from: com.google.android.flexbox.d */
/* loaded from: classes.dex */
public class C4650d {

    /* renamed from: a */
    private final AbstractC4647a f17930a;

    /* renamed from: b */
    private boolean[] f17931b;

    /* renamed from: c */
    int[] f17932c;

    /* renamed from: d */
    long[] f17933d;

    /* renamed from: e */
    private long[] f17934e;

    /* renamed from: com.google.android.flexbox.d$b */
    /* loaded from: classes.dex */
    public static class C4652b {

        /* renamed from: a */
        List<C4649c> f17935a;

        /* renamed from: b */
        int f17936b;

        /* renamed from: a */
        public void m10530a() {
            this.f17935a = null;
            this.f17936b = 0;
        }
    }

    /* renamed from: com.google.android.flexbox.d$c */
    /* loaded from: classes.dex */
    public static class C4653c implements Comparable<C4653c> {

        /* renamed from: a */
        int f17937a;

        /* renamed from: b */
        int f17938b;

        private C4653c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C4653c c4653c) {
            int i = this.f17938b;
            int i2 = c4653c.f17938b;
            return i != i2 ? i - i2 : this.f17937a - c4653c.f17937a;
        }

        public String toString() {
            return "Order{order=" + this.f17938b + ", index=" + this.f17937a + '}';
        }
    }

    public C4650d(AbstractC4647a abstractC4647a) {
        this.f17930a = abstractC4647a;
    }

    /* renamed from: A */
    private int m10582A(int i, AbstractC4648b abstractC4648b, int i2) {
        int mo10598g;
        AbstractC4647a abstractC4647a = this.f17930a;
        int mo10609e = abstractC4647a.mo10609e(i, abstractC4647a.getPaddingLeft() + this.f17930a.getPaddingRight() + abstractC4648b.mo10595j() + abstractC4648b.mo10590u() + i2, abstractC4648b.mo10601a());
        int size = View.MeasureSpec.getSize(mo10609e);
        if (size > abstractC4648b.mo10602B()) {
            mo10598g = abstractC4648b.mo10602B();
        } else if (size >= abstractC4648b.mo10598g()) {
            return mo10609e;
        } else {
            mo10598g = abstractC4648b.mo10598g();
        }
        return View.MeasureSpec.makeMeasureSpec(mo10598g, View.MeasureSpec.getMode(mo10609e));
    }

    /* renamed from: B */
    private int m10581B(AbstractC4648b abstractC4648b, boolean z) {
        return z ? abstractC4648b.mo10596i() : abstractC4648b.mo10590u();
    }

    /* renamed from: C */
    private int m10580C(AbstractC4648b abstractC4648b, boolean z) {
        return z ? abstractC4648b.mo10590u() : abstractC4648b.mo10596i();
    }

    /* renamed from: D */
    private int m10579D(AbstractC4648b abstractC4648b, boolean z) {
        return z ? abstractC4648b.mo10594m() : abstractC4648b.mo10595j();
    }

    /* renamed from: E */
    private int m10578E(AbstractC4648b abstractC4648b, boolean z) {
        return z ? abstractC4648b.mo10595j() : abstractC4648b.mo10594m();
    }

    /* renamed from: F */
    private int m10577F(AbstractC4648b abstractC4648b, boolean z) {
        return z ? abstractC4648b.getHeight() : abstractC4648b.mo10601a();
    }

    /* renamed from: G */
    private int m10576G(AbstractC4648b abstractC4648b, boolean z) {
        return z ? abstractC4648b.mo10601a() : abstractC4648b.getHeight();
    }

    /* renamed from: H */
    private int m10575H(boolean z) {
        return z ? this.f17930a.getPaddingBottom() : this.f17930a.getPaddingEnd();
    }

    /* renamed from: I */
    private int m10574I(boolean z) {
        return z ? this.f17930a.getPaddingEnd() : this.f17930a.getPaddingBottom();
    }

    /* renamed from: J */
    private int m10573J(boolean z) {
        return z ? this.f17930a.getPaddingTop() : this.f17930a.getPaddingStart();
    }

    /* renamed from: K */
    private int m10572K(boolean z) {
        return z ? this.f17930a.getPaddingStart() : this.f17930a.getPaddingTop();
    }

    /* renamed from: L */
    private int m10571L(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: M */
    private int m10570M(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: N */
    private boolean m10569N(int i, int i2, C4649c c4649c) {
        return i == i2 - 1 && c4649c.m10584c() != 0;
    }

    /* renamed from: P */
    private boolean m10567P(View view, int i, int i2, int i3, int i4, AbstractC4648b abstractC4648b, int i5, int i6, int i7) {
        if (this.f17930a.getFlexWrap() == 0) {
            return false;
        }
        if (abstractC4648b.mo10588x()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f17930a.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int mo10606i = this.f17930a.mo10606i(view, i5, i6);
        if (mo10606i > 0) {
            i4 += mo10606i;
        }
        return i2 < i3 + i4;
    }

    /* renamed from: T */
    private void m10563T(int i, int i2, C4649c c4649c, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = c4649c.f17916e;
        float f = c4649c.f17922k;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i8) {
            return;
        }
        float f3 = (i8 - i3) / f;
        c4649c.f17916e = i4 + c4649c.f17917f;
        if (!z) {
            c4649c.f17918g = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < c4649c.f17919h) {
            int i11 = c4649c.f17926o + i9;
            View mo10610d = this.f17930a.mo10610d(i11);
            if (mo10610d == null || mo10610d.getVisibility() == 8) {
                i5 = i8;
                i6 = i9;
            } else {
                AbstractC4648b abstractC4648b = (AbstractC4648b) mo10610d.getLayoutParams();
                int flexDirection = this.f17930a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i5 = i8;
                    int i12 = i9;
                    int measuredWidth = mo10610d.getMeasuredWidth();
                    long[] jArr = this.f17934e;
                    if (jArr != null) {
                        measuredWidth = m10532y(jArr[i11]);
                    }
                    int measuredHeight = mo10610d.getMeasuredHeight();
                    long[] jArr2 = this.f17934e;
                    if (jArr2 != null) {
                        measuredHeight = m10533x(jArr2[i11]);
                    }
                    if (this.f17931b[i11] || abstractC4648b.mo10599e() <= 0.0f) {
                        i6 = i12;
                    } else {
                        float mo10599e = measuredWidth - (abstractC4648b.mo10599e() * f3);
                        i6 = i12;
                        if (i6 == c4649c.f17919h - 1) {
                            mo10599e += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(mo10599e);
                        if (round < abstractC4648b.mo10598g()) {
                            round = abstractC4648b.mo10598g();
                            this.f17931b[i11] = true;
                            c4649c.f17922k -= abstractC4648b.mo10599e();
                            z2 = true;
                        } else {
                            f4 += mo10599e - round;
                            double d = f4;
                            if (d > 1.0d) {
                                round++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f4 += 1.0f;
                            }
                        }
                        int m10531z = m10531z(i2, abstractC4648b, c4649c.f17924m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        mo10610d.measure(makeMeasureSpec, m10531z);
                        int measuredWidth2 = mo10610d.getMeasuredWidth();
                        int measuredHeight2 = mo10610d.getMeasuredHeight();
                        m10557Z(i11, makeMeasureSpec, m10531z, mo10610d);
                        this.f17930a.mo10608f(i11, mo10610d);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i10, measuredHeight + abstractC4648b.mo10594m() + abstractC4648b.mo10596i() + this.f17930a.mo10603l(mo10610d));
                    c4649c.f17916e += measuredWidth + abstractC4648b.mo10595j() + abstractC4648b.mo10590u();
                    i7 = max;
                } else {
                    int measuredHeight3 = mo10610d.getMeasuredHeight();
                    long[] jArr3 = this.f17934e;
                    if (jArr3 != null) {
                        measuredHeight3 = m10533x(jArr3[i11]);
                    }
                    int measuredWidth3 = mo10610d.getMeasuredWidth();
                    long[] jArr4 = this.f17934e;
                    if (jArr4 != null) {
                        measuredWidth3 = m10532y(jArr4[i11]);
                    }
                    if (this.f17931b[i11] || abstractC4648b.mo10599e() <= f2) {
                        i5 = i8;
                        i6 = i9;
                    } else {
                        float mo10599e2 = measuredHeight3 - (abstractC4648b.mo10599e() * f3);
                        if (i9 == c4649c.f17919h - 1) {
                            mo10599e2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(mo10599e2);
                        if (round2 < abstractC4648b.mo10589w()) {
                            round2 = abstractC4648b.mo10589w();
                            this.f17931b[i11] = true;
                            c4649c.f17922k -= abstractC4648b.mo10599e();
                            i5 = i8;
                            i6 = i9;
                            z2 = true;
                        } else {
                            f4 += mo10599e2 - round2;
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
                        int m10582A = m10582A(i, abstractC4648b, c4649c.f17924m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        mo10610d.measure(m10582A, makeMeasureSpec2);
                        measuredWidth3 = mo10610d.getMeasuredWidth();
                        int measuredHeight4 = mo10610d.getMeasuredHeight();
                        m10557Z(i11, m10582A, makeMeasureSpec2, mo10610d);
                        this.f17930a.mo10608f(i11, mo10610d);
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i10, measuredWidth3 + abstractC4648b.mo10595j() + abstractC4648b.mo10590u() + this.f17930a.mo10603l(mo10610d));
                    c4649c.f17916e += measuredHeight3 + abstractC4648b.mo10594m() + abstractC4648b.mo10596i();
                }
                c4649c.f17918g = Math.max(c4649c.f17918g, i7);
                i10 = i7;
            }
            i9 = i6 + 1;
            i8 = i5;
            f2 = 0.0f;
        }
        int i13 = i8;
        if (!z2 || i13 == c4649c.f17916e) {
            return;
        }
        m10563T(i, i2, c4649c, i3, i4, true);
    }

    /* renamed from: U */
    private int[] m10562U(int i, List<C4653c> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (C4653c c4653c : list) {
            int i3 = c4653c.f17937a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c4653c.f17938b);
            i2++;
        }
        return iArr;
    }

    /* renamed from: V */
    private void m10561V(View view, int i, int i2) {
        AbstractC4648b abstractC4648b = (AbstractC4648b) view.getLayoutParams();
        int min = Math.min(Math.max(((i - abstractC4648b.mo10595j()) - abstractC4648b.mo10590u()) - this.f17930a.mo10603l(view), abstractC4648b.mo10598g()), abstractC4648b.mo10602B());
        long[] jArr = this.f17934e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m10533x(jArr[i2]) : view.getMeasuredHeight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        m10557Z(i2, makeMeasureSpec2, makeMeasureSpec, view);
        this.f17930a.mo10608f(i2, view);
    }

    /* renamed from: W */
    private void m10560W(View view, int i, int i2) {
        AbstractC4648b abstractC4648b = (AbstractC4648b) view.getLayoutParams();
        int min = Math.min(Math.max(((i - abstractC4648b.mo10594m()) - abstractC4648b.mo10596i()) - this.f17930a.mo10603l(view), abstractC4648b.mo10589w()), abstractC4648b.mo10587y());
        long[] jArr = this.f17934e;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m10532y(jArr[i2]) : view.getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        m10557Z(i2, makeMeasureSpec, makeMeasureSpec2, view);
        this.f17930a.mo10608f(i2, view);
    }

    /* renamed from: Z */
    private void m10557Z(int i, int i2, int i3, View view) {
        long[] jArr = this.f17933d;
        if (jArr != null) {
            jArr[i] = m10564S(i2, i3);
        }
        long[] jArr2 = this.f17934e;
        if (jArr2 != null) {
            jArr2[i] = m10564S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    private void m10556a(List<C4649c> list, C4649c c4649c, int i, int i2) {
        c4649c.f17924m = i2;
        this.f17930a.mo10611c(c4649c);
        c4649c.f17927p = i;
        list.add(c4649c);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10548i(View view, int i) {
        boolean z;
        AbstractC4648b abstractC4648b = (AbstractC4648b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < abstractC4648b.mo10598g()) {
            measuredWidth = abstractC4648b.mo10598g();
        } else if (measuredWidth <= abstractC4648b.mo10602B()) {
            z = false;
            if (measuredHeight >= abstractC4648b.mo10589w()) {
                measuredHeight = abstractC4648b.mo10589w();
            } else if (measuredHeight > abstractC4648b.mo10587y()) {
                measuredHeight = abstractC4648b.mo10587y();
            } else {
                z2 = z;
            }
            if (z2) {
                return;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            m10557Z(i, makeMeasureSpec, makeMeasureSpec2, view);
            this.f17930a.mo10608f(i, view);
            return;
        } else {
            measuredWidth = abstractC4648b.mo10602B();
        }
        z = true;
        if (measuredHeight >= abstractC4648b.mo10589w()) {
        }
        if (z2) {
        }
    }

    /* renamed from: k */
    private List<C4649c> m10546k(List<C4649c> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        C4649c c4649c = new C4649c();
        c4649c.f17918g = (i - i2) / 2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 0) {
                arrayList.add(c4649c);
            }
            arrayList.add(list.get(i3));
            if (i3 == list.size() - 1) {
                arrayList.add(c4649c);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    private List<C4653c> m10545l(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            C4653c c4653c = new C4653c();
            c4653c.f17938b = ((AbstractC4648b) this.f17930a.mo10607h(i2).getLayoutParams()).getOrder();
            c4653c.f17937a = i2;
            arrayList.add(c4653c);
        }
        return arrayList;
    }

    /* renamed from: r */
    private void m10539r(int i) {
        boolean[] zArr = this.f17931b;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17931b = new boolean[i];
        } else if (zArr.length >= i) {
            Arrays.fill(zArr, false);
        } else {
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17931b = new boolean[i];
        }
    }

    /* renamed from: v */
    private void m10535v(CompoundButton compoundButton) {
        AbstractC4648b abstractC4648b = (AbstractC4648b) compoundButton.getLayoutParams();
        int mo10598g = abstractC4648b.mo10598g();
        int mo10589w = abstractC4648b.mo10589w();
        Drawable m24455a = C0501c.m24455a(compoundButton);
        int i = 0;
        int minimumWidth = m24455a == null ? 0 : m24455a.getMinimumWidth();
        if (m24455a != null) {
            i = m24455a.getMinimumHeight();
        }
        if (mo10598g == -1) {
            mo10598g = minimumWidth;
        }
        abstractC4648b.mo10597h(mo10598g);
        if (mo10589w == -1) {
            mo10589w = i;
        }
        abstractC4648b.mo10593n(mo10589w);
    }

    /* renamed from: w */
    private void m10534w(int i, int i2, C4649c c4649c, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        double d2;
        float f = c4649c.f17921j;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = c4649c.f17916e)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        c4649c.f17916e = i4 + c4649c.f17917f;
        if (!z) {
            c4649c.f17918g = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < c4649c.f17919h) {
            int i11 = c4649c.f17926o + i9;
            View mo10610d = this.f17930a.mo10610d(i11);
            if (mo10610d == null || mo10610d.getVisibility() == 8) {
                i6 = i5;
            } else {
                AbstractC4648b abstractC4648b = (AbstractC4648b) mo10610d.getLayoutParams();
                int flexDirection = this.f17930a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i12 = i5;
                    int measuredWidth = mo10610d.getMeasuredWidth();
                    long[] jArr = this.f17934e;
                    if (jArr != null) {
                        measuredWidth = m10532y(jArr[i11]);
                    }
                    int measuredHeight = mo10610d.getMeasuredHeight();
                    long[] jArr2 = this.f17934e;
                    i6 = i12;
                    if (jArr2 != null) {
                        measuredHeight = m10533x(jArr2[i11]);
                    }
                    if (!this.f17931b[i11] && abstractC4648b.mo10592o() > 0.0f) {
                        float mo10592o = measuredWidth + (abstractC4648b.mo10592o() * f3);
                        if (i9 == c4649c.f17919h - 1) {
                            mo10592o += f4;
                            f4 = 0.0f;
                        }
                        int round = Math.round(mo10592o);
                        if (round > abstractC4648b.mo10602B()) {
                            round = abstractC4648b.mo10602B();
                            this.f17931b[i11] = true;
                            c4649c.f17921j -= abstractC4648b.mo10592o();
                            z2 = true;
                        } else {
                            f4 += mo10592o - round;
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
                        int m10531z = m10531z(i2, abstractC4648b, c4649c.f17924m);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        mo10610d.measure(makeMeasureSpec, m10531z);
                        int measuredWidth2 = mo10610d.getMeasuredWidth();
                        int measuredHeight2 = mo10610d.getMeasuredHeight();
                        m10557Z(i11, makeMeasureSpec, m10531z, mo10610d);
                        this.f17930a.mo10608f(i11, mo10610d);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i10, measuredHeight + abstractC4648b.mo10594m() + abstractC4648b.mo10596i() + this.f17930a.mo10603l(mo10610d));
                    c4649c.f17916e += measuredWidth + abstractC4648b.mo10595j() + abstractC4648b.mo10590u();
                    i7 = max;
                } else {
                    int measuredHeight3 = mo10610d.getMeasuredHeight();
                    long[] jArr3 = this.f17934e;
                    if (jArr3 != null) {
                        measuredHeight3 = m10533x(jArr3[i11]);
                    }
                    int measuredWidth3 = mo10610d.getMeasuredWidth();
                    long[] jArr4 = this.f17934e;
                    if (jArr4 != null) {
                        measuredWidth3 = m10532y(jArr4[i11]);
                    }
                    if (this.f17931b[i11] || abstractC4648b.mo10592o() <= f2) {
                        i8 = i5;
                    } else {
                        float mo10592o2 = measuredHeight3 + (abstractC4648b.mo10592o() * f3);
                        if (i9 == c4649c.f17919h - 1) {
                            mo10592o2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(mo10592o2);
                        if (round2 > abstractC4648b.mo10587y()) {
                            round2 = abstractC4648b.mo10587y();
                            this.f17931b[i11] = true;
                            c4649c.f17921j -= abstractC4648b.mo10592o();
                            i8 = i5;
                            z2 = true;
                        } else {
                            f4 += mo10592o2 - round2;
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
                        int m10582A = m10582A(i, abstractC4648b, c4649c.f17924m);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        mo10610d.measure(m10582A, makeMeasureSpec2);
                        measuredWidth3 = mo10610d.getMeasuredWidth();
                        int measuredHeight4 = mo10610d.getMeasuredHeight();
                        m10557Z(i11, m10582A, makeMeasureSpec2, mo10610d);
                        this.f17930a.mo10608f(i11, mo10610d);
                        measuredHeight3 = measuredHeight4;
                    }
                    i7 = Math.max(i10, measuredWidth3 + abstractC4648b.mo10595j() + abstractC4648b.mo10590u() + this.f17930a.mo10603l(mo10610d));
                    c4649c.f17916e += measuredHeight3 + abstractC4648b.mo10594m() + abstractC4648b.mo10596i();
                    i6 = i8;
                }
                c4649c.f17918g = Math.max(c4649c.f17918g, i7);
                i10 = i7;
            }
            i9++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i13 = i5;
        if (!z2 || i13 == c4649c.f17916e) {
            return;
        }
        m10534w(i, i2, c4649c, i3, i4, true);
    }

    /* renamed from: z */
    private int m10531z(int i, AbstractC4648b abstractC4648b, int i2) {
        int mo10589w;
        AbstractC4647a abstractC4647a = this.f17930a;
        int mo10605j = abstractC4647a.mo10605j(i, abstractC4647a.getPaddingTop() + this.f17930a.getPaddingBottom() + abstractC4648b.mo10594m() + abstractC4648b.mo10596i() + i2, abstractC4648b.getHeight());
        int size = View.MeasureSpec.getSize(mo10605j);
        if (size > abstractC4648b.mo10587y()) {
            mo10589w = abstractC4648b.mo10587y();
        } else if (size >= abstractC4648b.mo10589w()) {
            return mo10605j;
        } else {
            mo10589w = abstractC4648b.mo10589w();
        }
        return View.MeasureSpec.makeMeasureSpec(mo10589w, View.MeasureSpec.getMode(mo10605j));
    }

    /* renamed from: O */
    public boolean m10568O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17930a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View mo10607h = this.f17930a.mo10607h(i);
            if (mo10607h != null && ((AbstractC4648b) mo10607h.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Q */
    public void m10566Q(View view, C4649c c4649c, int i, int i2, int i3, int i4) {
        int mo10596i;
        int mo10596i2;
        int mo10594m;
        int i5;
        AbstractC4648b abstractC4648b = (AbstractC4648b) view.getLayoutParams();
        int alignItems = this.f17930a.getAlignItems();
        if (abstractC4648b.mo10600d() != -1) {
            alignItems = abstractC4648b.mo10600d();
        }
        int i6 = c4649c.f17918g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f17930a.getFlexWrap() != 2) {
                    int i7 = i2 + i6;
                    view.layout(i, (i7 - view.getMeasuredHeight()) - abstractC4648b.mo10596i(), i3, i7 - abstractC4648b.mo10596i());
                    return;
                }
                mo10596i = (i2 - i6) + view.getMeasuredHeight() + abstractC4648b.mo10594m();
                i4 = (i4 - i6) + view.getMeasuredHeight();
                mo10594m = abstractC4648b.mo10594m();
                i5 = i4 + mo10594m;
                view.layout(i, mo10596i, i3, i5);
            } else if (alignItems == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + abstractC4648b.mo10594m()) - abstractC4648b.mo10596i()) / 2;
                int i8 = this.f17930a.getFlexWrap() != 2 ? i2 + measuredHeight : i2 - measuredHeight;
                view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                return;
            } else if (alignItems == 3) {
                int flexWrap = this.f17930a.getFlexWrap();
                int i9 = c4649c.f17923l;
                if (flexWrap != 2) {
                    mo10594m = Math.max(i9 - view.getBaseline(), abstractC4648b.mo10594m());
                    mo10596i = i2 + mo10594m;
                    i5 = i4 + mo10594m;
                    view.layout(i, mo10596i, i3, i5);
                }
                mo10596i2 = Math.max((i9 - view.getMeasuredHeight()) + view.getBaseline(), abstractC4648b.mo10596i());
                mo10596i = i2 - mo10596i2;
                i5 = i4 - mo10596i2;
                view.layout(i, mo10596i, i3, i5);
            } else if (alignItems != 4) {
                return;
            }
        }
        if (this.f17930a.getFlexWrap() != 2) {
            mo10596i = i2 + abstractC4648b.mo10594m();
            mo10594m = abstractC4648b.mo10594m();
            i5 = i4 + mo10594m;
            view.layout(i, mo10596i, i3, i5);
        }
        mo10596i = i2 - abstractC4648b.mo10596i();
        mo10596i2 = abstractC4648b.mo10596i();
        i5 = i4 - mo10596i2;
        view.layout(i, mo10596i, i3, i5);
    }

    /* renamed from: R */
    public void m10565R(View view, C4649c c4649c, boolean z, int i, int i2, int i3, int i4) {
        int mo10590u;
        int mo10595j;
        int i5;
        AbstractC4648b abstractC4648b = (AbstractC4648b) view.getLayoutParams();
        int alignItems = this.f17930a.getAlignItems();
        if (abstractC4648b.mo10600d() != -1) {
            alignItems = abstractC4648b.mo10600d();
        }
        int i6 = c4649c.f17918g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    mo10590u = ((i + i6) - view.getMeasuredWidth()) - abstractC4648b.mo10590u();
                    i3 = (i3 + i6) - view.getMeasuredWidth();
                    mo10595j = abstractC4648b.mo10590u();
                    i5 = i3 - mo10595j;
                    view.layout(mo10590u, i2, i5, i4);
                }
                mo10590u = (i - i6) + view.getMeasuredWidth() + abstractC4648b.mo10595j();
                i3 = (i3 - i6) + view.getMeasuredWidth();
                mo10595j = abstractC4648b.mo10595j();
                i5 = i3 + mo10595j;
                view.layout(mo10590u, i2, i5, i4);
            } else if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                mo10595j = (((i6 - view.getMeasuredWidth()) + C1135h.m21651b(marginLayoutParams)) - C1135h.m21652a(marginLayoutParams)) / 2;
                if (!z) {
                    mo10590u = i + mo10595j;
                    i5 = i3 + mo10595j;
                    view.layout(mo10590u, i2, i5, i4);
                }
                mo10590u = i - mo10595j;
                i5 = i3 - mo10595j;
                view.layout(mo10590u, i2, i5, i4);
            } else if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            mo10590u = i + abstractC4648b.mo10595j();
            mo10595j = abstractC4648b.mo10595j();
            i5 = i3 + mo10595j;
            view.layout(mo10590u, i2, i5, i4);
        }
        mo10590u = i - abstractC4648b.mo10590u();
        mo10595j = abstractC4648b.mo10590u();
        i5 = i3 - mo10595j;
        view.layout(mo10590u, i2, i5, i4);
    }

    /* renamed from: S */
    long m10564S(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    /* renamed from: X */
    public void m10559X() {
        m10558Y(0);
    }

    /* renamed from: Y */
    public void m10558Y(int i) {
        View mo10610d;
        if (i >= this.f17930a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f17930a.getFlexDirection();
        if (this.f17930a.getAlignItems() != 4) {
            for (C4649c c4649c : this.f17930a.getFlexLinesInternal()) {
                for (Integer num : c4649c.f17925n) {
                    View mo10610d2 = this.f17930a.mo10610d(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m10560W(mo10610d2, c4649c.f17918g, num.intValue());
                    } else if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                    } else {
                        m10561V(mo10610d2, c4649c.f17918g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f17932c;
        List<C4649c> flexLinesInternal = this.f17930a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            C4649c c4649c2 = flexLinesInternal.get(i2);
            int i3 = c4649c2.f17919h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = c4649c2.f17926o + i4;
                if (i4 < this.f17930a.getFlexItemCount() && (mo10610d = this.f17930a.mo10610d(i5)) != null && mo10610d.getVisibility() != 8) {
                    AbstractC4648b abstractC4648b = (AbstractC4648b) mo10610d.getLayoutParams();
                    if (abstractC4648b.mo10600d() == -1 || abstractC4648b.mo10600d() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m10560W(mo10610d, c4649c2.f17918g, i5);
                        } else if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        } else {
                            m10561V(mo10610d, c4649c2.f17918g, i5);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        if (m10569N(r6, r1, r3) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
        m10556a(r7, r3, r6, r0);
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
        if (m10569N(r6, r1, r3) != false) goto L13;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10555b(C4652b c4652b, int i, int i2, int i3, int i4, int i5, List<C4649c> list) {
        int i6;
        C4652b c4652b2;
        int i7;
        int i8;
        int i9;
        List<C4649c> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        C4649c c4649c;
        int i17;
        int i18 = i;
        int i19 = i2;
        int i20 = i5;
        boolean mo10604k = this.f17930a.mo10604k();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = list == null ? new ArrayList() : list;
        c4652b.f17935a = arrayList;
        boolean z = i20 == -1;
        int m10572K = m10572K(mo10604k);
        int m10574I = m10574I(mo10604k);
        int m10573J = m10573J(mo10604k);
        int m10575H = m10575H(mo10604k);
        C4649c c4649c2 = new C4649c();
        int i21 = i4;
        c4649c2.f17926o = i21;
        int i22 = m10574I + m10572K;
        c4649c2.f17916e = i22;
        int flexItemCount = this.f17930a.getFlexItemCount();
        boolean z2 = z;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = Integer.MIN_VALUE;
        while (true) {
            if (i21 >= flexItemCount) {
                i6 = i24;
                c4652b2 = c4652b;
                break;
            }
            View mo10610d = this.f17930a.mo10610d(i21);
            if (mo10610d != null) {
                if (mo10610d.getVisibility() == 8) {
                    c4649c2.f17920i++;
                    c4649c2.f17919h++;
                } else {
                    if (mo10610d instanceof CompoundButton) {
                        m10535v((CompoundButton) mo10610d);
                    }
                    AbstractC4648b abstractC4648b = (AbstractC4648b) mo10610d.getLayoutParams();
                    int i27 = flexItemCount;
                    if (abstractC4648b.mo10600d() == 4) {
                        c4649c2.f17925n.add(Integer.valueOf(i21));
                    }
                    int m10576G = m10576G(abstractC4648b, mo10604k);
                    if (abstractC4648b.mo10591r() != -1.0f && mode == 1073741824) {
                        m10576G = Math.round(size * abstractC4648b.mo10591r());
                    }
                    if (mo10604k) {
                        int mo10609e = this.f17930a.mo10609e(i18, i22 + m10578E(abstractC4648b, true) + m10580C(abstractC4648b, true), m10576G);
                        i7 = size;
                        i8 = mode;
                        int mo10605j = this.f17930a.mo10605j(i19, m10573J + m10575H + m10579D(abstractC4648b, true) + m10581B(abstractC4648b, true) + i23, m10577F(abstractC4648b, true));
                        mo10610d.measure(mo10609e, mo10605j);
                        m10557Z(i21, mo10609e, mo10605j, mo10610d);
                        i9 = mo10609e;
                    } else {
                        i7 = size;
                        i8 = mode;
                        int mo10609e2 = this.f17930a.mo10609e(i19, m10573J + m10575H + m10579D(abstractC4648b, false) + m10581B(abstractC4648b, false) + i23, m10577F(abstractC4648b, false));
                        int mo10605j2 = this.f17930a.mo10605j(i18, m10578E(abstractC4648b, false) + i22 + m10580C(abstractC4648b, false), m10576G);
                        mo10610d.measure(mo10609e2, mo10605j2);
                        m10557Z(i21, mo10609e2, mo10605j2, mo10610d);
                        i9 = mo10605j2;
                    }
                    this.f17930a.mo10608f(i21, mo10610d);
                    m10548i(mo10610d, i21);
                    i24 = View.combineMeasuredStates(i24, mo10610d.getMeasuredState());
                    int i28 = i23;
                    int i29 = i22;
                    C4649c c4649c3 = c4649c2;
                    int i30 = i21;
                    list2 = arrayList;
                    int i31 = i9;
                    if (m10567P(mo10610d, i8, i7, c4649c2.f17916e, m10580C(abstractC4648b, mo10604k) + m10570M(mo10610d, mo10604k) + m10578E(abstractC4648b, mo10604k), abstractC4648b, i30, i25, arrayList.size())) {
                        if (c4649c3.m10584c() > 0) {
                            if (i30 > 0) {
                                i17 = i30 - 1;
                                c4649c = c4649c3;
                            } else {
                                c4649c = c4649c3;
                                i17 = 0;
                            }
                            m10556a(list2, c4649c, i17, i28);
                            i23 = c4649c.f17918g + i28;
                        } else {
                            i23 = i28;
                        }
                        if (!mo10604k) {
                            i10 = i2;
                            view = mo10610d;
                            i21 = i30;
                            if (abstractC4648b.mo10601a() == -1) {
                                AbstractC4647a abstractC4647a = this.f17930a;
                                view.measure(abstractC4647a.mo10609e(i10, abstractC4647a.getPaddingLeft() + this.f17930a.getPaddingRight() + abstractC4648b.mo10595j() + abstractC4648b.mo10590u() + i23, abstractC4648b.mo10601a()), i31);
                                m10548i(view, i21);
                            }
                            c4649c2 = new C4649c();
                            c4649c2.f17919h = 1;
                            i11 = i29;
                            c4649c2.f17916e = i11;
                            c4649c2.f17926o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        } else if (abstractC4648b.getHeight() == -1) {
                            AbstractC4647a abstractC4647a2 = this.f17930a;
                            i10 = i2;
                            i21 = i30;
                            view = mo10610d;
                            view.measure(i31, abstractC4647a2.mo10605j(i10, abstractC4647a2.getPaddingTop() + this.f17930a.getPaddingBottom() + abstractC4648b.mo10594m() + abstractC4648b.mo10596i() + i23, abstractC4648b.getHeight()));
                            m10548i(view, i21);
                            c4649c2 = new C4649c();
                            c4649c2.f17919h = 1;
                            i11 = i29;
                            c4649c2.f17916e = i11;
                            c4649c2.f17926o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        } else {
                            i10 = i2;
                            view = mo10610d;
                            i21 = i30;
                            c4649c2 = new C4649c();
                            c4649c2.f17919h = 1;
                            i11 = i29;
                            c4649c2.f17916e = i11;
                            c4649c2.f17926o = i21;
                            i12 = 0;
                            i13 = Integer.MIN_VALUE;
                        }
                    } else {
                        i10 = i2;
                        view = mo10610d;
                        i21 = i30;
                        c4649c2 = c4649c3;
                        i11 = i29;
                        c4649c2.f17919h++;
                        i12 = i25 + 1;
                        i23 = i28;
                        i13 = i26;
                    }
                    c4649c2.f17928q |= abstractC4648b.mo10592o() != 0.0f;
                    c4649c2.f17929r |= abstractC4648b.mo10599e() != 0.0f;
                    int[] iArr = this.f17932c;
                    if (iArr != null) {
                        iArr[i21] = list2.size();
                    }
                    c4649c2.f17916e += m10570M(view, mo10604k) + m10578E(abstractC4648b, mo10604k) + m10580C(abstractC4648b, mo10604k);
                    c4649c2.f17921j += abstractC4648b.mo10592o();
                    c4649c2.f17922k += abstractC4648b.mo10599e();
                    this.f17930a.mo10612b(view, i21, i12, c4649c2);
                    int max = Math.max(i13, m10571L(view, mo10604k) + m10579D(abstractC4648b, mo10604k) + m10581B(abstractC4648b, mo10604k) + this.f17930a.mo10603l(view));
                    c4649c2.f17918g = Math.max(c4649c2.f17918g, max);
                    if (mo10604k) {
                        c4649c2.f17923l = this.f17930a.getFlexWrap() != 2 ? Math.max(c4649c2.f17923l, view.getBaseline() + abstractC4648b.mo10594m()) : Math.max(c4649c2.f17923l, (view.getMeasuredHeight() - view.getBaseline()) + abstractC4648b.mo10596i());
                    }
                    i14 = i27;
                    if (m10569N(i21, i14, c4649c2)) {
                        m10556a(list2, c4649c2, i21, i23);
                        i23 += c4649c2.f17918g;
                    }
                    i15 = i5;
                    if (i15 != -1 && list2.size() > 0) {
                        if (list2.get(list2.size() - 1).f17927p >= i15 && i21 >= i15 && !z2) {
                            i23 = -c4649c2.m10586a();
                            i16 = i3;
                            z2 = true;
                            if (i23 <= i16 && z2) {
                                c4652b2 = c4652b;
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
        c4652b2.f17936b = i6;
    }

    /* renamed from: c */
    public void m10554c(C4652b c4652b, int i, int i2) {
        m10555b(c4652b, i, i2, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, -1, null);
    }

    /* renamed from: d */
    public void m10553d(C4652b c4652b, int i, int i2, int i3, int i4, List<C4649c> list) {
        m10555b(c4652b, i, i2, i3, i4, -1, list);
    }

    /* renamed from: e */
    public void m10552e(C4652b c4652b, int i, int i2, int i3, int i4, List<C4649c> list) {
        m10555b(c4652b, i, i2, i3, 0, i4, list);
    }

    /* renamed from: f */
    public void m10551f(C4652b c4652b, int i, int i2) {
        m10555b(c4652b, i2, i, SubsamplingScaleImageView.TILE_SIZE_AUTO, 0, -1, null);
    }

    /* renamed from: g */
    public void m10550g(C4652b c4652b, int i, int i2, int i3, int i4, List<C4649c> list) {
        m10555b(c4652b, i2, i, i3, i4, -1, list);
    }

    /* renamed from: h */
    public void m10549h(C4652b c4652b, int i, int i2, int i3, int i4, List<C4649c> list) {
        m10555b(c4652b, i2, i, i3, 0, i4, list);
    }

    /* renamed from: j */
    public void m10547j(List<C4649c> list, int i) {
        int i2 = this.f17932c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.f17932c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f17933d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    /* renamed from: m */
    public int[] m10544m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17930a.getFlexItemCount();
        return m10562U(flexItemCount, m10545l(flexItemCount), sparseIntArray);
    }

    /* renamed from: n */
    public int[] m10543n(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f17930a.getFlexItemCount();
        List<C4653c> m10545l = m10545l(flexItemCount);
        C4653c c4653c = new C4653c();
        if (view == null || !(layoutParams instanceof AbstractC4648b)) {
            c4653c.f17938b = 1;
        } else {
            c4653c.f17938b = ((AbstractC4648b) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= this.f17930a.getFlexItemCount()) {
            c4653c.f17937a = flexItemCount;
        } else {
            c4653c.f17937a = i;
            while (i < flexItemCount) {
                m10545l.get(i).f17937a++;
                i++;
            }
        }
        m10545l.add(c4653c);
        return m10562U(flexItemCount + 1, m10545l, sparseIntArray);
    }

    /* renamed from: o */
    public void m10542o(int i, int i2, int i3) {
        int i4;
        int i5;
        ArrayList arrayList;
        int flexDirection = this.f17930a.getFlexDirection();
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
        List<C4649c> flexLinesInternal = this.f17930a.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.f17930a.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f17918g = i5 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f17930a.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i5 - sumOfCrossSize;
                    C4649c c4649c = new C4649c();
                    c4649c.f17918g = i7;
                    flexLinesInternal.add(0, c4649c);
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
                                C4649c c4649c2 = flexLinesInternal.get(i6);
                                float f2 = c4649c2.f17918g + size2;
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
                                c4649c2.f17918g = round;
                                i6++;
                            }
                            return;
                        } else if (sumOfCrossSize < i5) {
                            int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                            arrayList = new ArrayList();
                            C4649c c4649c3 = new C4649c();
                            c4649c3.f17918g = size4;
                            for (C4649c c4649c4 : flexLinesInternal) {
                                arrayList.add(c4649c3);
                                arrayList.add(c4649c4);
                                arrayList.add(c4649c3);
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
                                C4649c c4649c5 = new C4649c();
                                if (i6 == flexLinesInternal.size() - 2) {
                                    c4649c5.f17918g = Math.round(f3 + size5);
                                    f3 = 0.0f;
                                } else {
                                    c4649c5.f17918g = Math.round(size5);
                                }
                                int i8 = c4649c5.f17918g;
                                f3 += size5 - i8;
                                if (f3 > 1.0f) {
                                    c4649c5.f17918g = i8 + 1;
                                    f3 -= 1.0f;
                                } else if (f3 < -1.0f) {
                                    c4649c5.f17918g = i8 - 1;
                                    f3 += 1.0f;
                                }
                                arrayList.add(c4649c5);
                            }
                            i6++;
                        }
                    }
                    this.f17930a.setFlexLines(arrayList);
                    return;
                }
                this.f17930a.setFlexLines(m10546k(flexLinesInternal, i5, sumOfCrossSize));
            }
        }
    }

    /* renamed from: p */
    public void m10541p(int i, int i2) {
        m10540q(i, i2, 0);
    }

    /* renamed from: q */
    public void m10540q(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        m10539r(this.f17930a.getFlexItemCount());
        if (i3 >= this.f17930a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f17930a.getFlexDirection();
        int flexDirection2 = this.f17930a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.f17930a.getLargestMainSize();
            if (mode != 1073741824 && largestMainSize <= size) {
                size = largestMainSize;
            }
            paddingLeft = this.f17930a.getPaddingLeft();
            paddingRight = this.f17930a.getPaddingRight();
        } else if (flexDirection2 != 2 && flexDirection2 != 3) {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f17930a.getLargestMainSize();
            }
            paddingLeft = this.f17930a.getPaddingTop();
            paddingRight = this.f17930a.getPaddingBottom();
        }
        int i4 = paddingLeft + paddingRight;
        int i5 = 0;
        int[] iArr = this.f17932c;
        if (iArr != null) {
            i5 = iArr[i3];
        }
        List<C4649c> flexLinesInternal = this.f17930a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i6 = i5; i6 < size2; i6++) {
            C4649c c4649c = flexLinesInternal.get(i6);
            int i7 = c4649c.f17916e;
            if (i7 < size && c4649c.f17928q) {
                m10534w(i, i2, c4649c, size, i4, false);
            } else if (i7 > size && c4649c.f17929r) {
                m10563T(i, i2, c4649c, size, i4, false);
            }
        }
    }

    /* renamed from: s */
    public void m10538s(int i) {
        int[] iArr = this.f17932c;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17932c = new int[i];
        } else if (iArr.length >= i) {
        } else {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17932c = Arrays.copyOf(iArr, i);
        }
    }

    /* renamed from: t */
    public void m10537t(int i) {
        long[] jArr = this.f17933d;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17933d = new long[i];
        } else if (jArr.length >= i) {
        } else {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17933d = Arrays.copyOf(jArr, i);
        }
    }

    /* renamed from: u */
    public void m10536u(int i) {
        long[] jArr = this.f17934e;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f17934e = new long[i];
        } else if (jArr.length >= i) {
        } else {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f17934e = Arrays.copyOf(jArr, i);
        }
    }

    /* renamed from: x */
    public int m10533x(long j) {
        return (int) (j >> 32);
    }

    /* renamed from: y */
    public int m10532y(long j) {
        return (int) j;
    }
}
