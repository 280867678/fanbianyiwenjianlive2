package com.liulishuo.filedownloader.p246c;

import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p246c.ConnectTask;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;

/* renamed from: com.liulishuo.filedownloader.c.e */
/* loaded from: classes2.dex */
public class DownloadRunnable implements Runnable {

    /* renamed from: a */
    final int f25085a;

    /* renamed from: b */
    private final ConnectTask f25086b;

    /* renamed from: c */
    private final ProcessCallback f25087c;

    /* renamed from: d */
    private final String f25088d;

    /* renamed from: e */
    private final boolean f25089e;

    /* renamed from: f */
    private FetchDataTask f25090f;

    /* renamed from: g */
    private volatile boolean f25091g;

    /* renamed from: h */
    private final int f25092h;

    private DownloadRunnable(int i, int i2, ConnectTask aVar, ProcessCallback hVar, boolean z, String str) {
        this.f25092h = i;
        this.f25085a = i2;
        this.f25091g = false;
        this.f25087c = hVar;
        this.f25088d = str;
        this.f25086b = aVar;
        this.f25089e = z;
    }

    /* renamed from: a */
    public void m11603a() {
        this.f25091g = true;
        FetchDataTask gVar = this.f25090f;
        if (gVar != null) {
            gVar.m11559a();
        }
    }

    /* renamed from: b */
    public void m11602b() {
        m11603a();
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
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p246c.DownloadRunnable.run():void");
    }

    /* renamed from: c */
    private long m11601c() {
        FileDownloadDatabase c = CustomComponentHolder.m11647a().m11640c();
        if (this.f25085a >= 0) {
            for (ConnectionModel aVar : c.mo11680c(this.f25092h)) {
                if (aVar.m11141b() == this.f25085a) {
                    return aVar.m11136d();
                }
            }
            return 0L;
        }
        FileDownloadModel b = c.mo11685b(this.f25092h);
        if (b != null) {
            return b.m11170g();
        }
        return 0L;
    }

    /* compiled from: DownloadRunnable.java */
    /* renamed from: com.liulishuo.filedownloader.c.e$a */
    /* loaded from: classes2.dex */
    public static class C4409a {

        /* renamed from: a */
        private final ConnectTask.C4399a f25093a = new ConnectTask.C4399a();

        /* renamed from: b */
        private ProcessCallback f25094b;

        /* renamed from: c */
        private String f25095c;

        /* renamed from: d */
        private Boolean f25096d;

        /* renamed from: e */
        private Integer f25097e;

        /* renamed from: a */
        public C4409a m11596a(ProcessCallback hVar) {
            this.f25094b = hVar;
            return this;
        }

        /* renamed from: a */
        public C4409a m11599a(int i) {
            this.f25093a.m11658a(i);
            return this;
        }

        /* renamed from: a */
        public C4409a m11593a(String str) {
            this.f25093a.m11655a(str);
            return this;
        }

        /* renamed from: b */
        public C4409a m11591b(String str) {
            this.f25093a.m11654b(str);
            return this;
        }

        /* renamed from: a */
        public C4409a m11595a(FileDownloadHeader fileDownloadHeader) {
            this.f25093a.m11656a(fileDownloadHeader);
            return this;
        }

        /* renamed from: a */
        public C4409a m11597a(ConnectionProfile bVar) {
            this.f25093a.m11657a(bVar);
            return this;
        }

        /* renamed from: c */
        public C4409a m11590c(String str) {
            this.f25095c = str;
            return this;
        }

        /* renamed from: a */
        public C4409a m11592a(boolean z) {
            this.f25096d = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: a */
        public C4409a m11594a(Integer num) {
            this.f25097e = num;
            return this;
        }

        /* renamed from: a */
        public DownloadRunnable m11600a() {
            if (this.f25094b == null || this.f25095c == null || this.f25096d == null || this.f25097e == null) {
                throw new IllegalArgumentException(FileDownloadUtils.m11304a("%s %s %B", this.f25094b, this.f25095c, this.f25096d));
            }
            ConnectTask a = this.f25093a.m11659a();
            return new DownloadRunnable(a.f25020a, this.f25097e.intValue(), a, this.f25094b, this.f25096d.booleanValue(), this.f25095c);
        }

        /* renamed from: a */
        DownloadRunnable m11598a(ConnectTask aVar) {
            return new DownloadRunnable(aVar.f25020a, 0, aVar, this.f25094b, false, "");
        }
    }
}
