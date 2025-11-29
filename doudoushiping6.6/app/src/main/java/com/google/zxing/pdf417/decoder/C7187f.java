package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.decoder.f */
/* loaded from: classes4.dex */
class C7187f {

    /* renamed from: a */
    private static final int f23712a = 5;

    /* renamed from: b */
    private final C7184c f23713b;

    /* renamed from: c */
    private final C7185d[] f23714c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7187f(C7184c cVar) {
        this.f23713b = new C7184c(cVar);
        this.f23714c = new C7185d[(cVar.m46265d() - cVar.m46266c()) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C7185d m46232a(int i) {
        C7185d dVar;
        C7185d dVar2;
        C7185d c = m46228c(i);
        if (c != null) {
            return c;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int b = m46229b(i) - i2;
            if (b >= 0 && (dVar2 = this.f23714c[b]) != null) {
                return dVar2;
            }
            int b2 = m46229b(i) + i2;
            C7185d[] dVarArr = this.f23714c;
            if (b2 < dVarArr.length && (dVar = dVarArr[b2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m46229b(int i) {
        return i - this.f23713b.m46266c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m46231a(int i, C7185d dVar) {
        this.f23714c[m46229b(i)] = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final C7185d m46228c(int i) {
        return this.f23714c[m46229b(i)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C7184c m46233a() {
        return this.f23713b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C7185d[] m46230b() {
        return this.f23714c;
    }

    public String toString() {
        C7185d[] dVarArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (C7185d dVar : this.f23714c) {
                if (dVar == null) {
                    i++;
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                } else {
                    i++;
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(dVar.m46251h()), Integer.valueOf(dVar.m46252g()));
                }
            }
            String formatter2 = formatter.toString();
            formatter.close();
            return formatter2;
        } finally {
            try {
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
