package p063c.p099g.p100a.p101t;

import java.io.File;

/* renamed from: c.g.a.t.h */
/* loaded from: classes.dex */
public class C1542h extends AbstractC1538e {

    /* renamed from: b */
    private final long f6988b;

    public C1542h(long j) {
        if (j > 0) {
            this.f6988b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1538e
    /* renamed from: b */
    protected boolean mo21483b(File file, long j, int i) {
        return j <= this.f6988b;
    }
}
