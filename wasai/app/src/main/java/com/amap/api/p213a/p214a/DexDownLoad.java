package com.amap.api.p213a.p214a;

import android.content.Context;
import android.content.SharedPreferences;
import com.amap.api.p213a.p214a.DexFileManager;
import com.amap.api.p213a.p214a.DownloadManager;
import com.amap.api.p213a.p214a.DynamicPlugin;
import java.io.File;
import java.io.RandomAccessFile;

/* renamed from: com.amap.api.a.a.hl */
/* loaded from: classes.dex */
public class DexDownLoad implements DownloadManager.AbstractC2152a {

    /* renamed from: a */
    private DexDownloadItem f10059a;

    /* renamed from: b */
    private DownloadManager f10060b;

    /* renamed from: c */
    private SDKInfo f10061c;

    /* renamed from: d */
    private String f10062d;

    /* renamed from: e */
    private RandomAccessFile f10063e;

    /* renamed from: f */
    private Context f10064f;

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onStop() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DexDownLoad.java */
    /* renamed from: com.amap.api.a.a.hl$a */
    /* loaded from: classes.dex */
    public class RunnableC2119a implements Runnable {

        /* renamed from: b */
        private int f10066b;

        /* renamed from: c */
        private DBOperation f10067c;

        /* renamed from: d */
        private String f10068d;

        RunnableC2119a(int i) {
            this.f10066b = i;
        }

        RunnableC2119a(DBOperation heVar, int i) {
            this.f10066b = i;
            this.f10067c = heVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (this.f10066b) {
                case 0:
                    try {
                        if (DexDownLoad.this.m14715b()) {
                            StatisticsEntity jlVar = new StatisticsEntity(DexDownLoad.this.f10064f, DexDownLoad.this.f10061c.m14913a(), DexDownLoad.this.f10061c.m14909b(), "O008");
                            jlVar.m14348a("{\"param_int_first\":0}");
                            StatisticsManager.m14343a(jlVar, DexDownLoad.this.f10064f);
                            DexDownLoad.this.f10060b.m14416a(DexDownLoad.this);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C2127hw.m14617a(th, "dDownLoad", "run()");
                        return;
                    }
                case 1:
                case 2:
                    try {
                        DexFileManager.m14691a(DexDownLoad.this.f10064f, this.f10067c, DexDownLoad.this.f10061c, DexDownLoad.this.f10062d, DexDownLoad.this.f10059a.f10072d);
                        DexFileManager.m14693a(DexDownLoad.this.f10064f, DexDownLoad.this.f10061c);
                        return;
                    } catch (Throwable th2) {
                        C2127hw.m14617a(th2, "dDownLoad", "onFinish2");
                        return;
                    }
                case 3:
                    try {
                        DexFileManager.m14691a(DexDownLoad.this.f10064f, this.f10067c, DexDownLoad.this.f10061c, DexDownLoad.this.f10062d, this.f10068d);
                        DexFileManager.m14693a(DexDownLoad.this.f10064f, DexDownLoad.this.f10061c);
                        return;
                    } catch (Throwable th3) {
                        C2127hw.m14617a(th3, "dDownLoad", "processDownloadedFile()");
                        return;
                    }
                default:
                    return;
            }
        }
    }

    public DexDownLoad(Context context, DexDownloadItem hmVar, SDKInfo glVar) {
        try {
            this.f10064f = context.getApplicationContext();
            this.f10061c = glVar;
            if (hmVar != null) {
                this.f10059a = hmVar;
                this.f10060b = new DownloadManager(new DexDownLoadRequest(this.f10059a));
                this.f10062d = DexFileManager.m14687a(context, this.f10059a.f10069a);
            }
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "DexDownLoad()");
        }
    }

    /* renamed from: a */
    public void m14719a() {
        try {
            LoaderFactory.m14633b().m14636a().submit(new RunnableC2119a(0));
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "startDownload()");
        }
    }

    /* renamed from: b */
    boolean m14715b() {
        DexDownloadItem hmVar = this.f10059a;
        boolean z = hmVar != null && hmVar.m14706d();
        try {
            if (!C2127hw.m14623a(this.f10061c, this.f10059a) || !C2127hw.m14620a(this.f10059a) || !C2127hw.m14624a(this.f10064f, z) || C2127hw.m14625a(this.f10064f, this.f10059a, this.f10061c) || !C2127hw.m14629a(this.f10064f, this.f10061c, this.f10059a)) {
                return false;
            }
            DexFileManager.m14682b(this.f10064f, this.f10061c.m14913a());
            return true;
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "isNeedDownload()");
            return false;
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onDownload(byte[] bArr, long j) {
        try {
            if (this.f10063e == null) {
                File file = new File(this.f10062d);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f10063e = new RandomAccessFile(file, "rw");
            }
            this.f10063e.seek(j);
            this.f10063e.write(bArr);
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "onDownload()");
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onException(Throwable th) {
        try {
            C2127hw.m14619a(this.f10063e);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onFinish() {
        try {
            if (this.f10063e != null) {
                C2127hw.m14619a(this.f10063e);
                String b = this.f10059a.m14708b();
                if (C2127hw.m14615b(this.f10062d, b)) {
                    m14716a(b);
                    StatisticsEntity jlVar = new StatisticsEntity(this.f10064f, this.f10061c.m14913a(), this.f10061c.m14909b(), "O008");
                    jlVar.m14348a("{\"param_int_first\":1}");
                    StatisticsManager.m14343a(jlVar, this.f10064f);
                } else {
                    new File(this.f10062d).delete();
                }
            }
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "onFinish()");
        }
    }

    /* renamed from: a */
    private void m14716a(String str) {
        String c = this.f10059a.m14707c();
        DBOperation heVar = new DBOperation(this.f10064f, DynamicFileDBCreator.m14673a());
        DexFileManager.C2122a.m14678a(heVar, new DynamicPlugin.C2124a(this.f10059a.f10069a, str, this.f10059a.f10070b, c, this.f10059a.f10072d).m14642a("copy").m14644a(), DynamicPlugin.m14653a(this.f10059a.f10069a, this.f10059a.f10070b, c, this.f10059a.f10072d));
        m14718a(this.f10064f, this.f10059a.f10070b);
        try {
            LoaderFactory.m14633b().m14636a().submit(new RunnableC2119a(heVar, 2));
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "onFinish1");
        }
    }

    /* renamed from: a */
    private void m14718a(Context context, String str) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.clear();
            edit.commit();
        } catch (Throwable th) {
            C2127hw.m14617a(th, "dDownLoad", "clearMarker()");
        }
    }
}
