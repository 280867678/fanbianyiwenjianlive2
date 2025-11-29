package f.a.a.a;

import com.taobao.tao.remotebusiness.b.e;
import f.a.a.b;
import f.c.d.i;

/* compiled from: BusinessErrorAfterFilter.java */
/* loaded from: classes.dex */
public final class a implements b {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.BusinessErrorAfterFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        i iVar = eVar.c;
        iVar.i();
        if (iVar.b() == null) {
            iVar.b(f.c.j.a.ERRCODE_JSONDATA_BLANK);
            iVar.c(f.c.j.a.ERRMSG_JSONDATA_BLANK);
            f.a.c.a.a(eVar);
            return "STOP";
        }
        f.a.c.a.a(iVar);
        return "CONTINUE";
    }
}
