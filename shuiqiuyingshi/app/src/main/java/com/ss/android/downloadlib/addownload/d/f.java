package com.ss.android.downloadlib.addownload.d;

import android.content.Context;
import com.ss.android.downloadad.api.constant.AdBaseConstants;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PauseInterceptorManager.java */
/* loaded from: classes6.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static f f4276a;

    /* renamed from: b  reason: collision with root package name */
    private List<d> f4277b;

    public static f a() {
        if (f4276a == null) {
            synchronized (f.class) {
                if (f4276a == null) {
                    f4276a = new f();
                }
            }
        }
        return f4276a;
    }

    private f() {
        ArrayList arrayList = new ArrayList();
        this.f4277b = arrayList;
        arrayList.add(new e());
        this.f4277b.add(new g());
        this.f4277b.add(new b());
        this.f4277b.add(new a());
    }

    public void a(com.ss.android.downloadad.api.a.b bVar, int i, c cVar) {
        List<d> list = this.f4277b;
        if (list == null || list.size() == 0 || bVar == null) {
            cVar.a(bVar);
            return;
        }
        DownloadInfo a2 = com.ss.android.downloadlib.g.a((Context) null).a(bVar.a());
        if (a2 == null || !AdBaseConstants.MIME_APK.equals(a2.getMimeType())) {
            cVar.a(bVar);
            return;
        }
        boolean z = false;
        if (com.ss.android.socialbase.downloader.g.a.a(bVar.s()).a("pause_optimise_switch", 0) == 1) {
            z = true;
        }
        for (d dVar : this.f4277b) {
            if (z || (dVar instanceof g)) {
                if (dVar.a(bVar, i, cVar)) {
                    return;
                }
            }
        }
        cVar.a(bVar);
    }
}
