package cn.jpush.android.p158r;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p158r.C1410a;
import cn.jpush.android.p158r.C1421g;
import java.io.File;
import java.util.LinkedHashMap;

/* renamed from: cn.jpush.android.r.f */
/* loaded from: classes.dex */
public class C1420f implements C1410a.AbstractC1412a, C1421g.AbstractC1422a {

    /* renamed from: a */
    private final C1416d f6932a;

    /* renamed from: d */
    private final Handler f6935d;

    /* renamed from: e */
    private C1421g[] f6936e;

    /* renamed from: f */
    private C1410a f6937f;

    /* renamed from: h */
    private int[] f6939h;

    /* renamed from: i */
    private Context f6940i;

    /* renamed from: b */
    private volatile boolean f6933b = false;

    /* renamed from: c */
    private volatile boolean f6934c = false;

    /* renamed from: g */
    private long f6938g = 0;

    public C1420f(Context context, C1416d dVar, Handler handler) {
        this.f6932a = dVar;
        this.f6935d = handler;
        this.f6940i = context;
    }

    /* renamed from: a */
    private void m18119a(C1416d dVar, int i) {
        try {
            Message obtainMessage = this.f6935d.obtainMessage();
            obtainMessage.what = i;
            obtainMessage.obj = dVar;
            this.f6935d.sendMessage(obtainMessage);
            Thread.sleep(10L);
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[notifyUpdate] error, " + th.getMessage());
        }
    }

    /* renamed from: a */
    private boolean m18120a(C1416d dVar) {
        String d;
        C1416d dVar2;
        if (dVar == null) {
            return false;
        }
        try {
            String b = dVar.m18155b();
            File file = new File(b);
            if (!file.exists() || file.length() != dVar.f6917g || (dVar2 = C1414c.m18162a(this.f6940i).get((d = C1320a.m18645d(dVar.f6912b)))) == null) {
                return false;
            }
            Logger.m18398d("InAppDownloadTask", "[checkApkDownloadAlready] keyURL(md5): " + d + ", cacheDownloadPath: " + dVar2.m18155b());
            return b.equals(dVar2.m18155b());
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[checkApkDownloadAlready] error, " + th.getMessage());
            return false;
        }
    }

    /* renamed from: e */
    private void m18113e() {
        try {
            this.f6932a.f6918h = 3;
            m18119a(this.f6932a, 1);
            this.f6936e = new C1421g[1];
            this.f6936e[0] = new C1421g(this.f6932a, 0, this.f6932a.f6916f, this.f6932a.f6917g, this);
            this.f6939h = new int[1];
            JCoreHelper.futureExecutor(this.f6940i, this.f6936e[0]);
            C1374c.m18377a(this.f6932a.f6911a, 1239, this.f6940i);
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[startSingleThreadDownload] download failed, " + th.getMessage());
        }
    }

