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
    private final MyAppGlideModule f11163a = new MyAppGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.niming.framework.image.MyAppGlideModule");
        }
    }

    @Override // com.bumptech.glide.p132b.AppGlideModule, com.bumptech.glide.p132b.AppliesOptions
    /* renamed from: a */
    public void mo9657a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        this.f11163a.mo9657a(context, dVar);
    }

    @Override // com.bumptech.glide.p132b.LibraryGlideModule, com.bumptech.glide.p132b.RegistersComponents
    /* renamed from: a */
    public void mo9658a(@NonNull Context context, @NonNull Glide cVar, @NonNull Registry registry) {
        this.f11163a.mo9658a(context, cVar, registry);
    }

    @Override // com.bumptech.glide.p132b.AppGlideModule
    /* renamed from: c */
    public boolean mo9656c() {
        return this.f11163a.mo9656c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* renamed from: a */
    public Set<Class<?>> mo25632a() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: d */
    public GeneratedRequestManagerFactory mo25631b() {
        return new GeneratedRequestManagerFactory();
    }
}
