package com.kwai.filedownloader.download;

import com.kwai.filedownloader.e.c;
import com.kwai.filedownloader.kwai.c;
import com.kwai.filedownloader.services.c;
import java.io.File;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private com.kwai.filedownloader.services.c f3866a;

    /* renamed from: b  reason: collision with root package name */
    private c.a f3867b;
    private c.b c;
    private c.e d;
    private volatile com.kwai.filedownloader.a.a e;
    private c.d f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final b f3868a = new b();
    }

    public static b a() {
        return a.f3868a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:66:0x00bf
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:82)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:48)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:40)
        */
    private static void a(com.kwai.filedownloader.a.a.AbstractC0327a r25) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.filedownloader.download.b.a(com.kwai.filedownloader.a.a$a):void");
    }

    private c.a f() {
        c.a aVar = this.f3867b;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.f3867b == null) {
                this.f3867b = i().e();
            }
        }
        return this.f3867b;
    }

    private c.b g() {
        c.b bVar = this.c;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            if (this.c == null) {
                this.c = i().d();
            }
        }
        return this.c;
    }

    private c.e h() {
        c.e eVar = this.d;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            if (this.d == null) {
                this.d = i().c();
            }
        }
        return this.d;
    }

    private com.kwai.filedownloader.services.c i() {
        com.kwai.filedownloader.services.c cVar = this.f3866a;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            if (this.f3866a == null) {
                this.f3866a = new com.kwai.filedownloader.services.c();
            }
        }
        return this.f3866a;
    }

    public final int a(int i, String str, String str2, long j) {
        return f().a(j);
    }

    public final com.kwai.filedownloader.d.a a(File file) {
        return h().a(file);
    }

    public final com.kwai.filedownloader.kwai.b a(String str) {
        try {
            return g().a(str);
        } catch (Throwable unused) {
            c.b bVar = new c.b();
            this.c = bVar;
            return bVar.a(str);
        }
    }

    public final void a(c.a aVar) {
        synchronized (this) {
            this.f3866a = new com.kwai.filedownloader.services.c(aVar);
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        }
    }

    public final c.d b() {
        c.d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            if (this.f == null) {
                this.f = i().f();
            }
        }
        return this.f;
    }

    public final void b(c.a aVar) {
        synchronized (this) {
            this.f3866a = new com.kwai.filedownloader.services.c(aVar);
        }
    }

    public final synchronized com.kwai.filedownloader.a.a c() {
        if (this.e != null) {
            return this.e;
        }
        this.e = i().b();
        a(this.e.b());
        return this.e;
    }

    public final int d() {
        return i().a();
    }

    public final boolean e() {
        h();
        return true;
    }
}
