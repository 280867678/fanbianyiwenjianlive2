package p067e.slzhibo.library.utils.permission.request;

import java.util.ArrayList;
import p067e.slzhibo.library.utils.permission.PermissionX;
import p067e.slzhibo.library.utils.permission.callback.RequestCallback;

/* renamed from: e.t.a.i.l0.d.a */
/* loaded from: classes2.dex */
public abstract class BaseTask implements ChainTask {

    /* renamed from: a */
    public ChainTask f20264a;

    /* renamed from: b */
    public PermissionBuilder f20265b;

    /* renamed from: c */
    public ExplainScope f20266c;

    /* renamed from: d */
    public ForwardScope f20267d;

    public BaseTask(PermissionBuilder eVar) {
        this.f20265b = eVar;
        this.f20266c = new ExplainScope(this.f20265b, this);
        this.f20267d = new ForwardScope(this.f20265b, this);
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    /* renamed from: a */
    public void mo1207a() {
        ChainTask bVar = this.f20264a;
        if (bVar != null) {
            bVar.request();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f20265b.f20277j);
        arrayList.addAll(this.f20265b.f20278k);
        arrayList.addAll(this.f20265b.f20272e);
        PermissionBuilder eVar = this.f20265b;
        if (eVar.f20273f) {
            if (PermissionX.m1213a(eVar.f20268a, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                this.f20265b.f20276i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            } else {
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        RequestCallback dVar = this.f20265b.f20281n;
        if (dVar != null) {
            dVar.mo1208a(arrayList.isEmpty(), new ArrayList(this.f20265b.f20276i), arrayList);
        }
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    /* renamed from: b */
    public ExplainScope mo1206b() {
        return this.f20266c;
    }

    @Override // p067e.p304t.p305a.p432i.p440l0.p442d.ChainTask
    /* renamed from: c */
    public ForwardScope mo1205c() {
        return this.f20267d;
    }
}
