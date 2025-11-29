package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.integration.webp.C3433b;
import com.limit.cache.cache.CustomGlideModule;
import java.util.Collections;
import java.util.Set;
import p063c.p104h.p105a.p106a.p113f.C1561e;

/* loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    private final CustomGlideModule f13834a = new CustomGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.limit.cache.cache.CustomGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.webp.WebpGlideLibraryModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.github.penfeizhou.animation.glide.GlideAnimationModule");
        }
    }

    @Override // com.bumptech.glide.p290p.AbstractC3877c
    /* renamed from: a */
    public void mo6936a(Context context, ComponentCallbacks2C3418c componentCallbacks2C3418c, C3466j c3466j) {
        new C3433b().mo6936a(context, componentCallbacks2C3418c, c3466j);
        new C1561e().mo6936a(context, componentCallbacks2C3418c, c3466j);
        this.f13834a.mo6936a(context, componentCallbacks2C3418c, c3466j);
    }

    @Override // com.bumptech.glide.p290p.AbstractC3875a
    /* renamed from: b */
    public void mo12708b(Context context, C3420d c3420d) {
        this.f13834a.mo12708b(context, c3420d);
    }

    @Override // com.bumptech.glide.p290p.AbstractC3875a
    /* renamed from: c */
    public boolean mo12709c() {
        return this.f13834a.mo12709c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: d */
    public Set<Class<?>> mo12706d() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: f */
    public C3416a mo12707e() {
        return new C3416a();
    }
}
