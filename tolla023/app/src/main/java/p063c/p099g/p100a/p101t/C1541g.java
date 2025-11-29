package p063c.p099g.p100a.p101t;

import java.io.File;

/* renamed from: c.g.a.t.g */
/* loaded from: classes.dex */
public class C1541g extends AbstractC1538e {

    /* renamed from: b */
    private final int f6987b;

    public C1541g(int i) {
        if (i > 0) {
            this.f6987b = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1538e
    /* renamed from: b */
    protected boolean mo21483b(File file, long j, int i) {
        return i <= this.f6987b;
    }
}
