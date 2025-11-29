package e.j.a.a.w0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: SlidingPercentile.java */
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: h  reason: collision with root package name */
    public static final Comparator<b> f10820h = e.j.a.a.w0.b.f10832b;

    /* renamed from: i  reason: collision with root package name */
    public static final Comparator<b> f10821i = c.f10838b;

    /* renamed from: a  reason: collision with root package name */
    public final int f10822a;

    /* renamed from: e  reason: collision with root package name */
    public int f10826e;

    /* renamed from: f  reason: collision with root package name */
    public int f10827f;

    /* renamed from: g  reason: collision with root package name */
    public int f10828g;

    /* renamed from: c  reason: collision with root package name */
    public final b[] f10824c = new b[5];

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<b> f10823b = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    public int f10825d = -1;

    /* compiled from: SlidingPercentile.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f10829a;

        /* renamed from: b  reason: collision with root package name */
        public int f10830b;

        /* renamed from: c  reason: collision with root package name */
        public float f10831c;

        public b() {
        }
    }

    public a0(int i2) {
        this.f10822a = i2;
    }

    public static /* synthetic */ int a(b bVar, b bVar2) {
        return bVar.f10829a - bVar2.f10829a;
    }

    public void a(int i2, float f2) {
        b bVar;
        a();
        int i3 = this.f10828g;
        if (i3 > 0) {
            b[] bVarArr = this.f10824c;
            int i4 = i3 - 1;
            this.f10828g = i4;
            bVar = bVarArr[i4];
        } else {
            bVar = new b();
        }
        int i5 = this.f10826e;
        this.f10826e = i5 + 1;
        bVar.f10829a = i5;
        bVar.f10830b = i2;
        bVar.f10831c = f2;
        this.f10823b.add(bVar);
        this.f10827f += i2;
        while (true) {
            int i6 = this.f10827f;
            int i7 = this.f10822a;
            if (i6 > i7) {
                int i8 = i6 - i7;
                b bVar2 = this.f10823b.get(0);
                int i9 = bVar2.f10830b;
                if (i9 <= i8) {
                    this.f10827f -= i9;
                    this.f10823b.remove(0);
                    int i10 = this.f10828g;
                    if (i10 < 5) {
                        b[] bVarArr2 = this.f10824c;
                        this.f10828g = i10 + 1;
                        bVarArr2[i10] = bVar2;
                    }
                } else {
                    bVar2.f10830b = i9 - i8;
                    this.f10827f -= i8;
                }
            } else {
                return;
            }
        }
    }

    public final void b() {
        if (this.f10825d != 0) {
            Collections.sort(this.f10823b, f10821i);
            this.f10825d = 0;
        }
    }

    public float a(float f2) {
        b();
        float f3 = f2 * this.f10827f;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f10823b.size(); i3++) {
            b bVar = this.f10823b.get(i3);
            i2 += bVar.f10830b;
            if (i2 >= f3) {
                return bVar.f10831c;
            }
        }
        if (this.f10823b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<b> arrayList = this.f10823b;
        return arrayList.get(arrayList.size() - 1).f10831c;
    }

    public final void a() {
        if (this.f10825d != 1) {
            Collections.sort(this.f10823b, f10820h);
            this.f10825d = 1;
        }
    }
}
