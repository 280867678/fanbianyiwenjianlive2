package tencent.p558r7;

import java.util.LinkedHashMap;
import tencent.p465o7.C3865n3;
import tencent.p465o7.C3997w0;
import tencent.p643u.C5538f;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.x4 */
/* loaded from: classes.dex */
public final class C5045x4 extends C5538f {

    /* renamed from: i */
    public final /* synthetic */ C4769a5 f19531i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5045x4(C4769a5 a5Var) {
        super(20);
        this.f19531i = a5Var;
    }

    @Override // tencent.p643u.C5538f
    /* renamed from: a */
    public final Object mo3254a(Object obj) {
        LinkedHashMap linkedHashMap;
        String str = (String) obj;
        C5817h0.m2436n(str);
        C4769a5 a5Var = this.f19531i;
        a5Var.m3916i();
        C5817h0.m2436n(str);
        if (!a5Var.m4366v(str)) {
            return null;
        }
        if (!a5Var.f18648h.containsKey(str) || a5Var.f18648h.get(str) == null) {
            a5Var.m4374n(str);
        } else {
            a5Var.m4373o(str, (C3865n3) a5Var.f18648h.get(str));
        }
        C5538f fVar = a5Var.f18650j;
        synchronized (fVar) {
            linkedHashMap = new LinkedHashMap(fVar.f20909a);
        }
        return (C3997w0) linkedHashMap.get(str);
    }
}
