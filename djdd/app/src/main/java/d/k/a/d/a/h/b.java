package d.k.a.d.a.h;

import com.ss.android.socialbase.downloader.downloader.d;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.g.e;

/* compiled from: DownloadChunkRunnable.java */
/* loaded from: classes.dex */
public class b implements Runnable {
    private static final String l = b.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    private com.ss.android.socialbase.downloader.f.b f9887a;

    /* renamed from: b  reason: collision with root package name */
    private com.ss.android.socialbase.downloader.f.b f9888b;

    /* renamed from: c  reason: collision with root package name */
    private d f9889c;

    /* renamed from: d  reason: collision with root package name */
    private final com.ss.android.socialbase.downloader.f.d f9890d;

    /* renamed from: e  reason: collision with root package name */
    private c f9891e;

    /* renamed from: f  reason: collision with root package name */
    private final e f9892f;

    /* renamed from: g  reason: collision with root package name */
    private e f9893g;

    /* renamed from: h  reason: collision with root package name */
    private k f9894h;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f9895i;

    /* renamed from: j  reason: collision with root package name */
    private volatile boolean f9896j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f9897k;

    public b(com.ss.android.socialbase.downloader.f.b bVar, com.ss.android.socialbase.downloader.f.d dVar, e eVar) {
        this.f9897k = false;
        this.f9888b = bVar;
        this.f9890d = dVar;
        if (dVar != null) {
            this.f9891e = dVar.a();
        }
        this.f9892f = eVar;
        this.f9894h = com.ss.android.socialbase.downloader.downloader.b.p();
        this.f9888b.a(this);
    }

    private String c() {
        return this.f9891e.f();
    }

    private void d() {
        e eVar = this.f9893g;
        if (eVar != null) {
            eVar.d();
            this.f9893g = null;
        }
    }

    private boolean e() {
        return this.f9895i || this.f9896j;
    }

    public void a(long j2, long j3) {
        d dVar = this.f9889c;
        if (dVar != null) {
            dVar.a(j2, j3);
        }
    }

    public void b() {
        this.f9896j = true;
        d dVar = this.f9889c;
        if (dVar != null) {
            dVar.c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
        r3.f9887a.a(false);
     */
    @Override // java.lang.Runnable
    @android.annotation.SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r3 = this;
            r0 = 10
            android.os.Process.setThreadPriority(r0)
            com.ss.android.socialbase.downloader.f.b r0 = r3.f9888b
            r3.f9887a = r0
        L_0x0009:
            r0 = 0
            com.ss.android.socialbase.downloader.f.b r1 = r3.f9887a     // Catch: all -> 0x005d
            r1.a(r3)     // Catch: all -> 0x005d
            com.ss.android.socialbase.downloader.f.b r1 = r3.f9887a     // Catch: all -> 0x005d
            boolean r1 = r3.a(r1)     // Catch: all -> 0x005d
            if (r1 != 0) goto L_0x001d
            com.ss.android.socialbase.downloader.f.b r1 = r3.f9887a     // Catch: all -> 0x005d
            r1.a(r0)     // Catch: all -> 0x005d
            goto L_0x004d
        L_0x001d:
            com.ss.android.socialbase.downloader.f.b r1 = r3.f9887a     // Catch: all -> 0x005d
            r1.a(r0)     // Catch: all -> 0x005d
            boolean r1 = r3.e()     // Catch: all -> 0x005d
            if (r1 == 0) goto L_0x0029
            goto L_0x004d
        L_0x0029:
            d.k.a.d.a.h.e r1 = r3.f9892f     // Catch: all -> 0x005d
            com.ss.android.socialbase.downloader.f.b r2 = r3.f9887a     // Catch: all -> 0x005d
            int r2 = r2.t()     // Catch: all -> 0x005d
            com.ss.android.socialbase.downloader.f.b r1 = r1.a(r2)     // Catch: all -> 0x005d
            r3.f9887a = r1     // Catch: all -> 0x005d
            boolean r1 = r3.e()     // Catch: all -> 0x005d
            if (r1 != 0) goto L_0x004d
            com.ss.android.socialbase.downloader.f.b r1 = r3.f9887a     // Catch: all -> 0x005d
            if (r1 != 0) goto L_0x0042
            goto L_0x004d
        L_0x0042:
            r1 = 50
            java.lang.Thread.sleep(r1)     // Catch: all -> 0x0048
            goto L_0x0009
        L_0x0048:
            r1 = move-exception
            r1.printStackTrace()     // Catch: all -> 0x005d
            goto L_0x0009
        L_0x004d:
            com.ss.android.socialbase.downloader.f.b r1 = r3.f9887a
            if (r1 == 0) goto L_0x0054
            r1.a(r0)
        L_0x0054:
            r3.d()
            d.k.a.d.a.h.e r0 = r3.f9892f
            r0.a(r3)
            return
        L_0x005d:
            r1 = move-exception
            com.ss.android.socialbase.downloader.f.b r2 = r3.f9887a
            if (r2 == 0) goto L_0x0065
            r2.a(r0)
        L_0x0065:
            r3.d()
            d.k.a.d.a.h.e r0 = r3.f9892f
            r0.a(r3)
            goto L_0x006f
        L_0x006e:
            throw r1
        L_0x006f:
            goto L_0x006e
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.b.run():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01c9 A[Catch: all -> 0x022f, TryCatch #5 {all -> 0x022f, blocks: (B:120:0x01a3, B:124:0x01ae, B:126:0x01b5, B:132:0x01c2, B:135:0x01c9, B:137:0x01cf, B:140:0x01d8, B:142:0x01e0, B:144:0x01e6, B:148:0x01f2, B:150:0x01f6, B:151:0x0202, B:155:0x020d, B:159:0x021b, B:161:0x0226), top: B:171:0x01c2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.ss.android.socialbase.downloader.f.b r27) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.h.b.a(com.ss.android.socialbase.downloader.f.b):boolean");
    }

    public b(com.ss.android.socialbase.downloader.f.b bVar, com.ss.android.socialbase.downloader.f.d dVar, e eVar, e eVar2) {
        this(bVar, dVar, eVar2);
        this.f9893g = eVar;
    }

    private void a(com.ss.android.socialbase.downloader.f.b bVar, long j2) {
        com.ss.android.socialbase.downloader.f.b f2 = bVar.e() ? bVar.f() : bVar;
        if (f2 != null) {
            if (f2.i()) {
                this.f9894h.a(f2.l(), f2.b(), j2);
            }
            f2.b(j2);
            this.f9894h.a(f2.l(), f2.t(), f2.b(), j2);
        } else if (bVar.e()) {
            this.f9894h.a(bVar.l(), bVar.t(), j2);
        }
    }

    public void a() {
        this.f9895i = true;
        d dVar = this.f9889c;
        if (dVar != null) {
            dVar.b();
        }
    }
}
