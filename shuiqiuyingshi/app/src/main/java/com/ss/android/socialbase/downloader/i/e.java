package com.ss.android.socialbase.downloader.i;

/* compiled from: DownloadStenographer.java */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private a f4708a;

    /* renamed from: b  reason: collision with root package name */
    private a f4709b;
    private int c;
    private int d = 10;

    public boolean a(long j, long j2) {
        synchronized (this) {
            a aVar = this.f4708a;
            if (aVar != null) {
                if (j >= aVar.f4710a && j2 >= aVar.f4711b) {
                    a aVar2 = aVar.c;
                    if (aVar2 != null && j2 - aVar2.f4711b < 1000) {
                        aVar.f4710a = j;
                        aVar.f4711b = j2;
                        return true;
                    }
                }
                return false;
            }
            a a2 = a();
            a2.f4710a = j;
            a2.f4711b = j2;
            if (aVar != null) {
                a2.c = aVar;
                aVar.d = a2;
            }
            this.f4708a = a2;
            return true;
        }
    }

    public long b(long j, long j2) {
        synchronized (this) {
            a aVar = this.f4708a;
            if (aVar == null) {
                return -1L;
            }
            a a2 = a(j);
            if (a2 == null) {
                return -1L;
            }
            long j3 = aVar.f4710a - a2.f4710a;
            long j4 = j2 - a2.f4711b;
            if (j3 < 0 || j4 <= 0) {
                return -1L;
            }
            return j3 / j4;
        }
    }

    private a a() {
        a aVar;
        int i = this.c;
        if (i >= this.d && (aVar = this.f4709b) != null) {
            a aVar2 = aVar.d;
            aVar.d = null;
            this.f4709b = aVar2;
            if (aVar2 != null) {
                aVar2.c = null;
            }
            return aVar;
        }
        this.c = i + 1;
        return new a();
    }

    private a a(long j) {
        a aVar = this.f4708a;
        a aVar2 = null;
        while (aVar != null && aVar.f4711b > j) {
            aVar2 = aVar;
            aVar = aVar.c;
        }
        return (aVar == null || aVar2 == null || aVar == aVar2 || j - aVar.f4711b >= aVar2.f4711b - j) ? aVar2 : aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadStenographer.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f4710a;

        /* renamed from: b  reason: collision with root package name */
        long f4711b;
        a c;
        a d;

        private a() {
        }
    }
}
