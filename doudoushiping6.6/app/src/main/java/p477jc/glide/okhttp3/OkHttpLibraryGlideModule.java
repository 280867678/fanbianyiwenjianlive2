package p477jc.glide.okhttp3;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import java.io.InputStream;
import p477jc.glide.Glide;
import p477jc.glide.Registry;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.module.LibraryGlideModule;
import p477jc.glide.okhttp3.OkHttpUrlLoader;

/* renamed from: jc.glide.okhttp3.OkHttpLibraryGlideModule */
/* loaded from: classes.dex */
public final class OkHttpLibraryGlideModule extends LibraryGlideModule {
    @Override // p477jc.glide.module.LibraryGlideModule, p477jc.glide.module.RegistersComponents
    public void registerComponents(@AbstractC0208af Context context, @AbstractC0208af Glide glide, @AbstractC0208af Registry registry) {
        registry.replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory());
    }
}
