package f.a.a.c;

import com.taobao.tao.remotebusiness.b.e;
import f.a.a.d;
import f.b.c.e;
import f.c.c.j;
import f.c.d.h;
import f.c.d.i;

/* compiled from: CheckRequestParamBeforeFilter.java */
/* loaded from: classes.dex */
public final class a implements d {
    @Override // f.a.a.f
    public final String a() {
        return "mtopsdk.CheckRequestParamBeforeFilter";
    }

    @Override // f.a.a.d
    public final String b(e eVar) {
        i iVar;
        h hVar = eVar.b;
        j jVar = eVar.d;
        String str = eVar.h;
        String str2 = null;
        if (hVar == null) {
            str2 = "mtopRequest is invalid.mtopRequest=null";
            iVar = new i(f.c.j.a.ERRCODE_MTOPCONTEXT_INIT_ERROR, str2);
        } else if (!hVar.f()) {
            str2 = "mtopRequest is invalid. " + hVar.toString();
            iVar = new i(hVar.a(), hVar.e(), f.c.j.a.ERRCODE_MTOPCONTEXT_INIT_ERROR, str2);
        } else if (jVar == null) {
            str2 = "MtopNetworkProp is invalid.property=null";
            iVar = new i(hVar.a(), hVar.e(), f.c.j.a.ERRCODE_MTOPCONTEXT_INIT_ERROR, str2);
        } else {
            iVar = null;
        }
        eVar.c = iVar;
        if (f.b.c.d.c(str2) && f.b.c.e.a(e.a.ErrorEnable)) {
            f.b.c.e.b("mtopsdk.CheckRequestParamBeforeFilter", str, "[checkRequiredParam]" + str2);
        }
        if (hVar != null && f.b.c.e.a(e.a.DebugEnable)) {
            f.b.c.e.a("mtopsdk.CheckRequestParamBeforeFilter", str, "[checkRequiredParam]" + hVar.toString());
        }
        f.a.c.a.a(eVar);
        if (!f.c.f.e.m().i()) {
            f.b.c.e.d("mtopsdk.CheckRequestParamBeforeFilter", str, "[checkRequiredParam]MTOP SSL switch is false");
            eVar.d.f11493a = f.c.d.j.HTTP;
        }
        return iVar == null ? "CONTINUE" : "STOP";
    }
}
