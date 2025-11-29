package com.liulishuo.filedownloader.p270c;

import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p270c.ConnectTask;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;

/* renamed from: com.liulishuo.filedownloader.c.e */
/* loaded from: classes2.dex */
public class DownloadRunnable implements Runnable {

    /* renamed from: a */
    final int f27269a;

    /* renamed from: b */
    private final ConnectTask f27270b;

    /* renamed from: c */
    private final ProcessCallback f27271c;

    /* renamed from: d */
    private final String f27272d;

    /* renamed from: e */
    private final boolean f27273e;

    /* renamed from: f */
    private FetchDataTask f27274f;

    /* renamed from: g */
    private volatile boolean f27275g;

    /* renamed from: h */
    private final int f27276h;

    private DownloadRunnable(int i, int i2, ConnectTask aVar, ProcessCallback hVar, boolean z, String str) {
        this.f27276h = i;
        this.f27269a = i2;
        this.f27275g = false;
        this.f27271c = hVar;
        this.f27272d = str;
        this.f27270b = aVar;
        this.f27273e = z;
    }

    /* renamed from: a */
    public void m14005a() {
        this.f27275g = true;
        FetchDataTask gVar = this.f27274f;
        if (gVar != null) {
            gVar.m13961a();
        }
    }

    /* renamed from: b */
    public void m14004b() {
        m14005a();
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
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p270c.DownloadRunnable.run():void");
    }

    /* renamed from: c */
    private long m14003c() {
        FileDownloadDatabase c = CustomComponentHolder.m14049a().m14042c();
        if (this.f27269a >= 0) {
            for (ConnectionModel aVar : c.mo14082c(this.f27276h)) {
                if (aVar.m13543b() == this.f27269a) {
                    return aVar.m13538d();
                }
            }
            return 0L;
        }
        FileDownloadModel b = c.mo14087b(this.f27276h);
        if (b != null) {
            return b.m13572g();
        }
        return 0L;
    }

    /* compiled from: DownloadRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.e$a */
    /* loaded from: classes2.dex */
    public static class C4798a {

        /* renamed from: a */
        private final ConnectTask.C4788a f27277a = new ConnectTask.C4788a();

        /* renamed from: b */
        private ProcessCallback f27278b;

        /* renamed from: c */
        private String f27279c;

        /* renamed from: d */
        private Boolean f27280d;

        /* renamed from: e */
        private Integer f27281e;

        /* renamed from: a */
        public C4798a m13998a(ProcessCallback hVar) {
            this.f27278b = hVar;
            return this;
        }

        /* renamed from: a */
        public C4798a m14001a(int i) {
            this.f27277a.m14060a(i);
            return this;
        }

        /* renamed from: a */
        public C4798a m13995a(String str) {
            this.f27277a.m14057a(str);
            return this;
        }

        /* renamed from: b */
        public C4798a m13993b(String str) {
            this.f27277a.m14056b(str);
            return this;
        }

        /* renamed from: a */
        public C4798a m13997a(FileDownloadHeader fileDownloadHeader) {
            this.f27277a.m14058a(fileDownloadHeader);
            return this;
        }

        /* renamed from: a */
        public C4798a m13999a(ConnectionProfile bVar) {
            this.f27277a.m14059a(bVar);
            return this;
        }

        /* renamed from: c */
        public C4798a m13992c(String str) {
            this.f27279c = str;
            return this;
        }

        /* renamed from: a */
        public C4798a m13994a(boolean z) {
            this.f27280d = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: a */
        public C4798a m13996a(Integer num) {
            this.f27281e = num;
            return this;
        }

        /* renamed from: a */
        public DownloadRunnable m14002a() {
            if (this.f27278b == null || this.f27279c == null || this.f27280d == null || this.f27281e == null) {
                throw new IllegalArgumentException(FileDownloadUtils.m13706a("%s %s %B", this.f27278b, this.f27279c, this.f27280d));
            }
            ConnectTask a = this.f27277a.m14061a();
            return new DownloadRunnable(a.f27204a, this.f27281e.intValue(), a, this.f27278b, this.f27280d.booleanValue(), this.f27279c);
        }

        /* renamed from: a */
        DownloadRunnable m14000a(ConnectTask aVar) {
            return new DownloadRunnable(aVar.f27204a, 0, aVar, this.f27278b, false, "");
        }
    }
}
