package p067e.p170j.p171a.p172a.p219w0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: e.j.a.a.w0.a0 */
/* loaded from: classes.dex */
public class SlidingPercentile {

    /* renamed from: h */
    public static final Comparator<C4638b> f16383h = C4639b.f16395b;

    /* renamed from: i */
    public static final Comparator<C4638b> f16384i = C4640c.f16401b;

    /* renamed from: a */
    public final int f16385a;

    /* renamed from: e */
    public int f16389e;

    /* renamed from: f */
    public int f16390f;

    /* renamed from: g */
    public int f16391g;

    /* renamed from: c */
    public final C4638b[] f16387c = new C4638b[5];

    /* renamed from: b */
    public final ArrayList<C4638b> f16386b = new ArrayList<>();

    /* renamed from: d */
    public int f16388d = -1;

    /* compiled from: SlidingPercentile.java */
    /* renamed from: e.j.a.a.w0.a0$b */
    /* loaded from: classes.dex */
    public static class C4638b {

        /* renamed from: a */
        public int f16392a;

        /* renamed from: b */
        public int f16393b;

        /* renamed from: c */
        public float f16394c;

        public C4638b() {
        }
    }

    public SlidingPercentile(int i) {
        this.f16385a = i;
    }

    /* renamed from: a */
    public static /* synthetic */ int m6352a(C4638b bVar, C4638b bVar2) {
        return bVar.f16392a - bVar2.f16392a;
    }

    /* renamed from: a */
    public void m6353a(int i, float f) {
        C4638b bVar;
        m6355a();
        int i2 = this.f16391g;
        if (i2 > 0) {
            C4638b[] bVarArr = this.f16387c;
            int i3 = i2 - 1;
            this.f16391g = i3;
            bVar = bVarArr[i3];
        } else {
            bVar = new C4638b();
        }
        int i4 = this.f16389e;
        this.f16389e = i4 + 1;
        bVar.f16392a = i4;
        bVar.f16393b = i;
        bVar.f16394c = f;
        this.f16386b.add(bVar);
        this.f16390f += i;
        while (true) {
            int i5 = this.f16390f;
            int i6 = this.f16385a;
            if (i5 > i6) {
                int i7 = i5 - i6;
                C4638b bVar2 = this.f16386b.get(0);
                int i8 = bVar2.f16393b;
                if (i8 <= i7) {
                    this.f16390f -= i8;
                    this.f16386b.remove(0);
                    int i9 = this.f16391g;
                    if (i9 < 5) {
                        C4638b[] bVarArr2 = this.f16387c;
                        this.f16391g = i9 + 1;
                        bVarArr2[i9] = bVar2;
                    }
                } else {
                    bVar2.f16393b = i8 - i7;
                    this.f16390f -= i7;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m6351b() {
        if (this.f16388d != 0) {
            Collections.sort(this.f16386b, f16384i);
            this.f16388d = 0;
        }
    }

    /* renamed from: a */
    public float m6354a(float f) {
        m6351b();
        float f2 = f * this.f16390f;
        int i = 0;
        for (int i2 = 0; i2 < this.f16386b.size(); i2++) {
            C4638b bVar = this.f16386b.get(i2);
            i += bVar.f16393b;
            if (i >= f2) {
                return bVar.f16394c;
            }
        }
        if (this.f16386b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C4638b> arrayList = this.f16386b;
        return arrayList.get(arrayList.size() - 1).f16394c;
    }

    /* renamed from: a */
    public final void m6355a() {
        if (this.f16388d != 1) {
            Collections.sort(this.f16386b, f16383h);
            this.f16388d = 1;
        }
    }
}
