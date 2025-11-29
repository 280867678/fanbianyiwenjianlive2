package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.p213a.p214a.DownloadManager;
import com.amap.api.p213a.p214a.IDownloadListener;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.amap.api.a.a.bb */
/* loaded from: classes.dex */
public class NetFileFetch implements DownloadManager.AbstractC2152a {

    /* renamed from: a */
    SiteInfoBean f8714a;

    /* renamed from: d */
    long f8717d;

    /* renamed from: f */
    OfflineDBOperation f8719f;

    /* renamed from: h */
    AbstractC1995a f8721h;

    /* renamed from: i */
    private Context f8722i;

    /* renamed from: j */
    private IDownloadListener f8723j;

    /* renamed from: k */
    private String f8724k;

    /* renamed from: l */
    private TimeoutDownloadManager f8725l;

    /* renamed from: m */
    private FileAccessI f8726m;

    /* renamed from: b */
    long f8715b = 0;

    /* renamed from: c */
    long f8716c = 0;

    /* renamed from: e */
    boolean f8718e = true;

    /* renamed from: g */
    long f8720g = 0;

    /* renamed from: n */
    private boolean f8727n = false;

    /* compiled from: NetFileFetch.java */
    /* renamed from: com.amap.api.a.a.bb$a */
    /* loaded from: classes.dex */
    public interface AbstractC1995a {
        /* renamed from: c */
        void mo16002c();
    }

    public NetFileFetch(SiteInfoBean bdVar, String str, Context context, IDownloadListener biVar) throws IOException {
        this.f8714a = null;
        this.f8719f = OfflineDBOperation.m16043a(context.getApplicationContext());
        this.f8714a = bdVar;
        this.f8722i = context;
        this.f8724k = str;
        this.f8723j = biVar;
        m16008d();
    }

    /* renamed from: c */
    private void m16009c() throws IOException {
        OfflineDownloadRequest bjVar = new OfflineDownloadRequest(this.f8724k);
        bjVar.setConnectionTimeout(1800000);
        bjVar.setSoTimeout(1800000);
        this.f8725l = new TimeoutDownloadManager(bjVar, this.f8715b, this.f8716c, MapsInitializer.getProtocol() == 2);
        this.f8726m = new FileAccessI(this.f8714a.m15999b() + File.separator + this.f8714a.m15998c(), this.f8715b);
    }

    /* renamed from: d */
    private void m16008d() {
        File file = new File(this.f8714a.m15999b() + this.f8714a.m15998c());
        if (file.exists()) {
            this.f8718e = false;
            this.f8715b = file.length();
            try {
                this.f8717d = m16005g();
                this.f8716c = this.f8717d;
            } catch (IOException unused) {
                IDownloadListener biVar = this.f8723j;
                if (biVar != null) {
                    biVar.mo15950a(IDownloadListener.EnumC2001a.file_io_exception);
                }
            }
        } else {
            this.f8715b = 0L;
            this.f8716c = 0L;
        }
    }

    /* renamed from: a */
    public void m16013a() {
        try {
            if (C2044en.m15377d(this.f8722i)) {
                m16006f();
                if (AuthManager.f9871a == 1) {
                    if (!m16007e()) {
                        this.f8718e = true;
                    }
                    if (this.f8718e) {
                        this.f8717d = m16005g();
                        if (this.f8717d == -1) {
                            Utility.m15975a("File Length is not known!");
                        } else if (this.f8717d == -2) {
                            Utility.m15975a("File is not access!");
                        } else {
                            this.f8716c = this.f8717d;
                        }
                        this.f8715b = 0L;
                    }
                    if (this.f8723j != null) {
                        this.f8723j.mo15949n();
                    }
                    if (this.f8715b >= this.f8716c) {
                        onFinish();
                        return;
                    }
                    m16009c();
                    this.f8725l.m14416a(this);
                } else if (this.f8723j != null) {
                    this.f8723j.mo15950a(IDownloadListener.EnumC2001a.amap_exception);
                }
            } else if (this.f8723j != null) {
                this.f8723j.mo15950a(IDownloadListener.EnumC2001a.network_exception);
            }
        } catch (AMapException e) {
            SDKLogHandler.m14807c(e, "SiteFileFetch", "download");
            IDownloadListener biVar = this.f8723j;
            if (biVar != null) {
                biVar.mo15950a(IDownloadListener.EnumC2001a.amap_exception);
            }
        } catch (IOException unused) {
            IDownloadListener biVar2 = this.f8723j;
            if (biVar2 != null) {
                biVar2.mo15950a(IDownloadListener.EnumC2001a.file_io_exception);
            }
        }
    }

