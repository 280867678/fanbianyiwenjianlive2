package com.google.zxing.pdf417.p259a;

import java.util.Formatter;

/* renamed from: com.google.zxing.pdf417.a.g */
/* loaded from: classes2.dex */
class DetectionResultColumn {

    /* renamed from: a */
    private static final int f26362a = 5;

    /* renamed from: b */
    private final BoundingBox f26363b;

    /* renamed from: c */
    private final Codeword[] f26364c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DetectionResultColumn(BoundingBox cVar) {
        this.f26363b = new BoundingBox(cVar);
        this.f26364c = new Codeword[(cVar.m15206d() - cVar.m15207c()) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Codeword m15166a(int i) {
        Codeword dVar;
        Codeword dVar2;
        Codeword c = m15162c(i);
        if (c != null) {
            return c;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int b = m15163b(i) - i2;
            if (b >= 0 && (dVar2 = this.f26364c[b]) != null) {
                return dVar2;
            }
            int b2 = m15163b(i) + i2;
            Codeword[] dVarArr = this.f26364c;
            if (b2 < dVarArr.length && (dVar = dVarArr[b2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m15163b(int i) {
        return i - this.f26363b.m15207c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15165a(int i, Codeword dVar) {
        this.f26364c[m15163b(i)] = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Codeword m15162c(int i) {
        return this.f26364c[m15163b(i)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final BoundingBox m15167a() {
        return this.f26363b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final Codeword[] m15164b() {
        return this.f26364c;
    }

    public String toString() {
        Codeword[] dVarArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (Codeword dVar : this.f26364c) {
                if (dVar == null) {
                    i++;
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                } else {
                    i++;
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(dVar.m15192h()), Integer.valueOf(dVar.m15193g()));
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
