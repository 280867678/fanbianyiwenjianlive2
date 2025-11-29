package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.integration.webp.C3524b;
import com.limit.cache.cache.CustomGlideModule;
import java.util.Collections;
import java.util.Set;
import p063c.p106i.p107a.p108a.p115f.C1603e;

/* loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    private final CustomGlideModule f14013a = new CustomGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.limit.cache.cache.CustomGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.webp.WebpGlideLibraryModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.github.penfeizhou.animation.glide.GlideAnimationModule");
        }
    }

    @Override // com.bumptech.glide.p294p.AbstractC3968c
    /* renamed from: a */
    public void mo8466a(Context context, ComponentCallbacks2C3509c componentCallbacks2C3509c, C3557j c3557j) {
        new C3524b().mo8466a(context, componentCallbacks2C3509c, c3557j);
        new C1603e().mo8466a(context, componentCallbacks2C3509c, c3557j);
        this.f14013a.mo8466a(context, componentCallbacks2C3509c, c3557j);
    }

    @Override // com.bumptech.glide.p294p.AbstractC3966a
    /* renamed from: b */
    public void mo8465b(Context context, C3511d c3511d) {
        this.f14013a.mo8465b(context, c3511d);
    }

    @Override // com.bumptech.glide.p294p.AbstractC3966a
    /* renamed from: c */
    public boolean mo8464c() {
        return this.f14013a.mo8464c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: d */
    public Set<Class<?>> mo15106d() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: f */
    public C3507a mo15105e() {
        return new C3507a();
    }
}
