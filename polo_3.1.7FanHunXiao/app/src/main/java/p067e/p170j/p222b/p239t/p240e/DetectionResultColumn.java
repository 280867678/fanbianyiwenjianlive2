package p067e.p170j.p222b.p239t.p240e;

import java.util.Formatter;

/* renamed from: e.j.b.t.e.f */
/* loaded from: classes.dex */
public class DetectionResultColumn {

    /* renamed from: a */
    public final BoundingBox f16929a;

    /* renamed from: b */
    public final Codeword[] f16930b;

    public DetectionResultColumn(BoundingBox cVar) {
        this.f16929a = new BoundingBox(cVar);
        this.f16930b = new Codeword[(cVar.m5418d() - cVar.m5416f()) + 1];
    }

    /* renamed from: a */
    public final void m5384a(int i, Codeword dVar) {
        this.f16930b[m5381c(i)] = dVar;
    }

    /* renamed from: b */
    public final Codeword m5382b(int i) {
        Codeword dVar;
        Codeword dVar2;
        Codeword a = m5385a(i);
        if (a != null) {
            return a;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int c = m5381c(i) - i2;
            if (c >= 0 && (dVar2 = this.f16930b[c]) != null) {
                return dVar2;
            }
            int c2 = m5381c(i) + i2;
            Codeword[] dVarArr = this.f16930b;
            if (c2 < dVarArr.length && (dVar = dVarArr[c2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final int m5381c(int i) {
        return i - this.f16929a.m5416f();
    }

    public String toString() {
        Codeword[] dVarArr;
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (Codeword dVar : this.f16930b) {
                if (dVar == null) {
                    i++;
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                } else {
                    i++;
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(dVar.m5409c()), Integer.valueOf(dVar.m5407e()));
                }
            }
            String formatter2 = formatter.toString();
            formatter.close();
            return formatter2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    formatter.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final Codeword m5385a(int i) {
        return this.f16930b[m5381c(i)];
    }

    /* renamed from: a */
    public final BoundingBox m5386a() {
        return this.f16929a;
    }

    /* renamed from: b */
    public final Codeword[] m5383b() {
        return this.f16930b;
    }
}
