package f.a.a.a;

import f.a.a.b;
import f.b.c.d;
import f.c.c.j;
import f.c.d.i;

/* compiled from: TimeCalibrationAfterFilter.java */
/* loaded from: classes.dex */
public final class e implements b {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.TimeCalibrationAfterFilter";
    }

    @Override // f.a.a.b
    public final String a(com.taobao.tao.remotebusiness.b.e eVar) {
        i iVar = eVar.c;
        j jVar = eVar.d;
        if (!iVar.t() || jVar.f11502j) {
            return "CONTINUE";
        }
        jVar.f11502j = true;
        jVar.t = true;
        try {
            String a2 = com.taobao.tao.remotebusiness.b.a(iVar.f(), "x-systime");
            if (!d.c(a2)) {
                return "CONTINUE";
            }
            mtopsdk.xstate.b.c("t_offset", String.valueOf(Long.parseLong(a2) - (System.currentTimeMillis() / 1000)));
            f.a.b.b bVar = eVar.a.e().L;
            if (bVar == null) {
                return "CONTINUE";
            }
            new f.a.a.c.d(null);
            bVar.a("mtopsdk.ProtocolParamBuilderBeforeFilter", eVar);
            return "STOP";
        } catch (Exception e2) {
            f.b.c.e.a("mtopsdk.TimeCalibrationAfterFilter", eVar.h, "parse x-systime from mtop response header error", e2);
            return "CONTINUE";
        }
    }
}
