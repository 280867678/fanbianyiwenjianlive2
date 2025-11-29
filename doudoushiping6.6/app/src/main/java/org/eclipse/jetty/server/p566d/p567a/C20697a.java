package org.eclipse.jetty.server.p566d.p567a;

import org.eclipse.jetty.server.handler.AbstractC20745b;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.p569a.C20743a;
import org.eclipse.jetty.server.p566d.AbstractC20699c;
import org.eclipse.jetty.server.p566d.C20716i;

/* renamed from: org.eclipse.jetty.server.d.a.a */
/* loaded from: classes.dex */
public class C20697a extends C20743a {
    public C20697a(Object obj) {
        super(obj);
    }

    @Override // org.eclipse.jetty.server.handler.p569a.C20743a
    /* renamed from: a */
    public String mo4590a() {
        C20751d dVar;
        if (this._managed != null && (this._managed instanceof AbstractC20699c)) {
            String str = null;
            C20716i B = ((AbstractC20699c) this._managed).m4894B();
            if (!(B == null || (dVar = (C20751d) AbstractC20745b.m4582a(B.mo4259X_(), C20751d.class, B)) == null)) {
                str = m4589a(dVar);
            }
            if (str != null) {
                return str;
            }
        }
        return super.mo4590a();
    }
}
