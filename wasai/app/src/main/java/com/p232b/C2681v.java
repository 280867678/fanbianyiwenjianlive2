package com.p232b;

import android.content.Context;
import android.content.SharedPreferences;
import com.p232b.C2517af;
import com.p232b.C2542aq;
import java.io.File;
import java.io.RandomAccessFile;

/* compiled from: DexDownLoad.java */
/* renamed from: com.b.v */
/* loaded from: classes.dex */
public final class C2681v implements C2542aq.AbstractC2543a {

    /* renamed from: a */
    private C2683w f13332a;

    /* renamed from: b */
    private C2542aq f13333b;

    /* renamed from: c */
    private C2651dn f13334c;

    /* renamed from: d */
    private String f13335d;

    /* renamed from: e */
    private RandomAccessFile f13336e;

    /* renamed from: f */
    private Context f13337f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DexDownLoad.java */
    /* renamed from: com.b.v$a */
    /* loaded from: classes.dex */
    public class RunnableC2682a implements Runnable {

        /* renamed from: b */
        private int f13339b = 0;

        /* renamed from: c */
        private C2674p f13340c;

        /* renamed from: d */
        private String f13341d;

        RunnableC2682a() {
        }

        RunnableC2682a(C2674p pVar) {
            this.f13340c = pVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            String str2;
            switch (this.f13339b) {
                case 0:
                    try {
                        if (C2681v.this.m11607b()) {
                            C2557az azVar = new C2557az(C2681v.this.f13337f, C2681v.this.f13334c.m11754a(), C2681v.this.f13334c.m11750b(), "O008");
                            azVar.m12426a("{\"param_int_first\":0}");
                            C2559ba.m12421a(azVar, C2681v.this.f13337f);
                            C2681v.this.f13333b.m12460a(C2681v.this);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        str = "dDownLoad";
                        str2 = "run()";
                        break;
                    }
                case 1:
                case 2:
                    try {
                        C2510aa.m12590a(C2681v.this.f13337f, this.f13340c, C2681v.this.f13334c, C2681v.this.f13335d, C2681v.this.f13332a.f13345d);
                        C2510aa.m12592a(C2681v.this.f13337f, C2681v.this.f13334c);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        str = "dDownLoad";
                        str2 = "onFinish2";
                        break;
                    }
                case 3:
                    try {
                        C2510aa.m12590a(C2681v.this.f13337f, this.f13340c, C2681v.this.f13334c, C2681v.this.f13335d, this.f13341d);
                        C2510aa.m12592a(C2681v.this.f13337f, C2681v.this.f13334c);
                        return;
                    } catch (Throwable th3) {
                        C2660h.m11693a(th3, "dDownLoad", "processDownloadedFile()");
                        return;
                    }
                default:
                    return;
            }
            C2660h.m11693a(th, str, str2);
        }
    }

    public C2681v(Context context, C2683w wVar, C2651dn dnVar) {
        try {
            this.f13337f = context.getApplicationContext();
            this.f13334c = dnVar;
            if (wVar != null) {
                this.f13332a = wVar;
                this.f13333b = new C2542aq(new C2687z(this.f13332a));
                this.f13335d = C2510aa.m12587a(context, this.f13332a.f13342a);
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "dDownLoad", "DexDownLoad()");
        }
    }

