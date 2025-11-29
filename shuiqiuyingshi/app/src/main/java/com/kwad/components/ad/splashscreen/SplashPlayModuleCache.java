package com.kwad.components.ad.splashscreen;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class SplashPlayModuleCache {

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, WeakReference<com.kwad.components.ad.splashscreen.c.a>> f2329a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public enum Holder {
        INSTANCE;
        
        private SplashPlayModuleCache mInstance = new SplashPlayModuleCache((byte) 0);

        Holder() {
        }

        final SplashPlayModuleCache getInstance() {
            return this.mInstance;
        }
    }

    private SplashPlayModuleCache() {
        this.f2329a = new HashMap<>(1);
    }

    /* synthetic */ SplashPlayModuleCache(byte b2) {
        this();
    }

    public static SplashPlayModuleCache a() {
        return Holder.INSTANCE.getInstance();
    }

    public final com.kwad.components.ad.splashscreen.c.a a(String str) {
        WeakReference<com.kwad.components.ad.splashscreen.c.a> weakReference = this.f2329a.get(str);
        if (weakReference != null) {
            com.kwad.components.ad.splashscreen.c.a aVar = weakReference.get();
            if (aVar != null) {
                return aVar;
            }
            this.f2329a.remove(str);
        }
        return null;
    }

    public final void a(String str, com.kwad.components.ad.splashscreen.c.a aVar) {
        this.f2329a.put(str, new WeakReference<>(aVar));
    }
}
