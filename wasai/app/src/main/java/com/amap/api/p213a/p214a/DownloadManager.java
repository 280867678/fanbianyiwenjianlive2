package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.ix */
/* loaded from: classes.dex */
public class DownloadManager {

    /* renamed from: a */
    private HttpUrlUtil f10288a;

    /* renamed from: b */
    private AbstractC2158ja f10289b;

    /* compiled from: DownloadManager.java */
    /* renamed from: com.amap.api.a.a.ix$a */
    /* loaded from: classes.dex */
    public interface AbstractC2152a {
        void onDownload(byte[] bArr, long j);

        void onException(Throwable th);

        void onFinish();

        void onStop();
    }

    public DownloadManager(AbstractC2158ja jaVar) {
        this(jaVar, 0L, -1L);
    }

    public DownloadManager(AbstractC2158ja jaVar, long j, long j2) {
        this(jaVar, j, j2, false);
    }

    public DownloadManager(AbstractC2158ja jaVar, long j, long j2, boolean z) {
        this.f10289b = jaVar;
        this.f10288a = new HttpUrlUtil(this.f10289b.f10311a, this.f10289b.f10312b, jaVar.f10313c == null ? null : jaVar.f10313c, z);
        this.f10288a.m14404b(j2);
        this.f10288a.m14413a(j);
    }

    /* renamed from: a */
    public void m14416a(AbstractC2152a aVar) {
        this.f10288a.m14411a(this.f10289b.getURL(), this.f10289b.isIPRequest(), this.f10289b.getIPDNSName(), this.f10289b.getRequestHead(), this.f10289b.getParams(), this.f10289b.getEntityBytes(), aVar);
    }

    /* renamed from: a */
    public void m14417a() {
        this.f10288a.m14415a();
    }
}
