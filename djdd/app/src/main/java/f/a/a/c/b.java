package f.a.a.c;

import com.taobao.tao.remotebusiness.b.e;
import f.a.a.d;
import f.c.d.i;
import f.c.j.a;
import f.d.c;
import java.util.HashMap;

/* compiled from: ExecuteCallBeforeFilter.java */
/* loaded from: classes.dex */
public final class b implements d {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.ExecuteCallBeforeFilter";
    }

    @Override // f.a.a.d
    public final String b(e eVar) {
        try {
            if (f.c.i.b.a() != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("key_data_request", eVar.b.d());
                hashMap.put("key_data_seq", eVar.h);
                f.c.i.b.a();
            }
            eVar.g.E = eVar.g.b();
            c.a aVar = eVar.a.e().K;
            if (aVar == null) {
                String str = eVar.h;
                f.b.c.e.b("mtopsdk.ExecuteCallBeforeFilter", str, "call Factory of mtopInstance is null.instanceId=" + eVar.a.d());
                i iVar = new i(a.ERRCODE_MTOP_MISS_CALL_FACTORY, a.ERRMSG_MTOP_MISS_CALL_FACTORY);
                iVar.a(eVar.b.a());
                iVar.d(eVar.b.e());
                eVar.c = iVar;
                f.a.c.a.a(eVar);
                return "STOP";
            }
            c a2 = aVar.a(eVar.j);
            a2.a(new f.c.h.c(eVar));
            if (eVar.f == null) {
                return "CONTINUE";
            }
            eVar.f.a(a2);
            return "CONTINUE";
        } catch (Exception e2) {
            f.b.c.e.a("mtopsdk.ExecuteCallBeforeFilter", eVar.h, "invoke call.enqueue of mtopInstance error,apiKey=" + eVar.b.c(), e2);
            return "STOP";
        }
    }
}
