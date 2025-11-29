package org.eclipse.jetty.server.handler.p569a;

import java.io.IOException;
import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.handler.AbstractC20742a;
import org.eclipse.jetty.server.handler.AbstractC20745b;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.slf4j.AbstractC21529c;

/* renamed from: org.eclipse.jetty.server.handler.a.a */
/* loaded from: classes.dex */
public class C20743a extends ObjectMBean {

    /* renamed from: a */
    private static final AbstractC20904e f64483a = C20902d.m3444a(C20743a.class);

    public C20743a(Object obj) {
        super(obj);
    }

    /* renamed from: a */
    public String mo4590a() {
        AbstractC20742a aVar;
        C20810w X_;
        C20751d dVar;
        if (this._managed != null) {
            String str = null;
            if (this._managed instanceof C20751d) {
                return null;
            }
            if (!(!(this._managed instanceof AbstractC20742a) || (X_ = (aVar = (AbstractC20742a) this._managed).mo4259X_()) == null || (dVar = (C20751d) AbstractC20745b.m4582a(X_, C20751d.class, aVar)) == null)) {
                str = m4589a(dVar);
            }
            if (str != null) {
                return str;
            }
        }
        return C20743a.super.getObjectContextBasis();
    }

    /* renamed from: b */
    public String m4588b() {
        if (this._managed != null) {
            String str = null;
            if (this._managed instanceof C20751d) {
                str = m4589a((C20751d) this._managed);
            }
            if (str != null) {
                return str;
            }
        }
        return C20743a.super.getObjectNameBasis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public String m4589a(C20751d dVar) {
        String str;
        if (dVar.m4461k() == null || dVar.m4461k().length() <= 0) {
            str = null;
        } else {
            int lastIndexOf = dVar.m4461k().lastIndexOf(47);
            str = lastIndexOf < 0 ? dVar.m4461k() : dVar.m4461k().substring(lastIndexOf + 1);
            if (str == null || str.length() == 0) {
                str = AbstractC21529c.f66674a;
            }
        }
        if (str != null || dVar.m4449y() == null) {
            return str;
        }
        try {
            return dVar.m4449y().mo3323e() != null ? dVar.m4449y().mo3323e().getName() : str;
        } catch (IOException e) {
            f64483a.mo3390d(e);
            return dVar.m4449y().mo3318l();
        }
    }
}
