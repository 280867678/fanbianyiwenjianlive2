package tencent.p312j9;

import java.util.Set;
import tencent.p220ga.Provider;

/* renamed from: tencent.j9.m */
/* loaded from: classes.dex */
public abstract class AbstractComponentContainer implements ComponentContainer {
    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: a */
    public <T> T mo7753a(Class<T> cls) {
        Provider<T> c = mo7751c(cls);
        if (c == null) {
            return null;
        }
        return c.get();
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: b */
    public <T> Set<T> mo7752b(Class<T> cls) {
        return mo7750d(cls).get();
    }
}
