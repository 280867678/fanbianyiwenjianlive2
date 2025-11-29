package com.liulishuo.filedownloader.j0;

import android.os.SystemClock;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import java.io.IOException;

/* compiled from: FetchDataTask.java */
/* loaded from: classes2.dex */
public class g {
    static final int q = 4096;

    /* renamed from: a  reason: collision with root package name */
    private final h f7916a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7917b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7918c;

    /* renamed from: d  reason: collision with root package name */
    private final e f7919d;
    private final com.liulishuo.filedownloader.h0.b e;
    private final boolean f;
    private final long g;
    private final long h;
    private final long i;
    private final String j;
    long k;
    private com.liulishuo.filedownloader.m0.a l;
    private volatile boolean m;
    private final com.liulishuo.filedownloader.i0.a n;
    private volatile long o;
    private volatile long p;

    /* compiled from: FetchDataTask.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        e f7920a;

        /* renamed from: b  reason: collision with root package name */
        com.liulishuo.filedownloader.h0.b f7921b;

        /* renamed from: c  reason: collision with root package name */
        com.liulishuo.filedownloader.j0.b f7922c;

        /* renamed from: d  reason: collision with root package name */
        h f7923d;
        String e;
        Boolean f;
        Integer g;
        Integer h;

        public b a(com.liulishuo.filedownloader.h0.b bVar) {
            this.f7921b = bVar;
            return this;
        }

        public b b(int i) {
            this.h = Integer.valueOf(i);
            return this;
        }

        public b a(com.liulishuo.filedownloader.j0.b bVar) {
            this.f7922c = bVar;
            return this;
        }

        public b a(h hVar) {
            this.f7923d = hVar;
            return this;
        }

        public b a(String str) {
            this.e = str;
            return this;
        }

        public b a(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }

        public b a(e eVar) {
            this.f7920a = eVar;
            return this;
        }

        public b a(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }

        public g a() throws IllegalArgumentException {
            com.liulishuo.filedownloader.h0.b bVar;
            com.liulishuo.filedownloader.j0.b bVar2;
            Integer num;
            if (this.f != null && (bVar = this.f7921b) != null && (bVar2 = this.f7922c) != null && this.f7923d != null && this.e != null && (num = this.h) != null && this.g != null) {
                return new g(bVar, bVar2, this.f7920a, num.intValue(), this.g.intValue(), this.f.booleanValue(), this.f7923d, this.e);
            }
            throw new IllegalArgumentException();
        }
    }

    private void c() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (h.a(this.k - this.o, elapsedRealtime - this.p)) {
            d();
            this.o = this.k;
            this.p = elapsedRealtime;
        }
    }

    private void d() {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.l.a();
            z = true;
        } catch (IOException e) {
            if (e.f7971a) {
                e.a(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e);
            }
            z = false;
        }
        if (z) {
            if (this.f7918c >= 0) {
                this.n.a(this.f7917b, this.f7918c, this.k);
            } else {
                this.f7916a.a();
            }
            if (e.f7971a) {
                e.a(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.f7917b), Integer.valueOf(this.f7918c), Long.valueOf(this.k), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    public void a() {
        this.m = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f9, code lost:
        throw new com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() throws java.io.IOException, java.lang.IllegalAccessException, java.lang.IllegalArgumentException, com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.g.b():void");
    }

    private g(com.liulishuo.filedownloader.h0.b bVar, com.liulishuo.filedownloader.j0.b bVar2, e eVar, int i, int i2, boolean z, h hVar, String str) {
        this.o = 0L;
        this.p = 0L;
        this.f7916a = hVar;
        this.j = str;
        this.e = bVar;
        this.f = z;
        this.f7919d = eVar;
        this.f7918c = i2;
        this.f7917b = i;
        this.n = c.i().a();
        this.g = bVar2.f7896a;
        this.h = bVar2.f7898c;
        this.k = bVar2.f7897b;
        this.i = bVar2.f7899d;
    }
}
