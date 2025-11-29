package org.eclipse.jetty.server;

import com.tencent.bugly.BuglyStrategy;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.q */
/* loaded from: classes.dex */
public class C20795q extends AbstractC20662a {

    /* renamed from: e */
    private static final AbstractC20904e f64686e = C20902d.m3444a(C20795q.class);

    /* renamed from: f */
    private final BlockingQueue<RunnableC20797a> f64687f = new LinkedBlockingQueue();

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Z_ */
    public void mo4239Z_() throws IOException {
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ad */
    public void mo4236ad() throws IOException {
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ae */
    public int mo4235ae() {
        return -1;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: af */
    public Object mo4234af() {
        return this;
    }

    public C20795q() {
        mo4608b(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
    }

    /* renamed from: l */
    public String m4232l(String str) throws Exception {
        return m4238a(str, false);
    }

    /* renamed from: a */
    public String m4238a(String str, boolean z) throws Exception {
        C20599j a = m4237a(new C20599j(str, C20975u.f65395d), z);
        if (a == null) {
            return null;
        }
        return a.mo5461a(C20975u.f65395d);
    }

    /* renamed from: a */
    public C20599j m4237a(C20599j jVar, boolean z) throws Exception {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        RunnableC20797a aVar = new RunnableC20797a(jVar, z, countDownLatch);
        this.f64687f.add(aVar);
        countDownLatch.await(mo4602e(), TimeUnit.MILLISECONDS);
        return aVar.m4229a();
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: o */
    protected void mo4230o(int i) throws IOException, InterruptedException {
        am_().dispatch(this.f64687f.take());
    }

    /* renamed from: m */
    public void m4231m(String str) throws IOException {
        this.f64687f.add(new RunnableC20797a(new C20599j(str, "UTF-8"), true, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.server.q$a */
    /* loaded from: classes.dex */
    public class RunnableC20797a implements Runnable {

        /* renamed from: b */
        private final C20599j f64689b;

        /* renamed from: c */
        private final boolean f64690c;

        /* renamed from: d */
        private final CountDownLatch f64691d;

        /* renamed from: e */
        private volatile C20599j f64692e;

        private RunnableC20797a(C20599j jVar, boolean z, CountDownLatch countDownLatch) {
            this.f64689b = jVar;
            this.f64690c = z;
            this.f64691d = countDownLatch;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0046 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:5:0x0032 A[Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068, TryCatch #1 {IOException -> 0x0068, blocks: (B:3:0x0028, B:5:0x0032, B:7:0x0038, B:9:0x0042), top: B:29:0x0028, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0042 A[Catch: all -> 0x0054, Exception -> 0x0056, IOException -> 0x0068, LOOP:0: B:7:0x0038->B:9:0x0042, LOOP_END, TRY_LEAVE, TryCatch #1 {IOException -> 0x0068, blocks: (B:3:0x0028, B:5:0x0032, B:7:0x0038, B:9:0x0042), top: B:29:0x0028, outer: #0 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r5 = this;
                org.eclipse.jetty.server.q$a$1 r0 = new org.eclipse.jetty.server.q$a$1     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.io.j r1 = r5.f64689b     // Catch: java.lang.Throwable -> L90
                byte[] r1 = r1.mo5463a()     // Catch: java.lang.Throwable -> L90
                r2 = 1024(0x400, float:1.435E-42)
                r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L90
                r1 = 1
                r0.m5398b(r1)     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.server.g r1 = new org.eclipse.jetty.server.g     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.server.q r2 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.server.q r3 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.server.w r3 = r3.mo4616a()     // Catch: java.lang.Throwable -> L90
                r1.<init>(r2, r0, r3)     // Catch: java.lang.Throwable -> L90
                r0.mo4228a(r1)     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.server.q r2 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                r2.m5151a(r1)     // Catch: java.lang.Throwable -> L90
                boolean r2 = r5.f64690c     // Catch: java.lang.Throwable -> L90
            L28:
                org.eclipse.jetty.io.j r3 = r0.m5397d()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56 java.io.IOException -> L68
                int r3 = r3.mo5441o()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56 java.io.IOException -> L68
                if (r3 <= 0) goto L46
                boolean r3 = r0.mo5381t()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56 java.io.IOException -> L68
                if (r3 == 0) goto L46
            L38:
                org.eclipse.jetty.io.m r3 = r0.mo4647b()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56 java.io.IOException -> L68
                org.eclipse.jetty.io.m r4 = r3.mo4533c()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56 java.io.IOException -> L68
                if (r4 == r3) goto L28
                r0.mo4228a(r4)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56 java.io.IOException -> L68
                goto L38
            L46:
                if (r2 != 0) goto L4d
                org.eclipse.jetty.server.q r2 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                r2.m5144b(r1)     // Catch: java.lang.Throwable -> L90
            L4d:
                org.eclipse.jetty.io.j r0 = r0.m5396e()     // Catch: java.lang.Throwable -> L90
            L51:
                r5.f64692e = r0     // Catch: java.lang.Throwable -> L90
                goto L7a
            L54:
                r3 = move-exception
                goto L82
            L56:
                r3 = move-exception
                org.eclipse.jetty.util.c.e r4 = org.eclipse.jetty.server.C20795q.m4233ag()     // Catch: java.lang.Throwable -> L54
                r4.mo3407a(r3)     // Catch: java.lang.Throwable -> L54
                org.eclipse.jetty.server.q r2 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                r2.m5144b(r1)     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.io.j r0 = r0.m5396e()     // Catch: java.lang.Throwable -> L90
                goto L51
            L68:
                r3 = move-exception
                org.eclipse.jetty.util.c.e r4 = org.eclipse.jetty.server.C20795q.m4233ag()     // Catch: java.lang.Throwable -> L54
                r4.mo3393c(r3)     // Catch: java.lang.Throwable -> L54
                org.eclipse.jetty.server.q r2 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                r2.m5144b(r1)     // Catch: java.lang.Throwable -> L90
                org.eclipse.jetty.io.j r0 = r0.m5396e()     // Catch: java.lang.Throwable -> L90
                goto L51
            L7a:
                java.util.concurrent.CountDownLatch r0 = r5.f64691d
                if (r0 == 0) goto L81
                r0.countDown()
            L81:
                return
            L82:
                if (r2 != 0) goto L89
                org.eclipse.jetty.server.q r2 = org.eclipse.jetty.server.C20795q.this     // Catch: java.lang.Throwable -> L90
                r2.m5144b(r1)     // Catch: java.lang.Throwable -> L90
            L89:
                org.eclipse.jetty.io.j r0 = r0.m5396e()     // Catch: java.lang.Throwable -> L90
                r5.f64692e = r0     // Catch: java.lang.Throwable -> L90
                throw r3     // Catch: java.lang.Throwable -> L90
            L90:
                r0 = move-exception
                java.util.concurrent.CountDownLatch r1 = r5.f64691d
                if (r1 == 0) goto L98
                r1.countDown()
            L98:
                goto L9a
            L99:
                throw r0
            L9a:
                goto L99
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20795q.RunnableC20797a.run():void");
        }

        /* renamed from: a */
        public C20599j m4229a() {
            return this.f64692e;
        }
    }
}
