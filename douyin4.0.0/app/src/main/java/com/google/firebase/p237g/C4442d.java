package com.google.firebase.p237g;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.g.d */
/* loaded from: classes2.dex */
public class C4442d {

    /* renamed from: b */
    private static volatile C4442d f25118b;

    /* renamed from: a */
    private final Set<AbstractC4443e> f25119a = new HashSet();

    C4442d() {
    }

    /* renamed from: a */
    public void m16684a(String str, String str2) {
        synchronized (this.f25119a) {
            this.f25119a.add(AbstractC4443e.m16681a(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Set<AbstractC4443e> m16685a() {
        Set<AbstractC4443e> unmodifiableSet;
        synchronized (this.f25119a) {
            unmodifiableSet = Collections.unmodifiableSet(this.f25119a);
        }
        return unmodifiableSet;
    }

    /* renamed from: b */
    public static C4442d m16683b() {
        C4442d dVar = f25118b;
        if (dVar == null) {
            synchronized (C4442d.class) {
                dVar = f25118b;
                if (dVar == null) {
                    dVar = new C4442d();
                    f25118b = dVar;
                }
            }
        }
        return dVar;
    }
}
