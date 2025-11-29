package com.amap.api.p215b.p216a;

import android.content.Context;
import java.util.List;

/* compiled from: SDKDBOperation.java */
/* renamed from: com.amap.api.b.a.ao */
/* loaded from: classes.dex */
public class C2241ao {

    /* renamed from: a */
    private C2236aj f11013a;

    /* renamed from: b */
    private Context f11014b;

    public C2241ao(Context context, boolean z) {
        this.f11014b = context;
        this.f11013a = m13599a(this.f11014b, z);
    }

    /* renamed from: a */
    private C2236aj m13599a(Context context, boolean z) {
        try {
            return new C2236aj(context, C2236aj.m13621a((Class<? extends AbstractC2235ai>) C2240an.class));
        } catch (Throwable th) {
            if (!z) {
                C2226ae.m13664c(th, "sd", "gdb");
            }
            return null;
        }
    }

    /* renamed from: a */
    public void m13598a(C2366r rVar) {
        if (rVar != null) {
            try {
                if (this.f11013a == null) {
                    this.f11013a = m13599a(this.f11014b, false);
                }
                String a = C2366r.m13115a(rVar.m13116a());
                List<C2366r> b = this.f11013a.m13606b(a, C2366r.class);
                if (!(b == null || b.size() == 0)) {
                    if (m13597a(b, rVar)) {
                        this.f11013a.m13612a(a, rVar);
                        return;
                    }
                    return;
                }
                this.f11013a.m13619a((C2236aj) rVar);
            } catch (Throwable th) {
                C2226ae.m13664c(th, "sd", "it");
            }
        }
    }

    /* renamed from: a */
    private boolean m13597a(List<C2366r> list, C2366r rVar) {
        for (C2366r rVar2 : list) {
            if (rVar2.equals(rVar)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public List<C2366r> m13600a() {
        try {
            return this.f11013a.m13613a(C2366r.m13106g(), C2366r.class, true);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
