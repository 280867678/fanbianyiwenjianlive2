package com;

import arm.we;
import com.alipay.sdk.util.C2794j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: ۖۖۢۖۖۢۖۢۢۢۢۖۖۖۖۖۢۢۢۢۢۢۢۢۖۢۖۢۖۖ */
/* renamed from: com.fh */
/* loaded from: classes6.dex */
public class C5134fh {

    /* renamed from: a */
    public final Set<we> f15149a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final List<we> f15150b = new ArrayList();

    /* renamed from: c */
    public boolean f15151c;

    /* renamed from: a */
    public boolean m52493a(AbstractC2398aR aRVar) {
        boolean z = true;
        if (aRVar == null) {
            return true;
        }
        boolean remove = this.f15149a.remove(aRVar);
        if (!this.f15150b.remove(aRVar) && !remove) {
            z = false;
        }
        if (z) {
            aRVar.clear();
        }
        return z;
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f15149a.size() + ", isPaused=" + this.f15151c + C2794j.f5766d;
    }
}
