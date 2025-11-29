package f.a.a.e;

import com.taobao.tao.remotebusiness.b.e;
import f.a.a.b;
import f.a.a.d;
import f.a.c.a;
import f.b.c.e;
import f.c.c.j;
import f.c.d.h;
import f.c.d.i;

/* compiled from: FlowLimitDuplexFilter.java */
/* loaded from: classes.dex */
public final class f implements b, d {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.FlowLimitDuplexFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        i iVar = eVar.c;
        if (420 != iVar.i()) {
            return "CONTINUE";
        }
        String c2 = eVar.b.c();
        f.c.b.b.a(c2, f.c.f.d.a(), 0L);
        a.a(iVar);
        if (f.b.c.d.a(iVar.l())) {
            eVar.c.b(f.c.j.a.ERRCODE_API_FLOW_LIMIT_LOCKED);
            eVar.c.c(f.c.j.a.ERRMSG_API_FLOW_LIMIT_LOCKED);
        }
        if (f.b.c.e.a(e.a.WarnEnable)) {
            String str = eVar.h;
            f.b.c.e.d("mtopsdk.FlowLimitDuplexFilter", str, "[doAfter] execute FlowLimitDuplexFilter apiKey=" + c2 + " ,retCode=" + iVar.l());
        }
        a.a(eVar);
        return "STOP";
    }

    @Override // f.a.a.d
    public final String b(com.taobao.tao.remotebusiness.b.e eVar) {
        j jVar = eVar.d;
        if (jVar != null && jVar.V) {
            return "CONTINUE";
        }
        h hVar = eVar.b;
        String c2 = hVar.c();
        if (f.b.c.b.apiWhiteList.contains(c2) || !f.c.b.b.a(c2, f.c.f.d.a())) {
            return "CONTINUE";
        }
        eVar.c = new i(hVar.a(), hVar.e(), f.c.j.a.ERRCODE_API_FLOW_LIMIT_LOCKED, f.c.j.a.ERRMSG_API_FLOW_LIMIT_LOCKED);
        if (f.b.c.e.a(e.a.WarnEnable)) {
            String str = eVar.h;
            f.b.c.e.d("mtopsdk.FlowLimitDuplexFilter", str, "[doBefore] execute FlowLimitDuplexFilter apiKey=" + c2);
        }
        a.a(eVar);
        return "STOP";
    }
}
