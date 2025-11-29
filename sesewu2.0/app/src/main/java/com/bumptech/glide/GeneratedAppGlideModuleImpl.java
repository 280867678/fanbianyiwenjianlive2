package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.qq.ssw.v2.core.glide.LJRGlideModel;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import tencent.p085c2.GeneratedRequestManagerFactory;
import tencent.p085c2.Glide;
import tencent.p085c2.GlideBuilder;
import tencent.p085c2.Registry;
import tencent.p181f2.OkHttpLibraryGlideModule;
import tencent.p708w2.RequestManagerRetriever;

/* loaded from: classes.dex */
public final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    public final LJRGlideModel f1391a = new LJRGlideModel();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.qq.ssw.v2.core.glide.LJRGlideModel");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.okhttp3.OkHttpLibraryGlideModule");
        }
    }

    @Override // tencent.p739x2.AppGlideModule, tencent.p739x2.AppliesOptions
    /* renamed from: a */
    public void mo1629a(Context context, GlideBuilder dVar) {
        this.f1391a.mo1629a(context, dVar);
    }

    @Override // tencent.p739x2.LibraryGlideModule, tencent.p739x2.RegistersComponents
    /* renamed from: b */
    public void mo1626b(Context context, Glide cVar, Registry hVar) {
        new OkHttpLibraryGlideModule().mo1626b(context, cVar, hVar);
        this.f1391a.mo1626b(context, cVar, hVar);
    }

    @Override // tencent.p739x2.AppGlideModule
    /* renamed from: c */
    public boolean mo1630c() {
        Objects.requireNonNull(this.f1391a);
        return true;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: d */
    public Set<Class<?>> mo12050d() {
        return Collections.emptySet();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* renamed from: e */
    public RequestManagerRetriever.AbstractC6044b mo12049e() {
        return new GeneratedRequestManagerFactory();
    }
}
