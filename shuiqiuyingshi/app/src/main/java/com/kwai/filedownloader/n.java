package com.kwai.filedownloader;

import android.content.Context;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.filedownloader.services.FileDownloadServiceProxy;
import com.kwai.filedownloader.services.e;

/* loaded from: classes6.dex */
public final class n implements u {

    /* renamed from: a */
    private final u f3936a;

    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        private static final n f3937a = new n((byte) 0);
    }

    private n() {
        this.f3936a = com.kwai.filedownloader.e.e.a().d ? new o() : new p(((com.kwad.sdk.service.kwai.e) ServiceProvider.a(com.kwad.sdk.service.kwai.e.class)).a(FileDownloadServiceProxy.SeparateProcessServiceProxy.class));
    }

    /* synthetic */ n(byte b2) {
        this();
    }

    public static n a() {
        return a.f3937a;
    }

    public static e.a b() {
        if (a().f3936a instanceof o) {
            return (e.a) a().f3936a;
        }
        return null;
    }

    @Override // com.kwai.filedownloader.u
    public final void a(Context context) {
        this.f3936a.a(context);
    }

    @Override // com.kwai.filedownloader.u
    public final boolean a(int i) {
        return this.f3936a.a(i);
    }

    @Override // com.kwai.filedownloader.u
    public final boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwai.filedownloader.c.b bVar, boolean z3) {
        return this.f3936a.a(str, str2, z, i, i2, i3, z2, bVar, z3);
    }

    @Override // com.kwai.filedownloader.u
    public final byte b(int i) {
        return this.f3936a.b(i);
    }

    @Override // com.kwai.filedownloader.u
    public final boolean c() {
        return this.f3936a.c();
    }

    @Override // com.kwai.filedownloader.u
    public final boolean c(int i) {
        return this.f3936a.c(i);
    }
}
