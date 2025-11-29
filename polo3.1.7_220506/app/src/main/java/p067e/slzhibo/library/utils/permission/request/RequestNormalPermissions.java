package p067e.slzhibo.library.utils.permission.request;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p067e.slzhibo.library.utils.permission.PermissionX;
import p067e.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;

/* renamed from: e.t.a.i.l0.d.h */
/* loaded from: classes2.dex */
public class RequestNormalPermissions extends BaseTask {
    public RequestNormalPermissions(PermissionBuilder eVar) {
        super(eVar);
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    /* renamed from: a */
    public void mo1198a(List<String> list) {
        HashSet hashSet = new HashSet(this.f20265b.f20276i);
        hashSet.addAll(list);
        this.f20265b.m1201a(hashSet, this);
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    public void request() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f20265b.f20271d) {
            if (PermissionX.m1213a(this.f20265b.f20268a, str)) {
                this.f20265b.f20276i.add(str);
            } else {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            mo1207a();
            return;
        }
        PermissionBuilder eVar = this.f20265b;
        if (!eVar.f20274g || (eVar.f20282o == null && eVar.f20283p == null)) {
            PermissionBuilder eVar2 = this.f20265b;
            eVar2.m1201a(eVar2.f20271d, this);
            return;
        }
        PermissionBuilder eVar3 = this.f20265b;
        eVar3.f20274g = false;
        eVar3.f20277j.addAll(arrayList);
        PermissionBuilder eVar4 = this.f20265b;
        ExplainReasonCallbackWithBeforeParam bVar = eVar4.f20283p;
        if (bVar != null) {
            bVar.m1210a(this.f20266c, arrayList, true);
        } else {
            eVar4.f20282o.m1211a(this.f20266c, arrayList);
        }
    }
}
