package org.eclipse.jetty.util.p572a;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.p572a.C20859a;
import org.seamless.xhtml.XHTML;

/* renamed from: org.eclipse.jetty.util.a.b */
/* loaded from: classes.dex */
public class C20870b implements C20859a.AbstractC20863c {
    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public void mo3501a(Object obj, C20859a.AbstractC20866f fVar) {
        fVar.mo3534a((Class) obj.getClass());
        fVar.mo3530a("list", ((Collection) obj).toArray());
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public Object mo3500a(Map map) {
        try {
            Collection collection = (Collection) C20958m.m3064a(getClass(), (String) map.get(XHTML.ATTR.CLASS)).newInstance();
            Collections.addAll(collection, (Object[]) map.get("list"));
            return collection;
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new RuntimeException(e);
        }
    }
}
