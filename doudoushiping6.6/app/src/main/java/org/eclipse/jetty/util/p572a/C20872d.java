package org.eclipse.jetty.util.p572a;

import java.lang.reflect.Method;
import java.util.Map;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.p572a.C20859a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.seamless.xhtml.XHTML;

/* renamed from: org.eclipse.jetty.util.a.d */
/* loaded from: classes.dex */
public class C20872d implements C20859a.AbstractC20863c {

    /* renamed from: a */
    private static final AbstractC20904e f65031a = C20902d.m3444a(C20872d.class);

    /* renamed from: b */
    private boolean f65032b;

    /* renamed from: c */
    private Method f65033c;

    public C20872d() {
        this(false);
    }

    public C20872d(boolean z) {
        try {
            this.f65033c = C20958m.m3064a(getClass(), "java.lang.Enum").getMethod("valueOf", Class.class, String.class);
            this.f65032b = z;
        } catch (Exception e) {
            throw new RuntimeException("!Enums", e);
        }
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public Object mo3500a(Map map) {
        if (this.f65032b) {
            try {
                return this.f65033c.invoke(null, C20958m.m3064a(getClass(), (String) map.get(XHTML.ATTR.CLASS)), map.get("value"));
            } catch (Exception e) {
                f65031a.mo3407a(e);
                return null;
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public void mo3501a(Object obj, C20859a.AbstractC20866f fVar) {
        if (this.f65032b) {
            fVar.mo3534a((Class) obj.getClass());
            fVar.mo3530a("value", ((Enum) obj).name());
            return;
        }
        fVar.mo3533a(((Enum) obj).name());
    }
}
