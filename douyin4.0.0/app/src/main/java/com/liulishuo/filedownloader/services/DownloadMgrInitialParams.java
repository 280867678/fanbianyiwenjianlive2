package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.p268a.DefaultConnectionCountAdapter;
import com.liulishuo.filedownloader.p268a.FileDownloadUrlConnection;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p269b.RemitDatabase;
import com.liulishuo.filedownloader.p273f.FileDownloadRandomAccessFile;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.ForegroundServiceConfig;

/* renamed from: com.liulishuo.filedownloader.services.c */
/* loaded from: classes2.dex */
public class DownloadMgrInitialParams {

    /* renamed from: a */
    private final C4849a f27619a;

    public DownloadMgrInitialParams() {
        this.f27619a = null;
    }

    public DownloadMgrInitialParams(C4849a aVar) {
        this.f27619a = aVar;
    }

    /* renamed from: a */
    public int m13490a() {
        C4849a aVar = this.f27619a;
        if (aVar == null) {
            return m13481j();
        }
        Integer num = aVar.f27621b;
        if (num == null) {
            return m13481j();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", num);
        }
        return FileDownloadProperties.m13733a(num.intValue());
    }

    /* renamed from: b */
    public FileDownloadDatabase m13489b() {
        C4849a aVar = this.f27619a;
        if (aVar == null || aVar.f27620a == null) {
            return m13480k();
        }
        FileDownloadDatabase a = this.f27619a.f27620a.mo13746a();
        if (a == null) {
            return m13480k();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize database: %s", a);
        }
        return a;
    }

    /* renamed from: c */
    public FileDownloadHelper.AbstractC4819e m13488c() {
        C4849a aVar = this.f27619a;
        if (aVar == null) {
            return m13479l();
        }
        FileDownloadHelper.AbstractC4819e eVar = aVar.f27622c;
        if (eVar == null) {
            return m13479l();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize output stream: %s", eVar);
        }
        return eVar;
    }

    /* renamed from: d */
    public FileDownloadHelper.AbstractC4816b m13487d() {
        C4849a aVar = this.f27619a;
        if (aVar == null) {
            return m13478m();
        }
        FileDownloadHelper.AbstractC4816b bVar = aVar.f27623d;
        if (bVar == null) {
            return m13478m();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize connection creator: %s", bVar);
        }
        return bVar;
    }

    /* renamed from: e */
    public FileDownloadHelper.AbstractC4815a m13486e() {
        C4849a aVar = this.f27619a;
        if (aVar == null) {
            return m13477n();
        }
        FileDownloadHelper.AbstractC4815a aVar2 = aVar.f27624e;
        if (aVar2 == null) {
            return m13477n();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize connection count adapter: %s", aVar2);
        }
        return aVar2;
    }

    /* renamed from: f */
    public FileDownloadHelper.AbstractC4818d m13485f() {
        C4849a aVar = this.f27619a;
        if (aVar == null) {
            return m13482i();
        }
        FileDownloadHelper.AbstractC4818d dVar = aVar.f27625f;
        if (dVar == null) {
            return m13482i();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize id generator: %s", dVar);
        }
        return dVar;
    }

    /* renamed from: g */
    public ForegroundServiceConfig m13484g() {
        C4849a aVar = this.f27619a;
        if (aVar == null) {
            return m13483h();
        }
        ForegroundServiceConfig iVar = aVar.f27626g;
        if (iVar == null) {
            return m13483h();
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "initial FileDownloader manager with the customize foreground service config: %s", iVar);
        }
        return iVar;
    }

    /* renamed from: h */
    private ForegroundServiceConfig m13483h() {
        return new ForegroundServiceConfig.C4852a().m13412a(true).m13416a();
    }

    /* renamed from: i */
    private FileDownloadHelper.AbstractC4818d m13482i() {
        return new DefaultIdGenerator();
    }

    /* renamed from: j */
    private int m13481j() {
        return FileDownloadProperties.m13734a().f27440e;
    }

    /* renamed from: k */
    private FileDownloadDatabase m13480k() {
        return new RemitDatabase();
    }

    /* renamed from: l */
    private FileDownloadHelper.AbstractC4819e m13479l() {
        return new FileDownloadRandomAccessFile.C4811a();
    }

    /* renamed from: m */
    private FileDownloadHelper.AbstractC4816b m13478m() {
        return new FileDownloadUrlConnection.C4771b();
    }

    /* renamed from: n */
    private FileDownloadHelper.AbstractC4815a m13477n() {
        return new DefaultConnectionCountAdapter();
    }

    /* compiled from: DownloadMgrInitialParams.java */
    /* renamed from: com.liulishuo.filedownloader.services.c$a */
    /* loaded from: classes2.dex */
    public static class C4849a {

        /* renamed from: a */
        FileDownloadHelper.AbstractC4817c f27620a;

        /* renamed from: b */
        Integer f27621b;

        /* renamed from: c */
        FileDownloadHelper.AbstractC4819e f27622c;

        /* renamed from: d */
        FileDownloadHelper.AbstractC4816b f27623d;

        /* renamed from: e */
        FileDownloadHelper.AbstractC4815a f27624e;

        /* renamed from: f */
        FileDownloadHelper.AbstractC4818d f27625f;

        /* renamed from: g */
        ForegroundServiceConfig f27626g;

        /* renamed from: a */
        public void m13476a() {
        }

        /* renamed from: a */
        public C4849a m13471a(FileDownloadHelper.AbstractC4818d dVar) {
            this.f27625f = dVar;
            return this;
        }

        /* renamed from: a */
        public C4849a m13474a(FileDownloadHelper.AbstractC4815a aVar) {
            this.f27624e = aVar;
            return this;
        }

        /* renamed from: a */
        public C4849a m13472a(FileDownloadHelper.AbstractC4817c cVar) {
            this.f27620a = cVar;
            return this;
        }

        /* renamed from: a */
        public C4849a m13475a(int i) {
            if (i > 0) {
                this.f27621b = Integer.valueOf(i);
            }
            return this;
        }

        /* renamed from: a */
        public C4849a m13470a(FileDownloadHelper.AbstractC4819e eVar) {
            this.f27622c = eVar;
            FileDownloadHelper.AbstractC4819e eVar2 = this.f27622c;
            if (eVar2 == null || eVar2.mo13745a() || FileDownloadProperties.m13734a().f27441f) {
                return this;
            }
            throw new IllegalArgumentException("Since the provided FileDownloadOutputStream does not support the seek function, if FileDownloader pre-allocates file size at the beginning of the download, it will can not be resumed from the breakpoint. If you need to ensure that the resumption is available, please add and set the value of 'file.non-pre-allocation' field to 'true' in the 'filedownloader.properties' file which is in your application assets folder manually for resolving this problem.");
        }

        /* renamed from: a */
        public C4849a m13473a(FileDownloadHelper.AbstractC4816b bVar) {
            this.f27623d = bVar;
            return this;
        }

        /* renamed from: a */
        public C4849a m13469a(ForegroundServiceConfig iVar) {
            this.f27626g = iVar;
            return this;
        }

        public String toString() {
            return FileDownloadUtils.m13706a("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.f27620a, this.f27621b, this.f27622c, this.f27623d, this.f27624e);
        }
    }
}
