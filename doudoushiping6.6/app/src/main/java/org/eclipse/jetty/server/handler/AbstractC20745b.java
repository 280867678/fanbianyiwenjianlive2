package org.eclipse.jetty.server.handler;

import java.io.IOException;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.AbstractC20790l;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.LazyList;

/* renamed from: org.eclipse.jetty.server.handler.b */
/* loaded from: classes.dex */
public abstract class AbstractC20745b extends AbstractC20742a implements AbstractC20790l {
    /* renamed from: a */
    protected Object mo4362a(Object obj, Class<?> cls) {
        return obj;
    }

    @Override // org.eclipse.jetty.server.AbstractC20790l
    /* renamed from: r */
    public AbstractC20789k[] mo4255r() {
        return (AbstractC20789k[]) LazyList.toArray(mo4362a((Object) null, (Class<?>) null), AbstractC20789k.class);
    }

    @Override // org.eclipse.jetty.server.AbstractC20790l
    /* renamed from: a */
    public AbstractC20789k[] mo4258a(Class<?> cls) {
        return (AbstractC20789k[]) LazyList.toArray(mo4362a((Object) null, cls), cls);
    }

    @Override // org.eclipse.jetty.server.AbstractC20790l
    /* renamed from: b */
    public <T extends AbstractC20789k> T mo4257b(Class<T> cls) {
        Object a = mo4362a((Object) null, (Class<?>) cls);
        if (a == null) {
            return null;
        }
        return (T) LazyList.get(a, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Object m4583a(AbstractC20789k kVar, Object obj, Class<AbstractC20789k> cls) {
        if (kVar == null) {
            return obj;
        }
        if (cls == null || cls.isAssignableFrom(kVar.getClass())) {
            obj = LazyList.add(obj, kVar);
        }
        if (kVar instanceof AbstractC20745b) {
            return ((AbstractC20745b) kVar).mo4362a(obj, cls);
        }
        if (!(kVar instanceof AbstractC20790l)) {
            return obj;
        }
        AbstractC20790l lVar = (AbstractC20790l) kVar;
        return LazyList.addArray(obj, cls == null ? lVar.mo4255r() : lVar.mo4258a(cls));
    }

    /* renamed from: a */
    public static <T extends AbstractC20790l> T m4582a(AbstractC20790l lVar, Class<T> cls, AbstractC20789k kVar) {
        AbstractC20789k[] a;
        if (!(lVar == null || kVar == null || (a = lVar.mo4258a(cls)) == null)) {
            for (AbstractC20789k kVar2 : a) {
                T t = (T) kVar2;
                AbstractC20789k[] a2 = t.mo4258a(kVar.getClass());
                if (a2 != null) {
                    for (AbstractC20789k kVar3 : a2) {
                        if (kVar3 == kVar) {
                            return t;
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        mo3495a(appendable);
        m3493a(appendable, str, m3489al(), C20976v.m2934a(mo4256p()));
    }
}
