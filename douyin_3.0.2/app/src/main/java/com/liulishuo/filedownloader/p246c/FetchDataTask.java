package com.liulishuo.filedownloader.p246c;

import android.os.SystemClock;
import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p249f.FileDownloadOutputStream;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.c.g */
/* loaded from: classes2.dex */
public class FetchDataTask {

    /* renamed from: a */
    static final int f25121a = 4096;

    /* renamed from: b */
    long f25122b;

    /* renamed from: c */
    private final ProcessCallback f25123c;

    /* renamed from: d */
    private final int f25124d;

    /* renamed from: e */
    private final int f25125e;

    /* renamed from: f */
    private final DownloadRunnable f25126f;

    /* renamed from: g */
    private final FileDownloadConnection f25127g;

    /* renamed from: h */
    private final boolean f25128h;

    /* renamed from: i */
    private final long f25129i;

    /* renamed from: j */
    private final long f25130j;

    /* renamed from: k */
    private final long f25131k;

    /* renamed from: l */
    private final String f25132l;

    /* renamed from: m */
    private FileDownloadOutputStream f25133m;

    /* renamed from: n */
    private volatile boolean f25134n;

    /* renamed from: o */
    private final FileDownloadDatabase f25135o;

    /* renamed from: p */
    private volatile long f25136p;

    /* renamed from: q */
    private volatile long f25137q;

    /* renamed from: a */
    public void m11559a() {
        this.f25134n = true;
    }

    private FetchDataTask(FileDownloadConnection bVar, ConnectionProfile bVar2, DownloadRunnable eVar, int i, int i2, boolean z, ProcessCallback hVar, String str) {
        this.f25136p = 0L;
        this.f25137q = 0L;
        this.f25123c = hVar;
        this.f25132l = str;
        this.f25127g = bVar;
        this.f25128h = z;
        this.f25126f = eVar;
        this.f25125e = i2;
        this.f25124d = i;
        this.f25135o = CustomComponentHolder.m11647a().m11640c();
        this.f25129i = bVar2.f25033b;
        this.f25130j = bVar2.f25035d;
        this.f25122b = bVar2.f25034c;
        this.f25131k = bVar2.f25036e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f9, code lost:
        throw new com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11558b() throws java.io.IOException, java.lang.IllegalAccessException, java.lang.IllegalArgumentException, com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.filedownloader.p246c.FetchDataTask.m11558b():void");
    }

    /* renamed from: c */
    private void m11557c() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (FileDownloadUtils.m11312a(this.f25122b - this.f25136p, elapsedRealtime - this.f25137q)) {
            m11556d();
            this.f25136p = this.f25122b;
            this.f25137q = elapsedRealtime;
        }
    }

    /* renamed from: d */
    private void m11556d() {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.f25133m.mo11374a();
            z = true;
        } catch (IOException e) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e);
            }
            z = false;
        }
        if (z) {
            if (this.f25125e >= 0) {
                this.f25135o.mo11698a(this.f25124d, this.f25125e, this.f25122b);
            } else {
                this.f25123c.mo11542c();
            }
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.f25124d), Integer.valueOf(this.f25125e), Long.valueOf(this.f25122b), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    /* compiled from: FetchDataTask.java */
    /* renamed from: com.liulishuo.filedownloader.c.g$a */
    /* loaded from: classes2.dex */
    public static class C4412a {

        /* renamed from: a */
        DownloadRunnable f25138a;

        /* renamed from: b */
        FileDownloadConnection f25139b;

        /* renamed from: c */
        ConnectionProfile f25140c;

        /* renamed from: d */
        ProcessCallback f25141d;

        /* renamed from: e */
        String f25142e;

        /* renamed from: f */
        Boolean f25143f;

        /* renamed from: g */
        Integer f25144g;

        /* renamed from: h */
        Integer f25145h;

        /* renamed from: a */
        public C4412a m11553a(FileDownloadConnection bVar) {
            this.f25139b = bVar;
            return this;
        }

        /* renamed from: a */
        public C4412a m11552a(ConnectionProfile bVar) {
            this.f25140c = bVar;
            return this;
        }

        /* renamed from: a */
        public C4412a m11550a(ProcessCallback hVar) {
            this.f25141d = hVar;
            return this;
        }

        /* renamed from: a */
        public C4412a m11549a(String str) {
            this.f25142e = str;
            return this;
        }

        /* renamed from: a */
        public C4412a m11548a(boolean z) {
            this.f25143f = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: a */
        public C4412a m11551a(DownloadRunnable eVar) {
            this.f25138a = eVar;
            return this;
        }

        /* renamed from: a */
        public C4412a m11554a(int i) {
            this.f25144g = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C4412a m11547b(int i) {
            this.f25145h = Integer.valueOf(i);
            return this;
        }

        /* renamed from: a */
        public FetchDataTask m11555a() throws IllegalArgumentException {
            FileDownloadConnection bVar;
            ConnectionProfile bVar2;
            Integer num;
            if (this.f25143f != null && (bVar = this.f25139b) != null && (bVar2 = this.f25140c) != null && this.f25141d != null && this.f25142e != null && (num = this.f25145h) != null && this.f25144g != null) {
                return new FetchDataTask(bVar, bVar2, this.f25138a, num.intValue(), this.f25144g.intValue(), this.f25143f.booleanValue(), this.f25141d, this.f25142e);
            }
            throw new IllegalArgumentException();
        }
    }
}
