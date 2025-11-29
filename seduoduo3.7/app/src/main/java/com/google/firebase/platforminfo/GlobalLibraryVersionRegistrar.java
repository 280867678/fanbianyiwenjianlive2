package com.google.firebase.platforminfo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class GlobalLibraryVersionRegistrar {

    /* renamed from: a */
    public static volatile GlobalLibraryVersionRegistrar f27618a;

    /* renamed from: b */
    public final Set<LibraryVersion> f27619b = new HashSet();

    /* renamed from: a */
    public static GlobalLibraryVersionRegistrar m15467a() {
        GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar = f27618a;
        if (globalLibraryVersionRegistrar == null) {
            synchronized (GlobalLibraryVersionRegistrar.class) {
                globalLibraryVersionRegistrar = f27618a;
                if (globalLibraryVersionRegistrar == null) {
                    globalLibraryVersionRegistrar = new GlobalLibraryVersionRegistrar();
                    f27618a = globalLibraryVersionRegistrar;
                }
            }
        }
        return globalLibraryVersionRegistrar;
    }

    /* renamed from: b */
    public Set<LibraryVersion> m15466b() {
        Set<LibraryVersion> unmodifiableSet;
        synchronized (this.f27619b) {
            unmodifiableSet = Collections.unmodifiableSet(this.f27619b);
        }
        return unmodifiableSet;
    }
}
