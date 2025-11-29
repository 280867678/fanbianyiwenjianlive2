package com.ss.android.downloadlib.f;

import com.ss.android.socialbase.appdownloader.c.i;
import com.ss.android.socialbase.appdownloader.c.j;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BeforeAppInstallInterceptorManager.java */
/* loaded from: classes6.dex */
public class c implements j {

    /* renamed from: a  reason: collision with root package name */
    private static volatile c f4387a;

    /* renamed from: b  reason: collision with root package name */
    private List<j> f4388b;

    public static c a() {
        if (f4387a == null) {
            synchronized (c.class) {
                if (f4387a == null) {
                    f4387a = new c();
                }
            }
        }
        return f4387a;
    }

    private c() {
        ArrayList arrayList = new ArrayList();
        this.f4388b = arrayList;
        arrayList.add(new b());
        this.f4388b.add(new a());
    }

    @Override // com.ss.android.socialbase.appdownloader.c.j
    public void a(DownloadInfo downloadInfo, i iVar) {
        if (downloadInfo != null && this.f4388b.size() != 0) {
            a(downloadInfo, 0, iVar);
        } else if (iVar == null) {
        } else {
            iVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final DownloadInfo downloadInfo, final int i, final i iVar) {
        if (i == this.f4388b.size() || i < 0) {
            iVar.a();
        } else {
            this.f4388b.get(i).a(downloadInfo, new i() { // from class: com.ss.android.downloadlib.f.c.1
                @Override // com.ss.android.socialbase.appdownloader.c.i
                public void a() {
                    c.this.a(downloadInfo, i + 1, iVar);
                }
            });
        }
    }
}
