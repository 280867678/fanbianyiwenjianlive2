package com;

import arm.aa;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ۢۢۢۖۖۖۖۢۢۖۢۢۖۢۢۢۖۢۢۢۢۖۖۢۖۢۢۢۢۖ */
/* renamed from: com.D */
/* loaded from: classes6.dex */
public final class C2016D {

    /* renamed from: a */
    public final Map<String, aa.a> f4003a = new HashMap();

    /* renamed from: b */
    public final C2015C f4004b = new C2015C();

    /* renamed from: a */
    public void m68470a(String str) {
        aa.a aVar;
        synchronized (this) {
            aVar = (C2014B) this.f4003a.get(str);
            if (aVar == null) {
                aVar = this.f4004b.m68472a();
                this.f4003a.put(str, aVar);
            }
            aVar.f4001b++;
        }
        aVar.f4000a.lock();
    }

    /* renamed from: b */
    public void m68469b(String str) {
        C2014B b;
        synchronized (this) {
            C2014B b2 = this.f4003a.get(str);
            C11458rl.m33503a(b2, "Argument must not be null");
            b = b2;
            if (b.f4001b >= 1) {
                int i = b.f4001b - 1;
                b.f4001b = i;
                if (i == 0) {
                    C2014B remove = this.f4003a.remove(str);
                    if (remove.equals(b)) {
                        this.f4004b.m68471a(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + b + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + b.f4001b);
            }
        }
        b.f4000a.unlock();
    }
}
