package com.kwai.filedownloader;

import android.content.Context;
import android.content.Intent;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.kwai.filedownloader.services.FileDownloadServiceProxy;
import com.kwai.filedownloader.services.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class o implements e.a, u {

    /* renamed from: a  reason: collision with root package name */
    private static Class<?> f3938a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<Runnable> f3939b = new ArrayList<>();
    private com.kwai.filedownloader.services.e c;

    private void a(Context context, Runnable runnable) {
        context.startService(new Intent(context, b()));
    }

    private static Class<?> b() {
        if (f3938a == null) {
            f3938a = ((com.kwad.sdk.service.kwai.e) ServiceProvider.a(com.kwad.sdk.service.kwai.e.class)).a(FileDownloadServiceProxy.SharedMainProcessServiceProxy.class);
        }
        return f3938a;
    }

    @Override // com.kwai.filedownloader.services.e.a
    public final void a() {
        this.c = null;
        f.a().b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, b()));
    }

    @Override // com.kwai.filedownloader.u
    public final void a(Context context) {
        a(context, null);
    }

    @Override // com.kwai.filedownloader.services.e.a
    public final void a(com.kwai.filedownloader.services.e eVar) {
        this.c = eVar;
        this.f3939b.clear();
        for (Runnable runnable : (List) this.f3939b.clone()) {
            runnable.run();
        }
        f.a().b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, b()));
    }

    @Override // com.kwai.filedownloader.u
    public final boolean a(int i) {
        return !c() ? com.kwai.filedownloader.e.a.a(i) : this.c.a(i);
    }

    @Override // com.kwai.filedownloader.u
    public final boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwai.filedownloader.c.b bVar, boolean z3) {
        if (!c()) {
            return com.kwai.filedownloader.e.a.a(str, str2, z);
        }
        this.c.a(str, str2, z, i, i2, i3, z2, bVar, z3);
        return true;
    }

    @Override // com.kwai.filedownloader.u
    public final byte b(int i) {
        return !c() ? com.kwai.filedownloader.e.a.b(i) : this.c.e(i);
    }

    @Override // com.kwai.filedownloader.u
    public final boolean c() {
        return this.c != null;
    }

    @Override // com.kwai.filedownloader.u
    public final boolean c(int i) {
        return !c() ? com.kwai.filedownloader.e.a.c(i) : this.c.f(i);
    }
}
