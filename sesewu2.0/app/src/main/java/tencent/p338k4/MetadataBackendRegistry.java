package tencent.p338k4;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* renamed from: tencent.k4.k */
/* loaded from: classes.dex */
public class MetadataBackendRegistry implements BackendRegistry {

    /* renamed from: a */
    public final C2828a f12401a;

    /* renamed from: b */
    public final CreationContextFactory f12402b;

    /* renamed from: c */
    public final Map<String, TransportBackend> f12403c = new HashMap();

    /* compiled from: MetadataBackendRegistry.java */
    /* renamed from: tencent.k4.k$a */
    /* loaded from: classes.dex */
    public static class C2828a {

        /* renamed from: a */
        public final Context f12404a;

        /* renamed from: b */
        public Map<String, String> f12405b = null;

        public C2828a(Context context) {
            this.f12404a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public tencent.p338k4.BackendFactory m7495a(java.lang.String r15) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p338k4.MetadataBackendRegistry.C2828a.m7495a(java.lang.String):tencent.k4.d");
        }
    }

    public MetadataBackendRegistry(Context context, CreationContextFactory iVar) {
        C2828a aVar = new C2828a(context);
        this.f12401a = aVar;
        this.f12402b = iVar;
    }

    @Override // tencent.p338k4.BackendRegistry
    /* renamed from: b */
    public synchronized TransportBackend mo7496b(String str) {
        if (this.f12403c.containsKey(str)) {
            return this.f12403c.get(str);
        }
        BackendFactory a = this.f12401a.m7495a(str);
        if (a == null) {
            return null;
        }
        CreationContextFactory iVar = this.f12402b;
        TransportBackend create = a.create(new AutoValue_CreationContext(iVar.f12395a, iVar.f12396b, iVar.f12397c, str));
        this.f12403c.put(str, create);
        return create;
    }
}
