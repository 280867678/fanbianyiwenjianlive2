package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.google.android.exoplayer2.util.u */
/* loaded from: classes.dex */
public class SlidingPercentile {

    /* renamed from: a */
    private static final Comparator<C2865a> f20516a = new Comparator<C2865a>() { // from class: com.google.android.exoplayer2.util.u.1
        /* renamed from: a */
        public int compare(C2865a aVar, C2865a aVar2) {
            return aVar.f20529a - aVar2.f20529a;
        }
    };

    /* renamed from: b */
    private static final Comparator<C2865a> f20517b = new Comparator<C2865a>() { // from class: com.google.android.exoplayer2.util.u.2
        /* renamed from: a */
        public int compare(C2865a aVar, C2865a aVar2) {
            if (aVar.f20531c < aVar2.f20531c) {
                return -1;
            }
            return aVar2.f20531c < aVar.f20531c ? 1 : 0;
        }
    };

    /* renamed from: c */
    private static final int f20518c = -1;

    /* renamed from: d */
    private static final int f20519d = 0;

    /* renamed from: e */
    private static final int f20520e = 1;

    /* renamed from: f */
    private static final int f20521f = 5;

    /* renamed from: g */
    private final int f20522g;

    /* renamed from: k */
    private int f20526k;

    /* renamed from: l */
    private int f20527l;

    /* renamed from: m */
    private int f20528m;

    /* renamed from: i */
    private final C2865a[] f20524i = new C2865a[5];

    /* renamed from: h */
    private final ArrayList<C2865a> f20523h = new ArrayList<>();

    /* renamed from: j */
    private int f20525j = -1;

    public SlidingPercentile(int i) {
        this.f20522g = i;
    }

    /* renamed from: a */
    public void m22732a(int i, float f) {
        C2865a aVar;
        m22734a();
        int i2 = this.f20528m;
        if (i2 > 0) {
            C2865a[] aVarArr = this.f20524i;
            int i3 = i2 - 1;
            this.f20528m = i3;
            aVar = aVarArr[i3];
        } else {
            aVar = new C2865a();
        }
        int i4 = this.f20526k;
        this.f20526k = i4 + 1;
        aVar.f20529a = i4;
        aVar.f20530b = i;
        aVar.f20531c = f;
        this.f20523h.add(aVar);
        this.f20527l += i;
        while (true) {
            int i5 = this.f20527l;
            int i6 = this.f20522g;
            if (i5 > i6) {
                int i7 = i5 - i6;
                C2865a aVar2 = this.f20523h.get(0);
                if (aVar2.f20530b <= i7) {
                    this.f20527l -= aVar2.f20530b;
                    this.f20523h.remove(0);
                    int i8 = this.f20528m;
                    if (i8 < 5) {
                        C2865a[] aVarArr2 = this.f20524i;
                        this.f20528m = i8 + 1;
                        aVarArr2[i8] = aVar2;
                    }
                } else {
                    aVar2.f20530b -= i7;
                    this.f20527l -= i7;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public float m22733a(float f) {
        m22731b();
        float f2 = f * this.f20527l;
        int i = 0;
        for (int i2 = 0; i2 < this.f20523h.size(); i2++) {
            C2865a aVar = this.f20523h.get(i2);
            i += aVar.f20530b;
            if (i >= f2) {
                return aVar.f20531c;
            }
        }
        if (this.f20523h.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C2865a> arrayList = this.f20523h;
        return arrayList.get(arrayList.size() - 1).f20531c;
    }

    /* renamed from: a */
    private void m22734a() {
        if (this.f20525j != 1) {
            Collections.sort(this.f20523h, f20516a);
            this.f20525j = 1;
        }
    }

    /* renamed from: b */
    private void m22731b() {
        if (this.f20525j != 0) {
            Collections.sort(this.f20523h, f20517b);
            this.f20525j = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SlidingPercentile.java */
    /* renamed from: com.google.android.exoplayer2.util.u$a */
    /* loaded from: classes.dex */
    public static class C2865a {

        /* renamed from: a */
        public int f20529a;

        /* renamed from: b */
        public int f20530b;

        /* renamed from: c */
        public float f20531c;

        private C2865a() {
        }
    }
}
