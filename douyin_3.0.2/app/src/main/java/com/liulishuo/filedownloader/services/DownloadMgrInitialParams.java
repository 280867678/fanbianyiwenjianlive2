package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.p244a.DefaultConnectionCountAdapter;
import com.liulishuo.filedownloader.p244a.FileDownloadUrlConnection;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p245b.RemitDatabase;
import com.liulishuo.filedownloader.p249f.FileDownloadRandomAccessFile;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.ForegroundServiceConfig;

/* renamed from: com.liulishuo.filedownloader.services.c */
/* loaded from: classes2.dex */
public class DownloadMgrInitialParams {

    /* renamed from: a */
    private final C4460a f25435a;

    public DownloadMgrInitialParams() {
        this.f25435a = null;
    }

    public DownloadMgrInitialParams(C4460a aVar) {
        this.f25435a = aVar;
    }

    /* renamed from: a */
    public int m11088a() {
        C4460a aVar = this.f25435a;
        if (aVar == null) {
            return m11079j();
        }
        Integer num = aVar.f25437b;
        if (num == null) {
            return m11079j();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", num);
        }
        return FileDownloadProperties.m11331a(num.intValue());
    }

    /* renamed from: b */
    public FileDownloadDatabase m11087b() {
        C4460a aVar = this.f25435a;
        if (aVar == null || aVar.f25436a == null) {
            return m11078k();
        }
        FileDownloadDatabase a = this.f25435a.f25436a.mo11344a();
        if (a == null) {
            return m11078k();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize database: %s", a);
        }
        return a;
    }

    /* renamed from: c */
    public FileDownloadHelper.AbstractC4430e m11086c() {
        C4460a aVar = this.f25435a;
        if (aVar == null) {
            return m11077l();
        }
        FileDownloadHelper.AbstractC4430e eVar = aVar.f25438c;
        if (eVar == null) {
            return m11077l();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize output stream: %s", eVar);
        }
        return eVar;
    }

    /* renamed from: d */
    public FileDownloadHelper.AbstractC4427b m11085d() {
        C4460a aVar = this.f25435a;
        if (aVar == null) {
            return m11076m();
        }
        FileDownloadHelper.AbstractC4427b bVar = aVar.f25439d;
        if (bVar == null) {
            return m11076m();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize connection creator: %s", bVar);
        }
        return bVar;
    }

    /* renamed from: e */
    public FileDownloadHelper.AbstractC4426a m11084e() {
        C4460a aVar = this.f25435a;
        if (aVar == null) {
            return m11075n();
        }
        FileDownloadHelper.AbstractC4426a aVar2 = aVar.f25440e;
        if (aVar2 == null) {
            return m11075n();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize connection count adapter: %s", aVar2);
        }
        return aVar2;
    }

    /* renamed from: f */
    public FileDownloadHelper.AbstractC4429d m11083f() {
        C4460a aVar = this.f25435a;
        if (aVar == null) {
            return m11080i();
        }
        FileDownloadHelper.AbstractC4429d dVar = aVar.f25441f;
        if (dVar == null) {
            return m11080i();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize id generator: %s", dVar);
        }
        return dVar;
    }

    /* renamed from: g */
    public ForegroundServiceConfig m11082g() {
        C4460a aVar = this.f25435a;
        if (aVar == null) {
            return m11081h();
        }
        ForegroundServiceConfig iVar = aVar.f25442g;
        if (iVar == null) {
            return m11081h();
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "initial FileDownloader manager with the customize foreground service config: %s", iVar);
        }
        return iVar;
    }

    /* renamed from: h */
    private ForegroundServiceConfig m11081h() {
        return new ForegroundServiceConfig.C4463a().m11010a(true).m11014a();
    }

    /* renamed from: i */
    private FileDownloadHelper.AbstractC4429d m11080i() {
        return new DefaultIdGenerator();
    }

    /* renamed from: j */
    private int m11079j() {
        return FileDownloadProperties.m11332a().f25256e;
    }

    /* renamed from: k */
    private FileDownloadDatabase m11078k() {
        return new RemitDatabase();
    }

    /* renamed from: l */
    private FileDownloadHelper.AbstractC4430e m11077l() {
        return new FileDownloadRandomAccessFile.C4422a();
    }

    /* renamed from: m */
    private FileDownloadHelper.AbstractC4427b m11076m() {
        return new FileDownloadUrlConnection.C4382b();
    }

    /* renamed from: n */
    private FileDownloadHelper.AbstractC4426a m11075n() {
        return new DefaultConnectionCountAdapter();
    }

    /* compiled from: DownloadMgrInitialParams.java */
    /* renamed from: com.liulishuo.filedownloader.services.c$a */
    /* loaded from: classes2.dex */
    public static class C4460a {

        /* renamed from: a */
        FileDownloadHelper.AbstractC4428c f25436a;

        /* renamed from: b */
        Integer f25437b;

        /* renamed from: c */
        FileDownloadHelper.AbstractC4430e f25438c;

        /* renamed from: d */
        FileDownloadHelper.AbstractC4427b f25439d;

        /* renamed from: e */
        FileDownloadHelper.AbstractC4426a f25440e;

        /* renamed from: f */
        FileDownloadHelper.AbstractC4429d f25441f;

        /* renamed from: g */
        ForegroundServiceConfig f25442g;

        /* renamed from: a */
        public void m11074a() {
        }

        /* renamed from: a */
        public C4460a m11069a(FileDownloadHelper.AbstractC4429d dVar) {
            this.f25441f = dVar;
            return this;
        }

        /* renamed from: a */
        public C4460a m11072a(FileDownloadHelper.AbstractC4426a aVar) {
            this.f25440e = aVar;
            return this;
        }

        /* renamed from: a */
        public C4460a m11070a(FileDownloadHelper.AbstractC4428c cVar) {
            this.f25436a = cVar;
            return this;
        }

        /* renamed from: a */
        public C4460a m11073a(int i) {
            if (i > 0) {
                this.f25437b = Integer.valueOf(i);
            }
            return this;
        }

        /* renamed from: a */
        public C4460a m11068a(FileDownloadHelper.AbstractC4430e eVar) {
            this.f25438c = eVar;
            FileDownloadHelper.AbstractC4430e eVar2 = this.f25438c;
            if (eVar2 == null || eVar2.mo11343a() || FileDownloadProperties.m11332a().f25257f) {
                return this;
            }
            throw new IllegalArgumentException("Since the provided FileDownloadOutputStream does not support the seek function, if FileDownloader pre-allocates file size at the beginning of the download, it will can not be resumed from the breakpoint. If you need to ensure that the resumption is available, please add and set the value of 'file.non-pre-allocation' field to 'true' in the 'filedownloader.properties' file which is in your application assets folder manually for resolving this problem.");
        }

        /* renamed from: a */
        public C4460a m11071a(FileDownloadHelper.AbstractC4427b bVar) {
            this.f25439d = bVar;
            return this;
        }

        /* renamed from: a */
        public C4460a m11067a(ForegroundServiceConfig iVar) {
            this.f25442g = iVar;
            return this;
        }

        public String toString() {
            return FileDownloadUtils.m11304a("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.f25436a, this.f25437b, this.f25438c, this.f25439d, this.f25440e);
        }
    }
}
