package e.j.b.n.e;

import e.j.b.o.a;
import java.util.LinkedList;

/* compiled from: State.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: e  reason: collision with root package name */
    public static final f f11042e = new f(g.f11047b, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f11043a;

    /* renamed from: b  reason: collision with root package name */
    public final g f11044b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11045c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11046d;

    public f(g gVar, int i2, int i3, int i4) {
        this.f11044b = gVar;
        this.f11043a = i2;
        this.f11045c = i3;
        this.f11046d = i4;
    }

    public int a() {
        return this.f11045c;
    }

    public int b() {
        return this.f11046d;
    }

    public int c() {
        return this.f11043a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f11035b[this.f11043a], Integer.valueOf(this.f11046d), Integer.valueOf(this.f11045c));
    }

    public f a(int i2, int i3) {
        int i4 = this.f11046d;
        g gVar = this.f11044b;
        int i5 = this.f11043a;
        if (i2 != i5) {
            int i6 = d.f11036c[i5][i2];
            int i7 = 65535 & i6;
            int i8 = i6 >> 16;
            gVar = gVar.a(i7, i8);
            i4 += i8;
        }
        int i9 = i2 == 2 ? 4 : 5;
        return new f(gVar.a(i3, i9), i2, 0, i4 + i9);
    }

    public f b(int i2, int i3) {
        g gVar = this.f11044b;
        int i4 = this.f11043a == 2 ? 4 : 5;
        return new f(gVar.a(d.f11038e[this.f11043a][i2], i4).a(i3, 5), this.f11043a, 0, this.f11046d + i4 + 5);
    }

    public f b(int i2) {
        int i3 = this.f11045c;
        return i3 == 0 ? this : new f(this.f11044b.b(i2 - i3, i3), this.f11043a, 0, this.f11046d);
    }

    public f a(int i2) {
        g gVar = this.f11044b;
        int i3 = this.f11043a;
        int i4 = this.f11046d;
        if (i3 == 4 || i3 == 2) {
            int i5 = d.f11036c[i3][0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVar = gVar.a(i6, i7);
            i4 += i7;
            i3 = 0;
        }
        int i8 = this.f11045c;
        f fVar = new f(gVar, i3, this.f11045c + 1, i4 + ((i8 == 0 || i8 == 31) ? 18 : i8 == 62 ? 9 : 8));
        return fVar.f11045c == 2078 ? fVar.b(i2 + 1) : fVar;
    }

    public boolean a(f fVar) {
        int i2;
        int i3 = this.f11046d + (d.f11036c[this.f11043a][fVar.f11043a] >> 16);
        int i4 = fVar.f11045c;
        if (i4 > 0 && ((i2 = this.f11045c) == 0 || i2 > i4)) {
            i3 += 10;
        }
        return i3 <= fVar.f11046d;
    }

    public a a(byte[] bArr) {
        LinkedList<g> linkedList = new LinkedList();
        for (g gVar = b(bArr.length).f11044b; gVar != null; gVar = gVar.a()) {
            linkedList.addFirst(gVar);
        }
        a aVar = new a();
        for (g gVar2 : linkedList) {
            gVar2.a(aVar, bArr);
        }
        return aVar;
    }
}
