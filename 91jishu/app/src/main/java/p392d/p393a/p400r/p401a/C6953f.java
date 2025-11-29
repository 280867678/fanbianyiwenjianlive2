package p392d.p393a.p400r.p401a;

import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.p397o.AbstractC6928b;

/* renamed from: d.a.r.a.f */
/* loaded from: classes2.dex */
public final class C6953f extends AtomicReference<AbstractC6928b> implements AbstractC6928b {
    /* renamed from: a */
    public boolean m2408a(AbstractC6928b abstractC6928b) {
        return EnumC6949b.replace(this, abstractC6928b);
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
        EnumC6949b.dispose(this);
    }
}
