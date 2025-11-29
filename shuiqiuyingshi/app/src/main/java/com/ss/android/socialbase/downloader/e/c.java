package com.ss.android.socialbase.downloader.e;

import com.ss.android.socialbase.downloader.i.f;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: SyncStreamReader.java */
/* loaded from: classes6.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f4654a;

    /* renamed from: b  reason: collision with root package name */
    private final com.ss.android.socialbase.downloader.f.a f4655b;

    @Override // com.ss.android.socialbase.downloader.e.b
    public void a(com.ss.android.socialbase.downloader.f.a aVar) {
    }

    public c(InputStream inputStream, int i) {
        this.f4654a = inputStream;
        this.f4655b = new com.ss.android.socialbase.downloader.f.a(i);
    }

    @Override // com.ss.android.socialbase.downloader.e.b
    public com.ss.android.socialbase.downloader.f.a a() throws IOException {
        com.ss.android.socialbase.downloader.f.a aVar = this.f4655b;
        aVar.c = this.f4654a.read(aVar.f4663a);
        return this.f4655b;
    }

    @Override // com.ss.android.socialbase.downloader.e.b
    public void b() {
        f.a(this.f4654a);
    }
}
