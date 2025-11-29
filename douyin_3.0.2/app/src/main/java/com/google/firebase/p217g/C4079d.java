package com.google.firebase.p217g;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.g.d */
/* loaded from: classes.dex */
public class C4079d {

    /* renamed from: b */
    private static volatile C4079d f23092b;

    /* renamed from: a */
    private final Set<AbstractC4080e> f23093a = new HashSet();

    C4079d() {
    }

    /* renamed from: a */
    public void m14099a(String str, String str2) {
        synchronized (this.f23093a) {
            this.f23093a.add(AbstractC4080e.m14096a(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Set<AbstractC4080e> m14100a() {
        Set<AbstractC4080e> unmodifiableSet;
        synchronized (this.f23093a) {
            unmodifiableSet = Collections.unmodifiableSet(this.f23093a);
        }
        return unmodifiableSet;
    }

    /* renamed from: b */
    public static C4079d m14098b() {
        C4079d dVar = f23092b;
        if (dVar == null) {
            synchronized (C4079d.class) {
                dVar = f23092b;
                if (dVar == null) {
                    dVar = new C4079d();
                    f23092b = dVar;
                }
            }
        }
        return dVar;
    }
}
