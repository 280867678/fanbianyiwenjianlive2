package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: SlidingPercentile.java */
/* loaded from: classes.dex */
public class u {
    private static final Comparator<c> h = new a();
    private static final Comparator<c> i = new b();
    private static final int j = -1;
    private static final int k = 0;
    private static final int l = 1;
    private static final int m = 5;

    /* renamed from: a  reason: collision with root package name */
    private final int f5690a;
    private int e;
    private int f;
    private int g;

    /* renamed from: c  reason: collision with root package name */
    private final c[] f5692c = new c[5];

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<c> f5691b = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private int f5693d = -1;

    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    static class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            return cVar.f5694a - cVar2.f5694a;
        }
    }

    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    static class b implements Comparator<c> {
        b() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            float f = cVar.f5696c;
            float f2 = cVar2.f5696c;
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

        /* renamed from: a  reason: collision with root package name */
        public int f5694a;

        /* renamed from: b  reason: collision with root package name */
        public int f5695b;

        /* renamed from: c  reason: collision with root package name */
        public float f5696c;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    public u(int i2) {
        this.f5690a = i2;
    }

    private void b() {
        if (this.f5693d != 0) {
            Collections.sort(this.f5691b, i);
            this.f5693d = 0;
        }
    }

    public void a(int i2, float f) {
        c cVar;
        a();
        int i3 = this.g;
        if (i3 > 0) {
            c[] cVarArr = this.f5692c;
            int i4 = i3 - 1;
            this.g = i4;
            cVar = cVarArr[i4];
        } else {
            cVar = new c(null);
        }
        int i5 = this.e;
        this.e = i5 + 1;
        cVar.f5694a = i5;
        cVar.f5695b = i2;
        cVar.f5696c = f;
        this.f5691b.add(cVar);
        this.f += i2;
        while (true) {
            int i6 = this.f;
            int i7 = this.f5690a;
            if (i6 > i7) {
                int i8 = i6 - i7;
                c cVar2 = this.f5691b.get(0);
                int i9 = cVar2.f5695b;
                if (i9 <= i8) {
                    this.f -= i9;
                    this.f5691b.remove(0);
                    int i10 = this.g;
                    if (i10 < 5) {
                        c[] cVarArr2 = this.f5692c;
                        this.g = i10 + 1;
                        cVarArr2[i10] = cVar2;
                    }
                } else {
                    cVar2.f5695b = i9 - i8;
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
        for (int i3 = 0; i3 < this.f5691b.size(); i3++) {
            c cVar = this.f5691b.get(i3);
            i2 += cVar.f5695b;
            if (i2 >= f2) {
                return cVar.f5696c;
            }
        }
        if (this.f5691b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<c> arrayList = this.f5691b;
        return arrayList.get(arrayList.size() - 1).f5696c;
    }

    private void a() {
        if (this.f5693d != 1) {
            Collections.sort(this.f5691b, h);
            this.f5693d = 1;
        }
    }
}
