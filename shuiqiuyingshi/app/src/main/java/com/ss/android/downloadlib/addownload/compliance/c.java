package com.ss.android.downloadlib.addownload.compliance;

import com.ss.android.socialbase.downloader.i.h;

/* compiled from: AppInfoCache.java */
/* loaded from: classes6.dex */
public class c extends h<Long, com.ss.android.downloadlib.addownload.b.b> {

    /* compiled from: AppInfoCache.java */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static c f4250a = new c();
    }

    public static c a() {
        return a.f4250a;
    }

    private c() {
        super(16, 16);
    }

    public void a(com.ss.android.downloadlib.addownload.b.b bVar) {
        if (bVar == null) {
            return;
        }
        put(Long.valueOf(bVar.a()), bVar);
    }

    public com.ss.android.downloadlib.addownload.b.b a(long j, long j2) {
        return (com.ss.android.downloadlib.addownload.b.b) get(get(Long.valueOf(j)) != null ? Long.valueOf(j) : Long.valueOf(j2));
    }

    public com.ss.android.downloadlib.addownload.b.b a(long j) {
        return (com.ss.android.downloadlib.addownload.b.b) get(Long.valueOf(j));
    }
}
