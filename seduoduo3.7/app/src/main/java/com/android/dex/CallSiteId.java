package com.android.dex;

import com.android.dex.util.Unsigned;

/* loaded from: classes.dex */
public class CallSiteId implements Comparable<CallSiteId> {

    /* renamed from: a */
    public final Dex f9088a;

    /* renamed from: b */
    public final int f9089b;

    /* renamed from: a */
    public int compareTo(CallSiteId callSiteId) {
        return Unsigned.m35146a(this.f9089b, callSiteId.f9089b);
    }

    public String toString() {
        Dex dex = this.f9088a;
        if (dex == null) {
            return String.valueOf(this.f9089b);
        }
        return dex.m35190c().get(this.f9089b).toString();
    }
}
