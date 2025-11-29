package f.a.a.e;

import a.b.a.g0;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.fc.IFCComponent;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.b.e;
import f.a.a.b;
import f.a.a.d;
import f.b.c.e;
import f.c.d.i;
import f.c.g.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: FCDuplexFilter.java */
/* loaded from: classes.dex */
public final class c implements b, d {

    /* renamed from: a  reason: collision with root package name */
    private f f11417a = new f();

    @Override // f.a.a.f
    @g0
    public final String a() {
        return "mtopsdk.FCDuplexFilter";
    }

    @Override // f.a.a.b
    public final String a(e eVar) {
        i iVar = eVar.c;
        int i2 = iVar.i();
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.FCDuplexFilter", " [doAfter]response code " + i2);
        }
        Map<String, List<String>> f2 = iVar.f();
        if (f2 == null) {
            return "CONTINUE";
        }
        try {
            HashMap hashMap = new HashMap(f2);
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(eVar.a.e().f11558e).getInterface(IFCComponent.class);
            eVar.g.p0 = eVar.g.b();
            if (iFCComponent == null || !iFCComponent.needFCProcessOrNot(i2, hashMap, IFCComponent.ResponseHeaderType.KVL)) {
                eVar.g.q0 = eVar.g.b();
                return "CONTINUE";
            }
            eVar.g.q0 = eVar.g.b();
            MtopBusiness mtopBusiness = eVar.k;
            a aVar = eVar.a;
            com.taobao.tao.remotebusiness.c.a("ANTI").a(aVar, "", mtopBusiness);
            d dVar = new d(this, eVar, mtopBusiness, aVar, iVar);
            eVar.g.r0 = eVar.g.b();
            f.b.c.e.b("mtopsdk.FCDuplexFilter", "[IFCActionCallback]start process fc ", eVar.h);
            iFCComponent.processFCContent(i2, hashMap, dVar, IFCComponent.ResponseHeaderType.KVL);
            return "STOP";
        } catch (SecException e2) {
            f.b.c.e.b("mtopsdk.FCDuplexFilter", "[IFCActionCallback] fc component exception , err code = " + e2.getErrorCode());
            return "CONTINUE";
        }
    }

    @Override // f.a.a.d
    public final String b(com.taobao.tao.remotebusiness.b.e eVar) {
        f fVar = this.f11417a;
        if (fVar == null) {
            return "CONTINUE";
        }
        fVar.b(eVar);
        return "CONTINUE";
    }
}
