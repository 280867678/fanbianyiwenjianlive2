package com.google.android.exoplayer2.util;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.me */
/* loaded from: classes6.dex */
public final class C1638me implements AbstractC1893tg<C1669n9> {
    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C1669n9 n9Var) {
        C1669n9 n9Var2 = n9Var;
        String str = n9Var2.OooO00o;
        String str2 = n9Var2.OooO0O0;
        Map map = n9Var2.OooO0OO;
        if (map == null) {
            map = new HashMap();
        }
        map.put("fl.origin.attribute.version", str2);
        if (map.size() > 10) {
            int size = map.size();
            C1779qa.OooOOO("OriginAttributeFrame", "MaxOriginParams exceeded: ".concat(String.valueOf(size)));
            map.clear();
            map.put("fl.parameter.limit.exceeded", String.valueOf(size));
        }
        C1208ac.OooO00o().OooO0O0(new C1784qf(new C1819rf(str, map)));
        C1779qa.OooO0OO(4, "OriginAttributeObserver", "Origin attribute name: " + n9Var2.OooO00o + ". Origin attribute version: " + n9Var2.OooO0O0 + ". Origin attribute params: " + n9Var2.OooO0OO);
    }
}
