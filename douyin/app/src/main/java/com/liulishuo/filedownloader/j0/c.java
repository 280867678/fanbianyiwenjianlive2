package com.liulishuo.filedownloader.j0;

import com.liulishuo.filedownloader.h0.b;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.services.c;
import com.liulishuo.filedownloader.services.i;
import java.io.File;
import java.io.IOException;

/* compiled from: CustomComponentHolder.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private com.liulishuo.filedownloader.services.c f7900a;

    /* renamed from: b  reason: collision with root package name */
    private d.a f7901b;

    /* renamed from: c  reason: collision with root package name */
    private d.b f7902c;

    /* renamed from: d  reason: collision with root package name */
    private d.e f7903d;
    private com.liulishuo.filedownloader.i0.a e;
    private d.AbstractC0269d f;
    private i g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomComponentHolder.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final c f7904a = new c();

        private a() {
        }
    }

    private d.a f() {
        d.a aVar = this.f7901b;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.f7901b == null) {
                this.f7901b = h().a();
            }
        }
        return this.f7901b;
    }

    private d.b g() {
        d.b bVar = this.f7902c;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            if (this.f7902c == null) {
                this.f7902c = h().b();
            }
        }
        return this.f7902c;
    }

    private com.liulishuo.filedownloader.services.c h() {
        com.liulishuo.filedownloader.services.c cVar = this.f7900a;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            if (this.f7900a == null) {
                this.f7900a = new com.liulishuo.filedownloader.services.c();
            }
        }
        return this.f7900a;
    }

    public static c i() {
        return a.f7904a;
    }

    private d.e j() {
        d.e eVar = this.f7903d;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            if (this.f7903d == null) {
                this.f7903d = h().f();
            }
        }
        return this.f7903d;
    }

    public void a(c.a aVar) {
        synchronized (this) {
            this.f7900a = new com.liulishuo.filedownloader.services.c(aVar);
            this.f7902c = null;
            this.f7903d = null;
            this.e = null;
            this.f = null;
        }
    }

    public i b() {
        i iVar = this.g;
        if (iVar != null) {
            return iVar;
        }
        synchronized (this) {
            if (this.g == null) {
                this.g = h().d();
            }
        }
        return this.g;
    }

    public d.AbstractC0269d c() {
        d.AbstractC0269d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            if (this.f == null) {
                this.f = h().e();
            }
        }
        return this.f;
    }

    public int d() {
        return h().g();
    }

    public boolean e() {
        return j().a();
    }

    public b a(String str) throws IOException {
        return g().a(str);
    }

    public com.liulishuo.filedownloader.m0.a a(File file) throws IOException {
        return j().a(file);
    }

    public com.liulishuo.filedownloader.i0.a a() {
        com.liulishuo.filedownloader.i0.a aVar = this.e;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.e == null) {
                this.e = h().c();
                a(this.e.a());
            }
        }
        return this.e;
    }

    public int a(int i, String str, String str2, long j) {
        return f().a(i, str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        if (r8.j() <= 0) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
        if (r8.j() > 0) goto L_0x00da;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:9:0x0034, B:11:0x003b, B:13:0x0042, B:15:0x0049, B:17:0x0053, B:18:0x0056, B:21:0x0065, B:23:0x0070), top: B:80:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc A[Catch: all -> 0x013f, TryCatch #3 {all -> 0x013f, blocks: (B:35:0x00a3, B:40:0x00c5, B:42:0x00cc, B:46:0x00da, B:49:0x00e5, B:55:0x00f1, B:56:0x00fb, B:58:0x0111, B:60:0x0115, B:61:0x012d, B:62:0x0134), top: B:86:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1 A[Catch: all -> 0x013f, TryCatch #3 {all -> 0x013f, blocks: (B:35:0x00a3, B:40:0x00c5, B:42:0x00cc, B:46:0x00da, B:49:0x00e5, B:55:0x00f1, B:56:0x00fb, B:58:0x0111, B:60:0x0115, B:61:0x012d, B:62:0x0134), top: B:86:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb A[Catch: all -> 0x013f, TryCatch #3 {all -> 0x013f, blocks: (B:35:0x00a3, B:40:0x00c5, B:42:0x00cc, B:46:0x00da, B:49:0x00e5, B:55:0x00f1, B:56:0x00fb, B:58:0x0111, B:60:0x0115, B:61:0x012d, B:62:0x0134), top: B:86:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.liulishuo.filedownloader.i0.a.AbstractC0260a r26) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.j0.c.a(com.liulishuo.filedownloader.i0.a$a):void");
    }
}
