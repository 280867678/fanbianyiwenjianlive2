package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: SlidingPercentile.java */
/* loaded from: classes.dex */
public class t {
    private static final Comparator<c> h = new a();
    private static final Comparator<c> i = new b();
    private final int a;
    private int e;
    private int f;
    private int g;
    private final c[] c = new c[5];
    private final ArrayList<c> b = new ArrayList<>();
    private int d = -1;

    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    static class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            return cVar.a - cVar2.a;
        }
    }

    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    static class b implements Comparator<c> {
        b() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            float f = cVar.c;
            float f2 = cVar2.c;
            if (f < f2) {
                return -1;
            }
            return f2 < f ? 1 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    public static class c {
        public int a;
        public int b;
        public float c;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public t(int i2) {
        this.a = i2;
    }

    private void b() {
        if (this.d != 0) {
            Collections.sort(this.b, i);
            this.d = 0;
        }
    }

    public void a(int i2, float f) {
        c cVar;
        a();
        int i3 = this.g;
        if (i3 > 0) {
            c[] cVarArr = this.c;
            int i4 = i3 - 1;
            this.g = i4;
            cVar = cVarArr[i4];
        } else {
            cVar = new c(null);
        }
        int i5 = this.e;
        this.e = i5 + 1;
        cVar.a = i5;
        cVar.b = i2;
        cVar.c = f;
        this.b.add(cVar);
        this.f += i2;
        while (true) {
            int i6 = this.f;
            int i7 = this.a;
            if (i6 > i7) {
                int i8 = i6 - i7;
                c cVar2 = this.b.get(0);
                int i9 = cVar2.b;
                if (i9 <= i8) {
                    this.f -= i9;
                    this.b.remove(0);
                    int i10 = this.g;
                    if (i10 < 5) {
                        c[] cVarArr2 = this.c;
                        this.g = i10 + 1;
                        cVarArr2[i10] = cVar2;
                    }
                } else {
                    cVar2.b = i9 - i8;
                    this.f -= i8;
                }
            } else {
                return;
            }
        }
    }

    public float a(float f) {
        b();
        float f2 = f * this.f;
        int i2 = 0;
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            c cVar = this.b.get(i3);
            i2 += cVar.b;
            if (i2 >= f2) {
                return cVar.c;
            }
        }
        if (this.b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<c> arrayList = this.b;
        return arrayList.get(arrayList.size() - 1).c;
    }

    private void a() {
        if (this.d != 1) {
            Collections.sort(this.b, h);
            this.d = 1;
        }
    }
}
