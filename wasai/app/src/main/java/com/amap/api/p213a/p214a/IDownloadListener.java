package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.bi */
/* loaded from: classes.dex */
public interface IDownloadListener {
    /* renamed from: a */
    void mo15951a(long j, long j2);

    /* renamed from: a */
    void mo15950a(EnumC2001a aVar);

    /* renamed from: n */
    void mo15949n();

    /* renamed from: o */
    void mo15948o();

    /* renamed from: p */
    void mo15947p();

    /* compiled from: IDownloadListener.java */
    /* renamed from: com.amap.api.a.a.bi$a */
    /* loaded from: classes.dex */
    public enum EnumC2001a {
        amap_exception(-1),
        network_exception(-1),
        file_io_exception(0),
        success_no_exception(1),
        cancel_no_exception(2);
        

        /* renamed from: f */
        private int f8753f;

        EnumC2001a(int i) {
            this.f8753f = i;
        }
    }
}
