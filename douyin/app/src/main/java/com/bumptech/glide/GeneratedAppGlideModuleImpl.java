package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.niming.framework.image.MyAppGlideModule;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a  reason: collision with root package name */
    private final MyAppGlideModule f3656a = new MyAppGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.niming.framework.image.MyAppGlideModule");
        }
    }

    @Override // com.bumptech.glide.l.a, com.bumptech.glide.l.b
    public void a(@NonNull Context context, @NonNull d dVar) {
        this.f3656a.a(context, dVar);
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public Set<Class<?>> b() {
        return Collections.emptySet();
    }

    @Override // com.bumptech.glide.l.d, com.bumptech.glide.l.f
    public void a(@NonNull Context context, @NonNull c cVar, @NonNull Registry registry) {
        this.f3656a.a(context, cVar, registry);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public a c() {
        return new a();
    }

    @Override // com.bumptech.glide.l.a
    public boolean a() {
        return this.f3656a.a();
    }
}
