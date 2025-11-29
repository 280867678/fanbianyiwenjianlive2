package com.liulishuo.filedownloader.p246c;

import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p249f.FileDownloadOutputStream;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import com.liulishuo.filedownloader.services.ForegroundServiceConfig;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.c.c */
/* loaded from: classes2.dex */
public class CustomComponentHolder {

    /* renamed from: a */
    private DownloadMgrInitialParams f25039a;

    /* renamed from: b */
    private FileDownloadHelper.AbstractC4426a f25040b;

    /* renamed from: c */
    private FileDownloadHelper.AbstractC4427b f25041c;

    /* renamed from: d */
    private FileDownloadHelper.AbstractC4430e f25042d;

    /* renamed from: e */
    private FileDownloadDatabase f25043e;

    /* renamed from: f */
    private FileDownloadHelper.AbstractC4429d f25044f;

    /* renamed from: g */
    private ForegroundServiceConfig f25045g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomComponentHolder.java */
    /* renamed from: com.liulishuo.filedownloader.c.c$a */
    /* loaded from: classes2.dex */
    public static final class C4403a {

        /* renamed from: a */
        private static final CustomComponentHolder f25046a = new CustomComponentHolder();

        private C4403a() {
        }
    }

    /* renamed from: a */
    public static CustomComponentHolder m11647a() {
        return C4403a.f25046a;
    }

    /* renamed from: a */
    public void m11644a(DownloadMgrInitialParams.C4460a aVar) {
        synchronized (this) {
            this.f25039a = new DownloadMgrInitialParams(aVar);
            this.f25041c = null;
            this.f25042d = null;
            this.f25043e = null;
            this.f25044f = null;
        }
    }

    /* renamed from: a */
    public FileDownloadConnection m11642a(String str) throws IOException {
        return m11635h().mo6369a(str);
    }

    /* renamed from: a */
    public FileDownloadOutputStream m11643a(File file) throws IOException {
        return m11634i().mo11342a(file);
    }

    /* renamed from: b */
    public FileDownloadHelper.AbstractC4429d m11641b() {
        FileDownloadHelper.AbstractC4429d dVar = this.f25044f;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            if (this.f25044f == null) {
                this.f25044f = m11633j().m11083f();
            }
        }
        return this.f25044f;
    }

    /* renamed from: c */
    public FileDownloadDatabase m11640c() {
        FileDownloadDatabase aVar = this.f25043e;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.f25043e == null) {
                this.f25043e = m11633j().m11087b();
                m11645a(this.f25043e.mo11686b());
            }
        }
        return this.f25043e;
    }

    /* renamed from: d */
    public ForegroundServiceConfig m11639d() {
        ForegroundServiceConfig iVar = this.f25045g;
        if (iVar != null) {
            return iVar;
        }
        synchronized (this) {
            if (this.f25045g == null) {
                this.f25045g = m11633j().m11082g();
            }
        }
        return this.f25045g;
    }

    /* renamed from: e */
    public int m11638e() {
        return m11633j().m11088a();
    }

    /* renamed from: f */
    public boolean m11637f() {
        return m11634i().mo11343a();
    }

    /* renamed from: a */
    public int m11646a(int i, String str, String str2, long j) {
        return m11636g().mo11345a(i, str, str2, j);
    }

    /* renamed from: g */
    private FileDownloadHelper.AbstractC4426a m11636g() {
        FileDownloadHelper.AbstractC4426a aVar = this.f25040b;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.f25040b == null) {
                this.f25040b = m11633j().m11084e();
            }
        }
        return this.f25040b;
    }

    /* renamed from: h */
    private FileDownloadHelper.AbstractC4427b m11635h() {
        FileDownloadHelper.AbstractC4427b bVar = this.f25041c;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            if (this.f25041c == null) {
                this.f25041c = m11633j().m11085d();
            }
        }
        return this.f25041c;
    }

    /* renamed from: i */
    private FileDownloadHelper.AbstractC4430e m11634i() {
        FileDownloadHelper.AbstractC4430e eVar = this.f25042d;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            if (this.f25042d == null) {
                this.f25042d = m11633j().m11086c();
            }
        }
        return this.f25042d;
    }

    /* renamed from: j */
    private DownloadMgrInitialParams m11633j() {
        DownloadMgrInitialParams cVar = this.f25039a;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            if (this.f25039a == null) {
                this.f25039a = new DownloadMgrInitialParams();
            }
        }
        return this.f25039a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:35:0x00bb
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private static void m11645a(com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a r25) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p246c.CustomComponentHolder.m11645a(com.liulishuo.filedownloader.b.a$a):void");
    }
}
