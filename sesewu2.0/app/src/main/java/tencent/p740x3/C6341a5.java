package tencent.p740x3;

import java.util.HashMap;
import java.util.Objects;

/* renamed from: tencent.x3.a5 */
/* loaded from: classes.dex */
public final class C6341a5 implements AbstractC6480k7<C6403f0> {
    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6403f0 f0Var) {
        Objects.requireNonNull(f0Var);
        HashMap hashMap = new HashMap();
        hashMap.put("fl.origin.attribute.version", null);
        if (hashMap.size() > 10) {
            int size = hashMap.size();
            C6483l1.m1574a(2, "OriginAttributeFrame", "MaxOriginParams exceeded: ".concat(String.valueOf(size)));
            hashMap.clear();
            hashMap.put("fl.parameter.limit.exceeded", String.valueOf(size));
        }
        C6555q2.m1529a().m1528b(new C6399e6(new C6412f6(null, hashMap)));
    }
}
