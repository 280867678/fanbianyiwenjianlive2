package com.google.firebase.o;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static volatile d f7176b;

    /* renamed from: a  reason: collision with root package name */
    private final Set<e> f7177a = new HashSet();

    d() {
    }

    public static d b() {
        d dVar = f7176b;
        if (dVar == null) {
            synchronized (d.class) {
                dVar = f7176b;
                if (dVar == null) {
                    dVar = new d();
                    f7176b = dVar;
                }
            }
        }
        return dVar;
    }

    public void a(String str, String str2) {
        synchronized (this.f7177a) {
            this.f7177a.add(e.a(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<e> a() {
        Set<e> unmodifiableSet;
        synchronized (this.f7177a) {
            unmodifiableSet = Collections.unmodifiableSet(this.f7177a);
        }
        return unmodifiableSet;
    }
}
