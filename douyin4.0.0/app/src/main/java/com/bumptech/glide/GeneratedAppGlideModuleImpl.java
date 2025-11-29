package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.niming.framework.image.MyAppGlideModule;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    private final MyAppGlideModule f12907a = new MyAppGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.niming.framework.image.MyAppGlideModule");
        }
    }

    @Override // com.bumptech.glide.p139b.AppGlideModule, com.bumptech.glide.p139b.AppliesOptions
    /* renamed from: a */
    public void mo12037a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        this.f12907a.mo12037a(context, dVar);
    }

    @Override // com.bumptech.glide.p139b.LibraryGlideModule, com.bumptech.glide.p139b.RegistersComponents
    /* renamed from: a */
    public void mo12038a(@NonNull Context context, @NonNull Glide cVar, @NonNull Registry registry) {
        this.f12907a.mo12038a(context, cVar, registry);
    }

    @Override // com.bumptech.glide.p139b.AppGlideModule
    /* renamed from: c */
    public boolean mo12036c() {
        return this.f12907a.mo12036c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* renamed from: a */
    public Set<Class<?>> mo28765a() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: d */
    public GeneratedRequestManagerFactory mo28764b() {
        return new GeneratedRequestManagerFactory();
    }
}
