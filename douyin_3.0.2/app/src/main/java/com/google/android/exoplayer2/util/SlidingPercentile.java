package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.google.android.exoplayer2.util.u */
/* loaded from: classes.dex */
public class SlidingPercentile {

    /* renamed from: a */
    private static final Comparator<C2502a> f18490a = new Comparator<C2502a>() { // from class: com.google.android.exoplayer2.util.u.1
        /* renamed from: a */
        public int compare(C2502a aVar, C2502a aVar2) {
            return aVar.f18503a - aVar2.f18503a;
        }
    };

    /* renamed from: b */
    private static final Comparator<C2502a> f18491b = new Comparator<C2502a>() { // from class: com.google.android.exoplayer2.util.u.2
        /* renamed from: a */
        public int compare(C2502a aVar, C2502a aVar2) {
            if (aVar.f18505c < aVar2.f18505c) {
                return -1;
            }
            return aVar2.f18505c < aVar.f18505c ? 1 : 0;
        }
    };

    /* renamed from: c */
    private static final int f18492c = -1;

    /* renamed from: d */
    private static final int f18493d = 0;

    /* renamed from: e */
    private static final int f18494e = 1;

    /* renamed from: f */
    private static final int f18495f = 5;

    /* renamed from: g */
    private final int f18496g;

    /* renamed from: k */
    private int f18500k;

    /* renamed from: l */
    private int f18501l;

    /* renamed from: m */
    private int f18502m;

    /* renamed from: i */
    private final C2502a[] f18498i = new C2502a[5];

    /* renamed from: h */
    private final ArrayList<C2502a> f18497h = new ArrayList<>();

    /* renamed from: j */
    private int f18499j = -1;

    public SlidingPercentile(int i) {
        this.f18496g = i;
    }

    /* renamed from: a */
    public void m20147a(int i, float f) {
        C2502a aVar;
        m20149a();
        int i2 = this.f18502m;
        if (i2 > 0) {
            C2502a[] aVarArr = this.f18498i;
            int i3 = i2 - 1;
            this.f18502m = i3;
            aVar = aVarArr[i3];
        } else {
            aVar = new C2502a();
        }
        int i4 = this.f18500k;
        this.f18500k = i4 + 1;
        aVar.f18503a = i4;
        aVar.f18504b = i;
        aVar.f18505c = f;
        this.f18497h.add(aVar);
        this.f18501l += i;
        while (true) {
            int i5 = this.f18501l;
            int i6 = this.f18496g;
            if (i5 > i6) {
                int i7 = i5 - i6;
                C2502a aVar2 = this.f18497h.get(0);
                if (aVar2.f18504b <= i7) {
                    this.f18501l -= aVar2.f18504b;
                    this.f18497h.remove(0);
                    int i8 = this.f18502m;
                    if (i8 < 5) {
                        C2502a[] aVarArr2 = this.f18498i;
                        this.f18502m = i8 + 1;
                        aVarArr2[i8] = aVar2;
                    }
                } else {
                    aVar2.f18504b -= i7;
                    this.f18501l -= i7;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public float m20148a(float f) {
        m20146b();
        float f2 = f * this.f18501l;
        int i = 0;
        for (int i2 = 0; i2 < this.f18497h.size(); i2++) {
            C2502a aVar = this.f18497h.get(i2);
            i += aVar.f18504b;
            if (i >= f2) {
                return aVar.f18505c;
            }
        }
        if (this.f18497h.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C2502a> arrayList = this.f18497h;
        return arrayList.get(arrayList.size() - 1).f18505c;
    }

    /* renamed from: a */
    private void m20149a() {
        if (this.f18499j != 1) {
            Collections.sort(this.f18497h, f18490a);
            this.f18499j = 1;
        }
    }

    /* renamed from: b */
    private void m20146b() {
        if (this.f18499j != 0) {
            Collections.sort(this.f18497h, f18491b);
            this.f18499j = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SlidingPercentile.java */
    /* renamed from: com.google.android.exoplayer2.util.u$a */
    /* loaded from: classes.dex */
    public static class C2502a {

        /* renamed from: a */
        public int f18503a;

        /* renamed from: b */
        public int f18504b;

        /* renamed from: c */
        public float f18505c;

        private C2502a() {
        }
    }
}
