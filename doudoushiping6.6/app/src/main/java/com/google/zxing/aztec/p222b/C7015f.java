package com.google.zxing.aztec.p222b;

import com.google.zxing.common.C7057a;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.aztec.b.f */
/* loaded from: classes4.dex */
public final class C7015f {

    /* renamed from: a */
    static final C7015f f23072a = new C7015f(AbstractC7016g.f23077a, 0, 0, 0);

    /* renamed from: b */
    private final int f23073b;

    /* renamed from: c */
    private final AbstractC7016g f23074c;

    /* renamed from: d */
    private final int f23075d;

    /* renamed from: e */
    private final int f23076e;

    private C7015f(AbstractC7016g gVar, int i, int i2, int i3) {
        this.f23074c = gVar;
        this.f23073b = i;
        this.f23075d = i2;
        this.f23076e = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m47031a() {
        return this.f23073b;
    }

    /* renamed from: b */
    AbstractC7016g m47026b() {
        return this.f23074c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m47022c() {
        return this.f23075d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m47021d() {
        return this.f23076e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7015f m47029a(int i, int i2) {
        int i3 = this.f23076e;
        AbstractC7016g gVar = this.f23074c;
        if (i != this.f23073b) {
            int i4 = C7012d.f23065g[this.f23073b][i];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m47019a(i5, i6);
            i3 += i6;
        }
        int i7 = i == 2 ? 4 : 5;
        return new C7015f(gVar.m47019a(i2, i7), i, 0, i3 + i7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7015f m47024b(int i, int i2) {
        AbstractC7016g gVar = this.f23074c;
        int i3 = this.f23073b == 2 ? 4 : 5;
        return new C7015f(gVar.m47019a(C7012d.f23066h[this.f23073b][i], i3).m47019a(i2, 5), this.f23073b, 0, this.f23076e + i3 + 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7015f m47030a(int i) {
        AbstractC7016g gVar = this.f23074c;
        int i2 = this.f23073b;
        int i3 = this.f23076e;
        if (i2 == 4 || i2 == 2) {
            int i4 = C7012d.f23065g[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            gVar = gVar.m47019a(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.f23075d;
        C7015f fVar = new C7015f(gVar, i2, this.f23075d + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return fVar.f23075d == 2078 ? fVar.m47025b(i + 1) : fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7015f m47025b(int i) {
        int i2 = this.f23075d;
        return i2 == 0 ? this : new C7015f(this.f23074c.m47017b(i - i2, i2), this.f23073b, 0, this.f23076e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m47028a(C7015f fVar) {
        int i = this.f23076e + (C7012d.f23065g[this.f23073b][fVar.f23073b] >> 16);
        int i2 = this.f23075d;
        int i3 = fVar.f23075d;
        if (i2 < i3) {
            i += m47023b(fVar) - m47023b(this);
        } else if (i2 > i3 && i3 > 0) {
            i += 10;
        }
        return i <= fVar.f23076e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7057a m47027a(byte[] bArr) {
        LinkedList<AbstractC7016g> linkedList = new LinkedList();
        for (AbstractC7016g gVar = m47025b(bArr.length).f23074c; gVar != null; gVar = gVar.m47020a()) {
            linkedList.addFirst(gVar);
        }
        C7057a aVar = new C7057a();
        for (AbstractC7016g gVar2 : linkedList) {
            gVar2.mo47018a(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", C7012d.f23059a[this.f23073b], Integer.valueOf(this.f23076e), Integer.valueOf(this.f23075d));
    }

    /* renamed from: b */
    private static int m47023b(C7015f fVar) {
        int i = fVar.f23075d;
        if (i > 62) {
            return 21;
        }
        if (i > 31) {
            return 20;
        }
        return i > 0 ? 10 : 0;
    }
}
