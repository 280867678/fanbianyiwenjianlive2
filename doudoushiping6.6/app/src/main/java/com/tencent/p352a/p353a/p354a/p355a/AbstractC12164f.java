package com.tencent.p352a.p353a.p354a.p355a;

import android.content.Context;

/* renamed from: com.tencent.a.a.a.a.f */
/* loaded from: classes5.dex */
public abstract class AbstractC12164f {

    /* renamed from: a */
    protected Context f41248a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC12164f(Context context) {
        this.f41248a = null;
        this.f41248a = context;
    }

    /* renamed from: a */
    public final void m31147a(C12161c cVar) {
        if (cVar != null) {
            String cVar2 = cVar.toString();
            if (mo31148a()) {
                mo31146a(C12166h.m31131g(cVar2));
            }
        }
    }

    /* renamed from: a */
    protected abstract void mo31146a(String str);

    /* renamed from: a */
    protected abstract boolean mo31148a();

    /* renamed from: b */
    protected abstract String mo31145b();

    /* renamed from: o */
    public final C12161c m31144o() {
        String f = mo31148a() ? C12166h.m31132f(mo31145b()) : null;
        if (f != null) {
            return C12161c.m31150e(f);
        }
        return null;
    }
}
