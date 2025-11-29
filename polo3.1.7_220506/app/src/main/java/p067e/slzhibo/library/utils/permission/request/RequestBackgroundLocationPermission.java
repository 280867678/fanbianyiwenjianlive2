package p067e.slzhibo.library.utils.permission.request;

import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.utils.permission.PermissionX;
import p067e.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;

/* renamed from: e.t.a.i.l0.d.f */
/* loaded from: classes2.dex */
public class RequestBackgroundLocationPermission extends BaseTask {
    public RequestBackgroundLocationPermission(PermissionBuilder eVar) {
        super(eVar);
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    /* renamed from: a */
    public void mo1198a(List<String> list) {
        this.f20265b.m1202a(this);
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    public void request() {
        PermissionBuilder eVar = this.f20265b;
        if (eVar.f20273f) {
            boolean a = PermissionX.m1213a(eVar.f20268a, "android.permission.ACCESS_FINE_LOCATION");
            boolean a2 = PermissionX.m1213a(this.f20265b.f20268a, "android.permission.ACCESS_COARSE_LOCATION");
            if (a || a2) {
                PermissionBuilder eVar2 = this.f20265b;
                if (eVar2.f20282o == null && eVar2.f20283p == null) {
                    mo1198a(null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                PermissionBuilder eVar3 = this.f20265b;
                ExplainReasonCallbackWithBeforeParam bVar = eVar3.f20283p;
                if (bVar != null) {
                    bVar.m1210a(this.f20266c, arrayList, true);
                    return;
                } else {
                    eVar3.f20282o.m1211a(this.f20266c, arrayList);
                    return;
                }
            }
        }
        mo1207a();
    }
}
