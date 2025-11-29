package com.liulishuo.filedownloader.j0;

import com.liulishuo.filedownloader.j0.a;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.h;

/* compiled from: DownloadRunnable.java */
/* loaded from: classes2.dex */
public class e implements Runnable {
    private final com.liulishuo.filedownloader.j0.a o0;
    private final h p0;
    private final String q0;
    private final boolean r0;
    private g s0;
    private volatile boolean t0;
    private final int u0;
    final int v0;

    /* compiled from: DownloadRunnable.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final a.b f7909a = new a.b();

        /* renamed from: b  reason: collision with root package name */
        private h f7910b;

        /* renamed from: c  reason: collision with root package name */
        private String f7911c;

        /* renamed from: d  reason: collision with root package name */
        private Boolean f7912d;
        private Integer e;

        public b a(h hVar) {
            this.f7910b = hVar;
            return this;
        }

        public b b(String str) {
            this.f7911c = str;
            return this;
        }

        public b c(String str) {
            this.f7909a.b(str);
            return this;
        }

        public b a(int i) {
            this.f7909a.a(i);
            return this;
        }

        public b a(String str) {
            this.f7909a.a(str);
            return this;
        }

        public b a(FileDownloadHeader fileDownloadHeader) {
            this.f7909a.a(fileDownloadHeader);
            return this;
        }

        public b a(com.liulishuo.filedownloader.j0.b bVar) {
            this.f7909a.a(bVar);
            return this;
        }

        public b a(boolean z) {
            this.f7912d = Boolean.valueOf(z);
            return this;
        }

        public b a(Integer num) {
            this.e = num;
            return this;
        }

        public e a() {
            if (this.f7910b == null || this.f7911c == null || this.f7912d == null || this.e == null) {
                throw new IllegalArgumentException(h.a("%s %s %B", this.f7910b, this.f7911c, this.f7912d));
            }
            com.liulishuo.filedownloader.j0.a a2 = this.f7909a.a();
            return new e(a2.f7888a, this.e.intValue(), a2, this.f7910b, this.f7912d.booleanValue(), this.f7911c);
        }

        e a(com.liulishuo.filedownloader.j0.a aVar) {
            return new e(aVar.f7888a, 0, aVar, this.f7910b, false, "");
        }
    }

    private long c() {
        com.liulishuo.filedownloader.i0.a a2 = c.i().a();
        if (this.v0 >= 0) {
            for (com.liulishuo.filedownloader.model.a aVar : a2.d(this.u0)) {
                if (aVar.d() == this.v0) {
                    return aVar.a();
                }
            }
            return 0L;
        }
        FileDownloadModel e = a2.e(this.u0);
        if (e != null) {
            return e.j();
        }
        return 0L;
    }

    public void a() {
        b();
    }

    public void b() {
        this.t0 = true;
        g gVar = this.s0;
        if (gVar != null) {
            gVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0157  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.e.run():void");
    }

    private e(int i, int i2, com.liulishuo.filedownloader.j0.a aVar, h hVar, boolean z, String str) {
        this.u0 = i;
        this.v0 = i2;
        this.t0 = false;
        this.p0 = hVar;
        this.q0 = str;
        this.o0 = aVar;
        this.r0 = z;
    }
}
