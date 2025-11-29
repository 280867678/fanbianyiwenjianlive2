package tencent.p181f2;

import android.content.Context;
import java.io.InputStream;
import tencent.p085c2.Glide;
import tencent.p085c2.Registry;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p429n2.GlideUrl;
import tencent.p739x2.LibraryGlideModule;

/* renamed from: tencent.f2.a */
/* loaded from: classes.dex */
public final class OkHttpLibraryGlideModule extends LibraryGlideModule {
    @Override // tencent.p739x2.LibraryGlideModule, tencent.p739x2.RegistersComponents
    /* renamed from: b */
    public void mo1626b(Context context, Glide cVar, Registry hVar) {
        hVar.m9539j(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.C1827a());
    }
}
