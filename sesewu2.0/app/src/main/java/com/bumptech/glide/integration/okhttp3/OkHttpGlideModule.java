package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import java.io.InputStream;
import tencent.p085c2.Glide;
import tencent.p085c2.GlideBuilder;
import tencent.p085c2.Registry;
import tencent.p181f2.OkHttpUrlLoader;
import tencent.p429n2.GlideUrl;
import tencent.p739x2.GlideModule;

@Deprecated
/* loaded from: classes.dex */
public class OkHttpGlideModule implements GlideModule {
    @Override // tencent.p739x2.AppliesOptions
    /* renamed from: a */
    public void mo1629a(Context context, GlideBuilder dVar) {
    }

    @Override // tencent.p739x2.RegistersComponents
    /* renamed from: b */
    public void mo1626b(Context context, Glide cVar, Registry hVar) {
        hVar.m9539j(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.C1827a());
    }
}
