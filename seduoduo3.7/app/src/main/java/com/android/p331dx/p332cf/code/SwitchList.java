package com.android.p331dx.p332cf.code;

import com.android.p331dx.util.IntList;
import com.android.p331dx.util.MutabilityControl;

/* renamed from: com.android.dx.cf.code.SwitchList */
/* loaded from: classes.dex */
public final class SwitchList extends MutabilityControl {

    /* renamed from: b */
    public final IntList f9427b;

    /* renamed from: c */
    public final IntList f9428c;

    /* renamed from: d */
    public int f9429d;

    public SwitchList(int i) {
        super(true);
        this.f9427b = new IntList(i);
        this.f9428c = new IntList(i + 1);
        this.f9429d = i;
    }

    /* renamed from: a */
    public void m34769a(int i, int i2) {
        m33272k();
        if (i2 >= 0) {
            this.f9427b.m33300c(i);
            this.f9428c.m33300c(i2);
            return;
        }
        throw new IllegalArgumentException("target < 0");
    }

    /* renamed from: c */
    public int m34768c(int i) {
        return this.f9428c.get(i);
    }

    /* renamed from: d */
    public int m34767d(int i) {
        return this.f9427b.get(i);
    }

    /* renamed from: e */
    public void m34766e(int i) {
        m33272k();
        if (i < 0) {
            throw new IllegalArgumentException("target < 0");
        } else if (this.f9428c.size() == this.f9429d) {
            this.f9428c.m33300c(i);
        } else {
            throw new RuntimeException("non-default elements not all set");
        }
    }

    @Override // com.android.p331dx.util.MutabilityControl
    /* renamed from: j */
    public void mo33273j() {
        this.f9427b.mo33273j();
        this.f9428c.mo33273j();
        super.mo33273j();
    }

    /* renamed from: q */
    public int m34765q() {
        return this.f9428c.get(this.f9429d);
    }

    /* renamed from: r */
    public IntList m34764r() {
        return this.f9428c;
    }

    /* renamed from: s */
    public IntList m34763s() {
        return this.f9427b;
    }

    public int size() {
        return this.f9429d;
    }

    /* renamed from: t */
    public void m34762t() {
        m33272k();
        int i = this.f9429d;
        if (i == this.f9428c.size() - 1) {
            int i2 = this.f9428c.get(i);
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = this.f9428c.get(i4);
                if (i5 != i2) {
                    if (i4 != i3) {
                        this.f9428c.m33299c(i3, i5);
                        IntList intList = this.f9427b;
                        intList.m33299c(i3, intList.get(i4));
                    }
                    i3++;
                }
            }
            if (i3 != i) {
                this.f9427b.m33293i(i3);
                this.f9428c.m33299c(i3, i2);
                this.f9428c.m33293i(i3 + 1);
                this.f9429d = i3;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("incomplete instance");
    }
}
