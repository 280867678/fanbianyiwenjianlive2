package com.google.zxing.o.f;

import com.google.zxing.common.a;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: State.java */
/* loaded from: classes.dex */
public final class f {
    static final f e = new f(g.f7455b, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    private final int f7451a;

    /* renamed from: b  reason: collision with root package name */
    private final g f7452b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7453c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7454d;

    private f(g gVar, int i, int i2, int i3) {
        this.f7452b = gVar;
        this.f7451a = i;
        this.f7453c = i2;
        this.f7454d = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f7453c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7454d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f7451a;
    }

    g d() {
        return this.f7452b;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f7445b[this.f7451a], Integer.valueOf(this.f7454d), Integer.valueOf(this.f7453c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f a(int i, int i2) {
        int i3 = this.f7454d;
        g gVar = this.f7452b;
        int i4 = this.f7451a;
        if (i != i4) {
            int i5 = d.h[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVar = gVar.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new f(gVar.a(i2, i8), i, 0, i3 + i8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f b(int i, int i2) {
        g gVar = this.f7452b;
        int i3 = this.f7451a == 2 ? 4 : 5;
        return new f(gVar.a(d.j[this.f7451a][i], i3).a(i2, 5), this.f7451a, 0, this.f7454d + i3 + 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f b(int i) {
        int i2 = this.f7453c;
        return i2 == 0 ? this : new f(this.f7452b.b(i - i2, i2), this.f7451a, 0, this.f7454d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f a(int i) {
        g gVar = this.f7452b;
        int i2 = this.f7451a;
        int i3 = this.f7454d;
        if (i2 == 4 || i2 == 2) {
            int i4 = d.h[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.a(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.f7453c;
        f fVar = new f(gVar, i2, this.f7453c + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return fVar.f7453c == 2078 ? fVar.b(i + 1) : fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(f fVar) {
        int i;
        int i2 = this.f7454d + (d.h[this.f7451a][fVar.f7451a] >> 16);
        int i3 = fVar.f7453c;
        if (i3 > 0 && ((i = this.f7453c) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= fVar.f7454d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a a(byte[] bArr) {
        LinkedList<g> linkedList = new LinkedList();
        for (g gVar = b(bArr.length).f7452b; gVar != null; gVar = gVar.a()) {
            linkedList.addFirst(gVar);
        }
        a aVar = new a();
        for (g gVar2 : linkedList) {
            gVar2.a(aVar, bArr);
        }
        return aVar;
    }
}
