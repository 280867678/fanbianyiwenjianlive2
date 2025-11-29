package com.ss.android.socialbase.downloader.f;

import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.IOException;

/* compiled from: SegmentOutput.java */
/* loaded from: classes6.dex */
class l implements e {

    /* renamed from: a  reason: collision with root package name */
    private final i f4679a;

    /* renamed from: b  reason: collision with root package name */
    private final com.ss.android.socialbase.downloader.model.e f4680b;
    private final e c;

    public l(DownloadInfo downloadInfo, b bVar, i iVar) throws BaseException {
        this.f4679a = iVar;
        this.f4680b = a(downloadInfo, iVar);
        this.c = new h(bVar, this);
    }

    public e a() {
        return this.c;
    }

    @Override // com.ss.android.socialbase.downloader.f.e
    public void b(a aVar) throws IOException {
        this.f4680b.a(aVar.f4663a, 0, aVar.c);
        this.f4679a.b(aVar.c);
    }

    public void b() throws IOException {
        this.f4680b.b();
    }

    public void c() throws IOException {
        this.f4680b.c();
    }

    public void d() {
        com.ss.android.socialbase.downloader.i.f.a(this.f4680b);
    }

    public i e() {
        return this.f4679a;
    }

    private com.ss.android.socialbase.downloader.model.e a(DownloadInfo downloadInfo, i iVar) throws BaseException {
        com.ss.android.socialbase.downloader.model.e a2 = com.ss.android.socialbase.downloader.i.f.a(downloadInfo, downloadInfo.getTempPath(), downloadInfo.getTempName(), com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId()).a("flush_buffer_size_byte", -1));
        try {
            a2.a(iVar.e());
            return a2;
        } catch (IOException e) {
            throw new BaseException(1054, e);
        }
    }
}
