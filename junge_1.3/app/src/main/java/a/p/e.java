package a.p;

import a.n.s;
import a.n.t;
import android.os.Bundle;
import java.util.UUID;

/* loaded from: classes.dex */
public final class e implements t {

    /* renamed from: b  reason: collision with root package name */
    public final i f1175b;

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f1176c;

    /* renamed from: d  reason: collision with root package name */
    public final UUID f1177d;

    /* renamed from: e  reason: collision with root package name */
    public g f1178e;

    public e(i iVar, Bundle bundle, g gVar) {
        this.f1177d = UUID.randomUUID();
        this.f1175b = iVar;
        this.f1176c = bundle;
        this.f1178e = gVar;
    }

    public e(UUID uuid, i iVar, Bundle bundle, g gVar) {
        this.f1177d = uuid;
        this.f1175b = iVar;
        this.f1176c = bundle;
        this.f1178e = gVar;
    }

    @Override // a.n.t
    public s h() {
        g gVar = this.f1178e;
        UUID uuid = this.f1177d;
        s sVar = gVar.f1188b.get(uuid);
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s();
        gVar.f1188b.put(uuid, sVar2);
        return sVar2;
    }
}
