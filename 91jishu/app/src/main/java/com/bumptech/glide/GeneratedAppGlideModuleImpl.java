package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.integration.webp.C3451b;
import com.limit.cache.cache.CustomGlideModule;
import java.util.Collections;
import java.util.Set;
import p063c.p104h.p105a.p106a.p113f.C1579e;

/* loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    private final CustomGlideModule f13840a = new CustomGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.limit.cache.cache.CustomGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.webp.WebpGlideLibraryModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.github.penfeizhou.animation.glide.GlideAnimationModule");
        }
    }

    @Override // com.bumptech.glide.p289p.AbstractC3895c
    /* renamed from: a */
    public void mo7650a(Context context, ComponentCallbacks2C3436c componentCallbacks2C3436c, C3484j c3484j) {
        new C3451b().mo7650a(context, componentCallbacks2C3436c, c3484j);
        new C1579e().mo7650a(context, componentCallbacks2C3436c, c3484j);
        this.f13840a.mo7650a(context, componentCallbacks2C3436c, c3484j);
    }

    @Override // com.bumptech.glide.p289p.AbstractC3893a
    /* renamed from: b */
    public void mo7649b(Context context, C3438d c3438d) {
        this.f13840a.mo7649b(context, c3438d);
    }

    @Override // com.bumptech.glide.p289p.AbstractC3893a
    /* renamed from: c */
    public boolean mo7648c() {
        return this.f13840a.mo7648c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: d */
    public Set<Class<?>> mo14195d() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: f */
    public C3434a mo14194e() {
        return new C3434a();
    }
}
