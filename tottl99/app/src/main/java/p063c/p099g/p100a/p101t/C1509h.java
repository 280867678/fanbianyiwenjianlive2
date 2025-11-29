package p063c.p099g.p100a.p101t;

import java.io.File;

/* renamed from: c.g.a.t.h */
/* loaded from: classes.dex */
public class C1509h extends AbstractC1505e {

    /* renamed from: b */
    private final long f6977b;

    public C1509h(long j) {
        if (j > 0) {
            this.f6977b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1505e
    /* renamed from: b */
    protected boolean mo6854b(File file, long j, int i) {
        return j <= this.f6977b;
    }
}
