package com.p232b;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* compiled from: SDKDBOperation.java */
/* renamed from: com.b.u */
/* loaded from: classes.dex */
public final class C2680u {

    /* renamed from: a */
    private C2674p f13330a;

    /* renamed from: b */
    private Context f13331b;

    public C2680u(Context context, boolean z) {
        this.f13331b = context;
        this.f13330a = m11612a(this.f13331b, z);
    }

    /* renamed from: a */
    private static C2674p m11612a(Context context, boolean z) {
        try {
            return new C2674p(context, C2674p.m11635a((Class<? extends AbstractC2673o>) C2679t.class));
        } catch (Throwable th) {
            if (!z) {
                C2664k.m11672b(th, "sd", "gdb");
            }
            return null;
        }
    }

    /* renamed from: a */
    public final List<C2651dn> m11613a() {
        try {
            return this.f13330a.m11629a(C2651dn.m11744g(), C2651dn.class, true);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public final void m11611a(C2651dn dnVar) {
        if (dnVar != null) {
            try {
                boolean z = false;
                if (this.f13330a == null) {
                    this.f13330a = m11612a(this.f13331b, false);
                }
                String a = C2651dn.m11753a(dnVar.m11754a());
                List b = this.f13330a.m11624b(a, C2651dn.class);
                if (!(b == null || b.size() == 0)) {
                    Iterator it2 = b.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((C2651dn) it2.next()).equals(dnVar)) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        this.f13330a.m11628a(a, dnVar);
                        return;
                    }
                    return;
                }
                this.f13330a.m11633a((C2674p) dnVar);
            } catch (Throwable th) {
                C2664k.m11672b(th, "sd", "it");
            }
        }
    }
}
