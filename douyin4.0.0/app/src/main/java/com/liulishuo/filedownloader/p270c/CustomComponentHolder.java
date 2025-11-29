package com.liulishuo.filedownloader.p270c;

import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p273f.FileDownloadOutputStream;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import com.liulishuo.filedownloader.services.ForegroundServiceConfig;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.c.c */
/* loaded from: classes2.dex */
public class CustomComponentHolder {

    /* renamed from: a */
    private DownloadMgrInitialParams f27223a;

    /* renamed from: b */
    private FileDownloadHelper.AbstractC4815a f27224b;

    /* renamed from: c */
    private FileDownloadHelper.AbstractC4816b f27225c;

    /* renamed from: d */
    private FileDownloadHelper.AbstractC4819e f27226d;

    /* renamed from: e */
    private FileDownloadDatabase f27227e;

    /* renamed from: f */
    private FileDownloadHelper.AbstractC4818d f27228f;

    /* renamed from: g */
    private ForegroundServiceConfig f27229g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomComponentHolder.java */
    /* renamed from: com.liulishuo.filedownloader.c.c$a */
    /* loaded from: classes2.dex */
    public static final class C4792a {

        /* renamed from: a */
        private static final CustomComponentHolder f27230a = new CustomComponentHolder();

        private C4792a() {
        }
    }

    /* renamed from: a */
    public static CustomComponentHolder m14049a() {
        return C4792a.f27230a;
    }

    /* renamed from: a */
    public void m14046a(DownloadMgrInitialParams.C4849a aVar) {
        synchronized (this) {
            this.f27223a = new DownloadMgrInitialParams(aVar);
            this.f27225c = null;
            this.f27226d = null;
            this.f27227e = null;
            this.f27228f = null;
        }
    }

    /* renamed from: a */
    public FileDownloadConnection m14044a(String str) throws IOException {
        return m14037h().mo6406a(str);
    }

    /* renamed from: a */
    public FileDownloadOutputStream m14045a(File file) throws IOException {
        return m14036i().mo13744a(file);
    }

    /* renamed from: b */
    public FileDownloadHelper.AbstractC4818d m14043b() {
        FileDownloadHelper.AbstractC4818d dVar = this.f27228f;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            if (this.f27228f == null) {
                this.f27228f = m14035j().m13485f();
            }
        }
        return this.f27228f;
    }

    /* renamed from: c */
    public FileDownloadDatabase m14042c() {
        FileDownloadDatabase aVar = this.f27227e;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.f27227e == null) {
                this.f27227e = m14035j().m13489b();
                m14047a(this.f27227e.mo14088b());
            }
        }
        return this.f27227e;
    }

    /* renamed from: d */
    public ForegroundServiceConfig m14041d() {
        ForegroundServiceConfig iVar = this.f27229g;
        if (iVar != null) {
            return iVar;
        }
        synchronized (this) {
            if (this.f27229g == null) {
                this.f27229g = m14035j().m13484g();
            }
        }
        return this.f27229g;
    }

    /* renamed from: e */
    public int m14040e() {
        return m14035j().m13490a();
    }

    /* renamed from: f */
    public boolean m14039f() {
        return m14036i().mo13745a();
    }

    /* renamed from: a */
    public int m14048a(int i, String str, String str2, long j) {
        return m14038g().mo13747a(i, str, str2, j);
    }

    /* renamed from: g */
    private FileDownloadHelper.AbstractC4815a m14038g() {
        FileDownloadHelper.AbstractC4815a aVar = this.f27224b;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.f27224b == null) {
                this.f27224b = m14035j().m13486e();
            }
        }
        return this.f27224b;
    }

    /* renamed from: h */
    private FileDownloadHelper.AbstractC4816b m14037h() {
        FileDownloadHelper.AbstractC4816b bVar = this.f27225c;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            if (this.f27225c == null) {
                this.f27225c = m14035j().m13487d();
            }
        }
        return this.f27225c;
    }

    /* renamed from: i */
    private FileDownloadHelper.AbstractC4819e m14036i() {
        FileDownloadHelper.AbstractC4819e eVar = this.f27226d;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            if (this.f27226d == null) {
                this.f27226d = m14035j().m13488c();
            }
        }
        return this.f27226d;
    }

    /* renamed from: j */
    private DownloadMgrInitialParams m14035j() {
        DownloadMgrInitialParams cVar = this.f27223a;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            if (this.f27223a == null) {
                this.f27223a = new DownloadMgrInitialParams();
            }
        }
        return this.f27223a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:35:0x00bb
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private static void m14047a(com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a r25) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p270c.CustomComponentHolder.m14047a(com.liulishuo.filedownloader.b.a$a):void");
    }
}
