package com;

import arm.ia;
import arm.j7;
import arm.wf;
import arm.y;

/* compiled from: ۖۖۖۢۢۢۖۖۢۢۢۢۢۢۢۖۖۢۖۖۢۢۖۖۖۖۢۢۖۢ */
/* renamed from: com.gu */
/* loaded from: classes6.dex */
public class C7492gu {

    /* renamed from: a */
    public final wf<j7, String> f24990a = new C4594el(1000);

    /* renamed from: b */
    public final y<ia.b> f24991b = C2038Z.m68432a(10, new C7490gs(this));

    /* renamed from: a */
    public String m45066a(AbstractC4545dz dzVar) {
        String str;
        synchronized (this.f24990a) {
            str = (String) this.f24990a.m55366a(dzVar);
        }
        if (str == null) {
            Object a = this.f24991b.m44028a();
            C11458rl.m33503a(a, "Argument must not be null");
            C7491gt gtVar = (C7491gt) a;
            try {
                dzVar.mo33573a(gtVar.f24988a);
                str = C12065tH.m31483a(gtVar.f24988a.digest());
            } finally {
                this.f24991b.m44027a(gtVar);
            }
        }
        synchronized (this.f24990a) {
            this.f24990a.m55363b(dzVar, str);
        }
        return str;
    }
}