    /* renamed from: a */
    public final void m11610a() {
        try {
            C2519ag.m12542b().m12545a().submit(new RunnableC2682a());
        } catch (Throwable th) {
            C2660h.m11693a(th, "dDownLoad", "startDownload()");
        }
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: a */
    public final void mo11608a(byte[] bArr, long j) {
        try {
            if (this.f13336e == null) {
                File file = new File(this.f13335d);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f13336e = new RandomAccessFile(file, "rw");
            }
            this.f13336e.seek(j);
            this.f13336e.write(bArr);
        } catch (Throwable th) {
            C2660h.m11693a(th, "dDownLoad", "onDownload()");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d A[Catch: Throwable -> 0x005a, TRY_LEAVE, TryCatch #0 {Throwable -> 0x005a, blocks: (B:8:0x000f, B:10:0x0019, B:12:0x0021, B:14:0x0029, B:16:0x0035, B:19:0x0043, B:24:0x004d), top: B:30:0x000f }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean m11607b() {
        /*
            r5 = this;
            com.b.w r0 = r5.f13332a
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.m11596c()
            if (r0 == 0) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            com.b.dn r3 = r5.f13334c     // Catch: Throwable -> 0x005a
            com.b.w r4 = r5.f13332a     // Catch: Throwable -> 0x005a
            boolean r3 = com.p232b.C2522ah.m12536a(r3, r4)     // Catch: Throwable -> 0x005a
            if (r3 == 0) goto L_0x0059
            com.b.w r3 = r5.f13332a     // Catch: Throwable -> 0x005a
            boolean r3 = com.p232b.C2522ah.m12533a(r3)     // Catch: Throwable -> 0x005a
            if (r3 == 0) goto L_0x0059
            android.content.Context r3 = r5.f13337f     // Catch: Throwable -> 0x005a
            boolean r0 = com.p232b.C2522ah.m12537a(r3, r0)     // Catch: Throwable -> 0x005a
            if (r0 == 0) goto L_0x0059
            android.content.Context r0 = r5.f13337f     // Catch: Throwable -> 0x005a
            com.b.w r3 = r5.f13332a     // Catch: Throwable -> 0x005a
            com.b.dn r4 = r5.f13334c     // Catch: Throwable -> 0x005a
            boolean r0 = com.p232b.C2522ah.m12538a(r0, r3, r4)     // Catch: Throwable -> 0x005a
            if (r0 != 0) goto L_0x0059
            android.content.Context r0 = r5.f13337f     // Catch: Throwable -> 0x005a
            com.b.dn r3 = r5.f13334c     // Catch: Throwable -> 0x005a
            com.b.w r3 = r5.f13332a     // Catch: Throwable -> 0x005a
            boolean r3 = r3.m11595d()     // Catch: Throwable -> 0x005a
            if (r3 == 0) goto L_0x0043
        L_0x0041:
            r0 = 1
            goto L_0x004b
        L_0x0043:
            boolean r0 = com.p232b.C2653do.m11730a(r0)     // Catch: Throwable -> 0x005a
            if (r0 != 0) goto L_0x004a
            goto L_0x0041
        L_0x004a:
            r0 = 0
        L_0x004b:
            if (r0 == 0) goto L_0x0059
            android.content.Context r0 = r5.f13337f     // Catch: Throwable -> 0x005a
            com.b.dn r3 = r5.f13334c     // Catch: Throwable -> 0x005a
            java.lang.String r3 = r3.m11754a()     // Catch: Throwable -> 0x005a
            com.p232b.C2510aa.m12582b(r0, r3)     // Catch: Throwable -> 0x005a
            return r1
        L_0x0059:
            return r2
        L_0x005a:
            r0 = move-exception
            java.lang.String r1 = "dDownLoad"
            java.lang.String r3 = "isNeedDownload()"
            com.p232b.C2660h.m11693a(r0, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2681v.m11607b():boolean");
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: c */
    public final void mo11605c() {
        try {
            C2522ah.m12532a(this.f13336e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: d */
    public final void mo11603d() {
        try {
            if (this.f13336e != null) {
                C2522ah.m12532a(this.f13336e);
                String b = this.f13332a.m11597b();
                if (C2522ah.m12531a(this.f13335d, b)) {
                    String str = this.f13332a.f13344c;
                    C2674p pVar = new C2674p(this.f13337f, C2514ad.m12570b());
                    pVar.m11631a(new C2517af.C2518a(this.f13332a.f13342a, b, this.f13332a.f13343b, str, this.f13332a.f13345d).m12551a("copy").m12553a(), C2517af.m12562a(this.f13332a.f13342a, this.f13332a.f13343b, str, this.f13332a.f13345d));
                    SharedPreferences.Editor edit = this.f13337f.getSharedPreferences(this.f13332a.f13343b, 0).edit();
                    edit.clear();
                    edit.commit();
                    C2519ag.m12542b().m12545a().submit(new RunnableC2682a(pVar));
                    C2557az azVar = new C2557az(this.f13337f, this.f13334c.m11754a(), this.f13334c.m11750b(), "O008");
                    azVar.m12426a("{\"param_int_first\":1}");
                    C2559ba.m12421a(azVar, this.f13337f);
                    return;
                }
                new File(this.f13335d).delete();
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "dDownLoad", "onFinish()");
        }
    }

    @Override // com.p232b.C2542aq.AbstractC2543a
    /* renamed from: e */
    public final void mo11601e() {
    }
}
