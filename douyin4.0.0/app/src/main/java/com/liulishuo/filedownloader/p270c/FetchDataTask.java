package com.liulishuo.filedownloader.p270c;

import android.os.SystemClock;
import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p273f.FileDownloadOutputStream;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.c.g */
/* loaded from: classes2.dex */
public class FetchDataTask {

    /* renamed from: a */
    static final int f27305a = 4096;

    /* renamed from: b */
    long f27306b;

    /* renamed from: c */
    private final ProcessCallback f27307c;

    /* renamed from: d */
    private final int f27308d;

    /* renamed from: e */
    private final int f27309e;

    /* renamed from: f */
    private final DownloadRunnable f27310f;

    /* renamed from: g */
    private final FileDownloadConnection f27311g;

    /* renamed from: h */
    private final boolean f27312h;

    /* renamed from: i */
    private final long f27313i;

    /* renamed from: j */
    private final long f27314j;

    /* renamed from: k */
    private final long f27315k;

    /* renamed from: l */
    private final String f27316l;

    /* renamed from: m */
    private FileDownloadOutputStream f27317m;

    /* renamed from: n */
    private volatile boolean f27318n;

    /* renamed from: o */
    private final FileDownloadDatabase f27319o;

    /* renamed from: p */
    private volatile long f27320p;

    /* renamed from: q */
    private volatile long f27321q;

    /* renamed from: a */
    public void m13961a() {
        this.f27318n = true;
    }

    private FetchDataTask(FileDownloadConnection bVar, ConnectionProfile bVar2, DownloadRunnable eVar, int i, int i2, boolean z, ProcessCallback hVar, String str) {
        this.f27320p = 0L;
        this.f27321q = 0L;
        this.f27307c = hVar;
        this.f27316l = str;
        this.f27311g = bVar;
        this.f27312h = z;
        this.f27310f = eVar;
        this.f27309e = i2;
        this.f27308d = i;
        this.f27319o = CustomComponentHolder.m14049a().m14042c();
        this.f27313i = bVar2.f27217b;
        this.f27314j = bVar2.f27219d;
        this.f27306b = bVar2.f27218c;
        this.f27315k = bVar2.f27220e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f9, code lost:
        throw new com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m13960b() throws java.io.IOException, java.lang.IllegalAccessException, java.lang.IllegalArgumentException, com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p270c.FetchDataTask.m13960b():void");
    }

    /* renamed from: c */
    private void m13959c() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (FileDownloadUtils.m13714a(this.f27306b - this.f27320p, elapsedRealtime - this.f27321q)) {
            m13958d();
            this.f27320p = this.f27306b;
            this.f27321q = elapsedRealtime;
        }
    }

    /* renamed from: d */
    private void m13958d() {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.f27317m.mo13776a();
            z = true;
        } catch (IOException e) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e);
            }
            z = false;
        }
        if (z) {
            if (this.f27309e >= 0) {
                this.f27319o.mo14100a(this.f27308d, this.f27309e, this.f27306b);
            } else {
                this.f27307c.mo13944c();
            }
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.f27308d), Integer.valueOf(this.f27309e), Long.valueOf(this.f27306b), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    /* compiled from: FetchDataTask.java */
    /* renamed from: com.liulishuo.filedownloader.c.g$a */
    /* loaded from: classes2.dex */
    public static class C4801a {

        /* renamed from: a */
        DownloadRunnable f27322a;

        /* renamed from: b */
        FileDownloadConnection f27323b;

        /* renamed from: c */
        ConnectionProfile f27324c;

        /* renamed from: d */
        ProcessCallback f27325d;

        /* renamed from: e */
        String f27326e;

        /* renamed from: f */
        Boolean f27327f;

        /* renamed from: g */
        Integer f27328g;

        /* renamed from: h */
        Integer f27329h;

        /* renamed from: a */
        public C4801a m13955a(FileDownloadConnection bVar) {
            this.f27323b = bVar;
            return this;
        }

        /* renamed from: a */
        public C4801a m13954a(ConnectionProfile bVar) {
            this.f27324c = bVar;
            return this;
        }

        /* renamed from: a */
        public C4801a m13952a(ProcessCallback hVar) {
            this.f27325d = hVar;
            return this;
        }

        /* renamed from: a */
        public C4801a m13951a(String str) {
            this.f27326e = str;
            return this;
        }

        /* renamed from: a */
        public C4801a m13950a(boolean z) {
            this.f27327f = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: a */
        public C4801a m13953a(DownloadRunnable eVar) {
            this.f27322a = eVar;
            return this;
        }

        /* renamed from: a */
        public C4801a m13956a(int i) {
            this.f27328g = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C4801a m13949b(int i) {
            this.f27329h = Integer.valueOf(i);
            return this;
        }

        /* renamed from: a */
        public FetchDataTask m13957a() throws IllegalArgumentException {
            FileDownloadConnection bVar;
            ConnectionProfile bVar2;
            Integer num;
            if (this.f27327f != null && (bVar = this.f27323b) != null && (bVar2 = this.f27324c) != null && this.f27325d != null && this.f27326e != null && (num = this.f27329h) != null && this.f27328g != null) {
                return new FetchDataTask(bVar, bVar2, this.f27322a, num.intValue(), this.f27328g.intValue(), this.f27327f.booleanValue(), this.f27325d, this.f27326e);
            }
            throw new IllegalArgumentException();
        }
    }
}