    /* renamed from: f */
    private void m18112f() {
        try {
            if (m18120a(this.f6932a)) {
                this.f6932a.f6918h = 7;
                this.f6932a.f6919i = 100;
                C1374c.m18377a(this.f6932a.f6911a, 1264, this.f6940i);
                m18119a(this.f6932a, 9);
                Logger.m18398d("InAppDownloadTask", "apk file download already, use install directory, path: " + this.f6932a.m18155b());
                return;
            }
            m18113e();
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[startDownload] error, " + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m18121a() {
        try {
            if (this.f6932a.f6917g > 0) {
                Logger.m18398d("InAppDownloadTask", "no need to request content length!");
                m18112f();
            } else {
                Logger.m18398d("InAppDownloadTask", "start download, first to get download file length");
                this.f6932a.f6918h = 2;
                m18119a(this.f6932a, 6);
                this.f6937f = new C1410a(this.f6932a.f6912b, this);
                JCoreHelper.futureExecutor(this.f6940i, this.f6937f);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[start] download start error, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p158r.C1421g.AbstractC1422a
    /* renamed from: a */
    public synchronized void mo18105a(int i) {
        Logger.m18398d("InAppDownloadTask", "download completed");
        this.f6939h[i] = 7;
        for (int i2 = 0; i2 < this.f6939h.length; i2++) {
            if (this.f6939h[i2] != 7) {
                return;
            }
        }
        if (this.f6932a.f6917g <= 0 || this.f6932a.f6916f == this.f6932a.f6917g) {
            this.f6932a.f6918h = 7;
            this.f6932a.f6919i = 100;
            m18119a(this.f6932a, 4);
            C1374c.m18377a(this.f6932a.f6911a, 1245, this.f6940i);
            Logger.m18398d("InAppDownloadTask", "download completed, file is ok");
            LinkedHashMap<String, C1416d> a = C1414c.m18162a(this.f6940i);
            String d = C1320a.m18645d(this.f6932a.f6912b);
            if (!a.containsKey(d)) {
                a.put(d, this.f6932a);
                C1414c.m18160a(this.f6940i, a);
            }
        } else {
            this.f6932a.f6918h = 8;
            this.f6932a.m18154c();
            m18119a(this.f6932a, 5);
            Logger.m18388w("InAppDownloadTask", "download completed, file is error, reset it");
            C1374c.m18377a(this.f6932a.f6911a, 1244, this.f6940i);
        }
    }

    @Override // cn.jpush.android.p158r.C1421g.AbstractC1422a
    /* renamed from: a */
    public synchronized void mo18104a(int i, int i2, boolean z) {
        try {
            this.f6932a.f6916f += i2;
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f6938g > 1000) {
                this.f6938g = currentTimeMillis;
                this.f6932a.f6919i = (int) ((this.f6932a.f6916f * 100) / this.f6932a.f6917g);
                if (this.f6932a.f6919i % 20 == 0) {
                    Logger.m18392i("InAppDownloadTask", "download progress update, progress: " + i2 + ", percent: " + this.f6932a.f6919i + ", update: " + z);
                }
                if (z) {
                    m18119a(this.f6932a, 2);
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[onProgressChanged] error, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p158r.C1421g.AbstractC1422a
    /* renamed from: a */
    public synchronized void mo18103a(int i, String str) {
        Logger.m18388w("InAppDownloadTask", "[onDownloadError] error:" + str);
        this.f6939h[i] = 8;
        for (int i2 = 0; i2 < this.f6939h.length; i2++) {
            if (this.f6939h[i2] != 7 && this.f6939h[i2] != 8) {
                this.f6936e[i2].m18106g();
                return;
            }
        }
        this.f6932a.f6918h = 8;
        m18119a(this.f6932a, 5);
        C1374c.m18377a(this.f6932a.f6911a, 1244, this.f6940i);
    }

    @Override // cn.jpush.android.p158r.C1410a.AbstractC1412a
    /* renamed from: a */
    public void mo18118a(String str) {
        try {
            if (!this.f6933b && !this.f6934c) {
                this.f6932a.f6918h = 8;
                m18119a(this.f6932a, 5);
                Logger.m18388w("InAppDownloadTask", "connect failed, error: " + str);
                C1374c.m18377a(this.f6932a.f6911a, 1260, this.f6940i);
            }
            this.f6932a.f6918h = this.f6933b ? 4 : 6;
            m18119a(this.f6932a, 7);
            Logger.m18398d("InAppDownloadTask", "user pause or cancel download, isPause: " + this.f6933b + ", isCanceled: " + this.f6934c);
            C1374c.m18377a(this.f6932a.f6911a, 1260, this.f6940i);
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[onConnectFailed] error, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p158r.C1410a.AbstractC1412a
    /* renamed from: a */
    public void mo18117a(boolean z, int i) {
        Logger.m18398d("InAppDownloadTask", "connect success, start download, fileSize: " + i);
        try {
            C1374c.m18377a(this.f6932a.f6911a, 1261, this.f6940i);
            this.f6932a.f6917g = i;
            this.f6932a.f6921k = z;
            m18112f();
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[onConnectSuccess] error, " + th.getMessage());
        }
    }

    /* renamed from: b */
    public void m18116b() {
        C1421g[] gVarArr;
        try {
            this.f6933b = true;
            if (this.f6937f != null && this.f6937f.m18170b()) {
                this.f6937f.m18169c();
            }
            if (this.f6936e != null && this.f6936e.length > 0) {
                for (C1421g gVar : this.f6936e) {
                    if (gVar != null && gVar.m18108e()) {
                        gVar.m18111b();
                        this.f6932a.f6918h = 4;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[pause] pause download failed, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p158r.C1421g.AbstractC1422a
    /* renamed from: b */
    public synchronized void mo18102b(int i) {
        try {
            this.f6939h[i] = 4;
            for (int i2 = 0; i2 < this.f6939h.length; i2++) {
                if (this.f6939h[i2] != 7 && this.f6939h[i2] != 4) {
                    return;
                }
            }
            Logger.m18392i("InAppDownloadTask", "download pause, index: " + i);
            this.f6932a.f6918h = 4;
            m18119a(this.f6932a, 3);
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[onDownloadPaused] error, " + th.getMessage());
        }
    }

    /* renamed from: c */
    public void m18115c() {
        C1421g[] gVarArr;
        try {
            this.f6933b = false;
            if (this.f6937f != null && this.f6937f.m18170b()) {
                this.f6937f.m18169c();
            }
            if (this.f6936e != null && this.f6936e.length > 0) {
                for (C1421g gVar : this.f6936e) {
                    if (gVar != null && gVar.m18107f()) {
                        gVar.m18110c();
                        this.f6932a.f6918h = 3;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[resume] resume download failed, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p158r.C1421g.AbstractC1422a
    /* renamed from: c */
    public synchronized void mo18101c(int i) {
        try {
            this.f6939h[i] = 6;
            for (int i2 = 0; i2 < this.f6939h.length; i2++) {
                if (this.f6939h[i2] != 7 && this.f6939h[i2] != 6) {
                    return;
                }
            }
            Logger.m18392i("InAppDownloadTask", "download cancel, index: " + i);
            this.f6932a.f6918h = 6;
            this.f6932a.m18154c();
            m18119a(this.f6932a, 7);
            C1374c.m18377a(this.f6932a.f6911a, 1243, this.f6940i);
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[onDownloadCanceled] error, " + th.getMessage());
        }
    }

    /* renamed from: d */
    public void m18114d() {
        C1421g[] gVarArr;
        try {
            this.f6934c = true;
            if (this.f6937f != null && this.f6937f.m18170b()) {
                this.f6937f.m18169c();
            }
            if (this.f6936e != null && this.f6936e.length > 0) {
                for (C1421g gVar : this.f6936e) {
                    if (gVar != null && gVar.m18108e()) {
                        gVar.m18109d();
                        this.f6932a.f6918h = 6;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[cancel] cancel download failed, " + th.getMessage());
        }
    }

    @Override // cn.jpush.android.p158r.C1421g.AbstractC1422a
    /* renamed from: d */
    public synchronized void mo18100d(int i) {
        try {
            this.f6939h[i] = 6;
            boolean z = false;
            for (int i2 = 0; i2 < this.f6939h.length; i2++) {
                if (this.f6939h[i2] != 7 && this.f6939h[i2] != 6) {
                    return;
                }
            }
            Logger.m18392i("InAppDownloadTask", "connect error, try download again, index: " + i);
            this.f6932a.f6918h = 3;
            if (this.f6932a.f6921k && this.f6932a.f6922l) {
                z = true;
            }
            if (!z) {
                this.f6932a.m18154c();
            } else {
                m18119a(this.f6932a, 2);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDownloadTask", "[onDownloadTryAgain] error, " + th.getMessage());
        }
    }
}