    /* renamed from: e */
    private boolean m16007e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8714a.m15999b());
        sb.append(File.separator);
        sb.append(this.f8714a.m15998c());
        return new File(sb.toString()).length() >= 10;
    }

    /* renamed from: f */
    private void m16006f() throws AMapException {
        if (AuthManager.f9871a != 1) {
            for (int i = 0; i < 3; i++) {
                try {
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "SiteFileFetch", "authOffLineDownLoad");
                    th.printStackTrace();
                }
                if (AuthManager.m15029a(this.f8722i, C2044en.m15376e())) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NetFileFetch.java */
    /* renamed from: com.amap.api.a.a.bb$b */
    /* loaded from: classes.dex */
    public static class C1996b extends AbstractAMapRequest {

        /* renamed from: d */
        private final String f8728d;

        public C1996b(String str) {
            this.f8728d = str;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public String getURL() {
            return this.f8728d;
        }
    }

    /* renamed from: g */
    private long m16005g() throws IOException {
        Map<String, String> map;
        try {
            map = NetManger.m14390b().m14388b(new C1996b(this.f8714a.m16000a()), MapsInitializer.getProtocol() == 2);
        } catch (AMapCoreException e) {
            e.printStackTrace();
            map = null;
        }
        int i = -1;
        if (map != null) {
            for (String str : map.keySet()) {
                if (HttpConstants.Header.CONTENT_LENGTH.equalsIgnoreCase(str)) {
                    i = Integer.parseInt(map.get(str));
                }
            }
        }
        return i;
    }

    /* renamed from: h */
    private void m16004h() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f8714a != null && currentTimeMillis - this.f8720g > 500) {
            m16003i();
            this.f8720g = currentTimeMillis;
            m16012a(this.f8715b);
        }
    }

    /* renamed from: i */
    private void m16003i() {
        this.f8719f.m16040a(this.f8714a.m15996e(), this.f8714a.m15997d(), this.f8717d, this.f8715b, this.f8716c);
    }

    /* renamed from: a */
    private void m16012a(long j) {
        IDownloadListener biVar;
        long j2 = this.f8717d;
        if (j2 > 0 && (biVar = this.f8723j) != null) {
            biVar.mo15951a(j2, j);
            this.f8720g = System.currentTimeMillis();
        }
    }

    /* renamed from: b */
    public void m16010b() {
        TimeoutDownloadManager jdVar = this.f8725l;
        if (jdVar != null) {
            jdVar.m14417a();
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onStop() {
        if (!this.f8727n) {
            IDownloadListener biVar = this.f8723j;
            if (biVar != null) {
                biVar.mo15947p();
            }
            m16003i();
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onFinish() {
        m16004h();
        IDownloadListener biVar = this.f8723j;
        if (biVar != null) {
            biVar.mo15948o();
        }
        FileAccessI axVar = this.f8726m;
        if (axVar != null) {
            axVar.m16030a();
        }
        AbstractC1995a aVar = this.f8721h;
        if (aVar != null) {
            aVar.mo16002c();
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onException(Throwable th) {
        FileAccessI axVar;
        this.f8727n = true;
        m16010b();
        IDownloadListener biVar = this.f8723j;
        if (biVar != null) {
            biVar.mo15950a(IDownloadListener.EnumC2001a.network_exception);
        }
        if (!(th instanceof IOException) && (axVar = this.f8726m) != null) {
            axVar.m16030a();
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onDownload(byte[] bArr, long j) {
        try {
            this.f8726m.m16029a(bArr);
            this.f8715b = j;
            m16004h();
        } catch (IOException e) {
            e.printStackTrace();
            SDKLogHandler.m14807c(e, "fileAccessI", "fileAccessI.write(byte[] data)");
            IDownloadListener biVar = this.f8723j;
            if (biVar != null) {
                biVar.mo15950a(IDownloadListener.EnumC2001a.file_io_exception);
            }
            TimeoutDownloadManager jdVar = this.f8725l;
            if (jdVar != null) {
                jdVar.m14417a();
            }
        }
    }

    /* renamed from: a */
    public void m16011a(AbstractC1995a aVar) {
        this.f8721h = aVar;
    }
}
