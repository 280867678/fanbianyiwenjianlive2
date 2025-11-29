package com.google.android.exoplayer2.util;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.z8 */
/* loaded from: classes6.dex */
public final class C2103z8 {
    public Map<EnumC1205a9, String> OooO00o;
    public boolean OooO0O0;

    public C2103z8() {
        this.OooO00o = new HashMap();
    }

    public final Map<EnumC1205a9, String> OooO00o() {
        return this.OooO00o;
    }

    public final void OooO0O0(EnumC1205a9 a9Var, String str) {
        this.OooO00o.put(a9Var, str);
    }

    public final C2103z8 OooO0OO() {
        return new C2103z8(Collections.unmodifiableMap(this.OooO00o), this.OooO0O0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.OooO00o);
        sb.append(this.OooO0O0);
        return sb.toString();
    }

    public C2103z8(Map<EnumC1205a9, String> map, boolean z) {
        this.OooO00o = map;
        this.OooO0O0 = z;
    }
}
