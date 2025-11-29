package p063c.p099g.p100a.p101t;

import java.io.File;

/* renamed from: c.g.a.t.g */
/* loaded from: classes.dex */
public class C1508g extends AbstractC1505e {

    /* renamed from: b */
    private final int f6976b;

    public C1508g(int i) {
        if (i > 0) {
            this.f6976b = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1505e
    /* renamed from: b */
    protected boolean mo6854b(File file, long j, int i) {
        return i <= this.f6976b;
    }
}
