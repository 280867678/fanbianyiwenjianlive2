package f.a.a.a;

import com.taobao.tao.remotebusiness.b.e;
import f.a.a.b;
import f.b.c.e;
import f.c.c.a;
import f.c.d.i;

/* compiled from: NetworkErrorAfterFilter.java */
/* loaded from: classes.dex */
public final class d implements b {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.NetworkErrorAfterFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        i iVar = eVar.c;
        if (iVar.i() >= 0) {
            return "CONTINUE";
        }
        a aVar = eVar.f;
        if (aVar == null || aVar.b() == null || !(eVar.f.b() instanceof f.d.b) || !((f.d.b) eVar.f.b()).a(iVar.i())) {
            iVar.b(f.c.j.a.ERRCODE_NETWORK_ERROR);
            iVar.c(f.c.j.a.ERRMSG_NETWORK_ERROR);
        } else {
            iVar.b(f.c.j.a.ERRCODE_NO_NETWORK);
            iVar.c(f.c.j.a.ERRMSG_NO_NETWORK);
        }
        if (f.b.c.e.a(e.a.ErrorEnable)) {
            StringBuilder sb = new StringBuilder((int) e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
            sb.append("api=");
            sb.append(iVar.a());
            sb.append(",v=");
            sb.append(iVar.o());
            sb.append(",retCode =");
            sb.append(iVar.l());
            sb.append(",responseCode =");
            sb.append(iVar.i());
            sb.append(",responseHeader=");
            sb.append(iVar.f());
            f.b.c.e.b("mtopsdk.NetworkErrorAfterFilter", eVar.h, sb.toString());
        }
        f.a.c.a.a(eVar);
        return "STOP";
    }
}
