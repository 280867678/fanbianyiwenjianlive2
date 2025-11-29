package d.e.c;

import android.os.Handler;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.data.model.h;
import com.duoduo.data.model.t;
import com.duoduo.media.i;
import com.duoduo.util.b0;
import com.duoduo.util.c;
import com.duoduo.util.g;
import com.duoduo.util.k0;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.duoduo.util.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

/* compiled from: DlTask.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: k  reason: collision with root package name */
    private static final String f8212k = "Downloader";
    private static final int l = 262144;

    /* renamed from: a  reason: collision with root package name */
    private Handler f8213a;

    /* renamed from: b  reason: collision with root package name */
    private h f8214b;

    /* renamed from: h  reason: collision with root package name */
    private int f8220h;

    /* renamed from: c  reason: collision with root package name */
    private h f8215c = new h();

    /* renamed from: d  reason: collision with root package name */
    private boolean f8216d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8217e = true;

    /* renamed from: f  reason: collision with root package name */
    private int f8218f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f8219g = 0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8221i = false;

    /* renamed from: j  reason: collision with root package name */
    private Runnable f8222j = new b();

    /* compiled from: DlTask.java */
    /* loaded from: classes.dex */
    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.a() < 15) {
                e.this.a(i.NOT_ENOUGH_SPACE, new Exception("Thread run"), "run no enough space");
            } else if (e.this.f8214b == null) {
                e.this.a(i.PARAM_ERROR, new Exception("Thread run"), "dlInfo obj is null");
            } else {
                if (e.this.f8214b.f3635e == 0) {
                    e.this.f8214b.f3635e = Math.min(e.this.f8214b.f3635e, p.i(e.this.f8214b.f3638h));
                }
                e.this.a(d.DOWNLOADING);
                e eVar = e.this;
                eVar.b(eVar.f8214b.f3639i, e.this.f8214b.f3638h);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(h hVar, Handler handler) {
        this.f8213a = handler;
        this.f8214b = hVar;
        if (hVar == null || hVar.f3640j != f.Cache) {
            this.f8220h = d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES;
        } else {
            this.f8220h = 131072;
        }
    }

    private void j() {
        if (k0.e(this.f8214b.f3637g)) {
            h hVar = this.f8214b;
            d.e.c.b.d();
            hVar.f3637g = d.e.c.b.b(this.f8214b);
        }
        o0.d(g.UMENGEVENT_DOWNLOAD, g.SUCCESS);
        h hVar2 = this.f8214b;
        hVar2.f3635e = hVar2.f3632b;
        hVar2.f3636f = 100;
        hVar2.f3641k = d.COMPLETED;
        if (hVar2.f3640j.a(h.DOWNLOAD) && p.p(this.f8214b.f3638h)) {
            boolean z = c.c() != 0;
            if (com.duoduo.media.e.x().a(this.f8214b.f3638h)) {
                h hVar3 = this.f8214b;
                boolean b2 = p.b(hVar3.f3638h, hVar3.f3637g);
                com.duoduo.util.v0.a.a(f8212k, "下载完毕3：cpResult(" + b2 + ")");
            } else if (z) {
                h hVar4 = this.f8214b;
                boolean b3 = p.b(hVar4.f3638h, hVar4.f3637g);
                boolean d2 = p.d(this.f8214b.f3638h);
                com.duoduo.util.v0.a.a(f8212k, "下载完毕1：cpResult(" + b3 + "), delResult(" + d2 + ")");
            } else {
                h hVar5 = this.f8214b;
                boolean c2 = p.c(hVar5.f3638h, hVar5.f3637g);
                com.duoduo.util.v0.a.a(f8212k, "下载完毕2：mvResult(" + c2 + ")");
            }
        }
    }

    private boolean k() {
        com.duoduo.util.v0.a.e();
        com.duoduo.util.v0.a.b(f8212k, "retry time:" + this.f8218f + " mTotalRetryTimes:" + this.f8219g);
        StringBuilder sb = new StringBuilder();
        sb.append("mTotalRetryTimes:");
        sb.append(this.f8219g);
        com.duoduo.util.v0.a.b(f8212k, sb.toString());
        this.f8218f = this.f8218f + 1;
        this.f8219g++;
        if (this.f8218f > 3 || this.f8219g > 200) {
            return false;
        }
        this.f8216d = false;
        com.duoduo.util.v0.a.c(f8212k, this.f8214b.f3631a.f3688b + "  重试：" + this.f8218f + ", URL:" + this.f8214b.f3639i);
        this.f8222j.run();
        return true;
    }

    public void b(boolean z) {
        if (!this.f8216d) {
            a(z);
        } else {
            c(z);
        }
    }

    public h c() {
        return this.f8214b;
    }

    public d d() {
        h hVar = this.f8214b;
        if (hVar == null) {
            return d.FAILED;
        }
        return hVar.f3641k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t e() {
        h hVar = this.f8214b;
        if (hVar == null) {
            return null;
        }
        return hVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return !this.f8216d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.f8214b.f3641k = d.FAILED;
    }

    public synchronized void h() {
        if (f()) {
            com.duoduo.util.v0.a.c(f8212k, "不要重复开始");
            return;
        }
        if (k0.e(this.f8214b.f3637g)) {
            h hVar = this.f8214b;
            d.e.c.b.d();
            hVar.f3637g = d.e.c.b.b(this.f8214b);
        }
        if (p.p(this.f8214b.f3637g)) {
            long i2 = p.i(this.f8214b.f3637g);
            if (i2 != 0) {
                this.f8214b.f3635e = i2;
                this.f8214b.f3632b = i2;
                this.f8214b.f3636f = 100;
                b((int) i2);
                a(d.COMPLETED);
                return;
            }
        }
        if (k0.e(this.f8214b.f3639i)) {
            this.f8214b.f3639i = this.f8214b.d();
        }
        this.f8216d = false;
        this.f8217e = true;
        this.f8218f = 0;
        this.f8219g = 0;
        a(d.DOWNLOADING);
        Thread thread = new Thread(this.f8222j);
        thread.setName("DownloadTask-" + this.f8214b.f3631a.f3688b + " :Q" + this.f8214b.n);
        thread.start();
    }

    public void i() {
        com.duoduo.util.v0.a.c(f8212k, "用户stop");
        com.duoduo.util.v0.a.c("mCancelDownload", "DlTask183");
        this.f8216d = true;
        a(d.DELETE);
    }

    public void c(boolean z) {
        h hVar = this.f8214b;
        if (hVar.f3641k == d.COMPLETED || !this.f8216d) {
            return;
        }
        if (z) {
            a(d.WAITING);
        } else {
            hVar.f3641k = d.WAITING;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        h hVar = this.f8214b;
        if (hVar.f3641k != d.COMPLETED) {
            hVar.f3641k = d.PAUSE;
            this.f8221i = true;
            this.f8216d = true;
            com.duoduo.util.v0.a.b("mCancelDownload", "DlTask212");
        }
    }

    public void a(boolean z) {
        com.duoduo.util.v0.a.c(f8212k, "用户暂停");
        h hVar = this.f8214b;
        if (hVar.f3641k != d.COMPLETED) {
            if (!this.f8216d) {
                if (!z) {
                    hVar.f3641k = d.PAUSE;
                }
                this.f8216d = true;
                com.duoduo.util.v0.a.b("mCancelDownload", "DlTask166");
            } else if (z) {
                a(d.PAUSE);
                com.duoduo.util.v0.a.b("DlState.PAUSE", "DlTask170");
            } else {
                hVar.f3641k = d.PAUSE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:26|27|(5:(3:111|29|(3:31|32|(1:118)(1:71)))|(2:53|(0)(0))|115|56|(2:117|58)(2:59|(0)(0)))|108|35|(1:37)(1:38)|39|(3:41|42|43)|(1:45)(1:46)|47|48|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
        a(d.e.c.d.PAUSE);
        com.duoduo.util.v0.a.b(d.e.c.e.f8212k, "mCancelDownload");
        com.duoduo.util.v0.a.b("DlState.PAUSE", "DlTask402");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008a, code lost:
        r17 = r4;
        r11 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0136, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0137, code lost:
        r11 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01da, code lost:
        r10.disconnect();
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00f6 A[EDGE_INSN: B:118:0x00f6->B:61:0x00f6 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012a A[LOOP:0: B:21:0x0075->B:71:0x012a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.c.e.b(java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f8217e = true;
    }

    private boolean a(String str, String str2) {
        if (k0.e(str)) {
            this.f8214b.l = new Exception("Url is null");
            a(i.PARAM_ERROR, new Exception(), "Check url is empty");
            return false;
        } else if (!k0.e(str2)) {
            return true;
        } else {
            this.f8214b.l = new Exception("cacheFilePath is null");
            a(i.PARAM_ERROR, new Exception(), "Check cache path is empty");
            return false;
        }
    }

    private RandomAccessFile a(String str) {
        Exception e2;
        IOException e3;
        RandomAccessFile randomAccessFile = null;
        try {
            long min = Math.min(this.f8214b.f3635e, p.i(str));
            if (min != this.f8214b.f3632b || min == 0 || min == -1) {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(str), "rwd");
                if (min != 0) {
                    try {
                        if ((min <= this.f8214b.f3632b || this.f8214b.f3632b <= 0) && this.f8214b.f3632b > 0) {
                            randomAccessFile2.seek(min);
                            return randomAccessFile2;
                        }
                    } catch (FileNotFoundException e4) {
                        e2 = e4;
                        randomAccessFile = randomAccessFile2;
                        com.duoduo.util.v0.a.a(f8212k, e2);
                        boolean a2 = r.a();
                        if (!p.p(str) || a2) {
                            i iVar = i.DOWNLOAD_FILE_NOT_FOUND;
                            a(iVar, e2, "CachePath:" + str);
                        } else {
                            i iVar2 = i.NO_SDCARD_PERMISSION;
                            a(iVar2, e2, "CachePath:" + str);
                        }
                        return randomAccessFile;
                    } catch (IOException e5) {
                        e3 = e5;
                        randomAccessFile = randomAccessFile2;
                        e3.printStackTrace();
                        r.a(randomAccessFile);
                        i iVar3 = i.FILE_IO_ERROR;
                        a(iVar3, e3, "CachePath:" + str);
                        return randomAccessFile;
                    }
                }
                this.f8214b.f3632b = 0L;
                this.f8214b.f3635e = 0L;
                randomAccessFile2.seek(0L);
                return randomAccessFile2;
            }
            this.f8214b.f3635e = this.f8214b.f3632b;
            this.f8214b.f3636f = 100;
            a(d.COMPLETED);
            return null;
        } catch (FileNotFoundException e6) {
            e2 = e6;
        } catch (IOException e7) {
            e3 = e7;
        }
    }

    private HttpURLConnection a(String str, long j2) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestProperty(d.g.a.a.a.HEADER_ACCEPT_ENCODING, "identity");
            try {
                httpURLConnection.setRequestMethod("GET");
                h hVar = this.f8214b;
                if (hVar.f3632b <= 0) {
                    hVar.f3632b = httpURLConnection.getContentLength();
                    com.duoduo.util.v0.a.c(f8212k, "文件总大小：" + this.f8214b.f3632b);
                    b((int) this.f8214b.f3632b);
                    h hVar2 = this.f8214b;
                    long j3 = hVar2.f3632b;
                    if (j3 > 0) {
                        long i2 = p.i(hVar2.f3638h);
                        boolean z = true;
                        boolean z2 = j3 == i2;
                        h hVar3 = this.f8214b;
                        if (hVar3.f3632b != p.i(hVar3.f3637g)) {
                            z = false;
                        }
                        if (z || z2) {
                            a(d.COMPLETED);
                            httpURLConnection.disconnect();
                            return null;
                        }
                    } else {
                        httpURLConnection.disconnect();
                        a(i.UNKNOWN_FILE_LENGTH, new Exception(""), "getConnection Length error");
                        o0.d(g.UMENGEVENT_HOST_TEST, "" + i.UNKNOWN_FILE_LENGTH);
                        return null;
                    }
                } else {
                    httpURLConnection.setRequestProperty("Range", "bytes=" + j2 + "-" + this.f8214b.f3632b);
                }
                return httpURLConnection;
            } catch (ProtocolException e2) {
                i iVar = i.PROTOCOL_ERROR;
                a(iVar, e2, "Url" + str);
                httpURLConnection.disconnect();
                return null;
            }
        } catch (IOException e3) {
            i iVar2 = i.OPEN_CONNECTION_ERROR;
            a(iVar2, e3, "Url:" + str);
            o0.d(g.UMENGEVENT_HOST_TEST, "" + i.OPEN_CONNECTION_ERROR);
            return null;
        }
    }

    private void b(int i2) {
        h hVar = this.f8214b;
        long j2 = i2;
        hVar.f3632b = j2;
        this.f8215c.a(hVar);
        d.e.b.e.b.k().a(this.f8214b.a(), j2);
        if (this.f8213a != null) {
            int ordinal = g.FILE_LENGTH_REPORT.ordinal();
            Handler handler = this.f8213a;
            handler.sendMessage(handler.obtainMessage(ordinal, i2, 0, this.f8215c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(i iVar, Exception exc, String str) {
        if (this.f8214b.f3641k != d.PAUSE) {
            com.duoduo.util.v0.a.b(f8212k, iVar.toString());
            if (iVar == i.NETWORK_UNAVAILABLE || iVar == i.PARAM_ERROR || iVar == i.NOT_ENOUGH_SPACE || !k()) {
                com.duoduo.util.v0.a.b("mCancelDownload", "DlTask481");
                this.f8216d = true;
                h hVar = this.f8214b;
                hVar.f3641k = d.FAILED;
                hVar.m = iVar;
                this.f8215c.a(hVar);
                o0.d(g.UMENGEVENT_DOWNLOAD, iVar.toString());
                if (this.f8213a != null) {
                    this.f8213a.sendMessage(this.f8213a.obtainMessage(g.ERROR.ordinal(), iVar.ordinal(), 0, this.f8215c));
                }
            }
        }
    }

    private void a(int i2) {
        h hVar = this.f8214b;
        if (hVar.f3641k != d.PAUSE) {
            hVar.f3635e = i2;
            long j2 = hVar.f3632b;
            if (j2 != 0) {
                double d2 = hVar.f3635e;
                Double.isNaN(d2);
                double d3 = j2;
                Double.isNaN(d3);
                int i3 = (int) ((d2 * 100.0d) / d3);
                if (i3 > 100) {
                    i3 = 100;
                }
                this.f8214b.f3636f = i3;
            }
            this.f8215c.a(this.f8214b);
            if (b0.a("db_report_progress_func", Constants.mBusyControlThreshold).booleanValue() || this.f8215c.f3636f == 100) {
                d.e.b.e.b.k().b(this.f8215c);
            }
            if (this.f8213a != null) {
                int ordinal = g.PROGRESS_REPORT.ordinal();
                Handler handler = this.f8213a;
                handler.sendMessage(handler.obtainMessage(ordinal, 0, 0, this.f8215c));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar) {
        com.duoduo.util.v0.a.c(f8212k, "notifyStateChanged: " + dVar.toString());
        if (dVar != d.DOWNLOADING) {
            this.f8216d = true;
            com.duoduo.util.v0.a.b("mCancelDownload", "DlTask525");
        }
        if (dVar == this.f8214b.f3641k) {
            if (dVar == d.PAUSE && this.f8221i) {
                this.f8221i = false;
                dVar = d.WAITING;
            } else {
                return;
            }
        }
        if (dVar == d.COMPLETED) {
            j();
        }
        this.f8214b.f3641k = dVar;
        if (dVar == d.COMPLETED || dVar == d.PAUSE || dVar == d.FAILED) {
            d.e.b.e.b.k().b(this.f8214b);
        }
        this.f8215c.a(this.f8214b);
        if (this.f8213a != null) {
            int ordinal = g.STATE_CHANGED.ordinal();
            Handler handler = this.f8213a;
            handler.sendMessage(handler.obtainMessage(ordinal, dVar.ordinal(), 0, this.f8215c));
        }
    }
}
