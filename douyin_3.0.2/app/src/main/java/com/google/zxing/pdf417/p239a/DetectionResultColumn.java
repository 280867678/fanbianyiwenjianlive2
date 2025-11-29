package com.google.zxing.pdf417.p239a;

import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.a.g */
/* loaded from: classes.dex */
class DetectionResultColumn {

    /* renamed from: a */
    private static final int f24336a = 5;

    /* renamed from: b */
    private final BoundingBox f24337b;

    /* renamed from: c */
    private final Codeword[] f24338c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DetectionResultColumn(BoundingBox cVar) {
        this.f24337b = new BoundingBox(cVar);
        this.f24338c = new Codeword[(cVar.m12621d() - cVar.m12622c()) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Codeword m12581a(int i) {
        Codeword dVar;
        Codeword dVar2;
        Codeword c = m12577c(i);
        if (c != null) {
            return c;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int b = m12578b(i) - i2;
            if (b >= 0 && (dVar2 = this.f24338c[b]) != null) {
                return dVar2;
            }
            int b2 = m12578b(i) + i2;
            Codeword[] dVarArr = this.f24338c;
            if (b2 < dVarArr.length && (dVar = dVarArr[b2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m12578b(int i) {
        return i - this.f24337b.m12622c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m12580a(int i, Codeword dVar) {
        this.f24338c[m12578b(i)] = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Codeword m12577c(int i) {
        return this.f24338c[m12578b(i)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final BoundingBox m12582a() {
        return this.f24337b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Codeword[] m12579b() {
        return this.f24338c;
    }

    public String toString() {
        Codeword[] dVarArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (Codeword dVar : this.f24338c) {
                if (dVar == null) {
                    i++;
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                } else {
                    i++;
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(dVar.m12607h()), Integer.valueOf(dVar.m12608g()));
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
