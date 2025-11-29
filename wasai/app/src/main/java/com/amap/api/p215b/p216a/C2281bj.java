package com.amap.api.p215b.p216a;

/* compiled from: DownloadManager.java */
/* renamed from: com.amap.api.b.a.bj */
/* loaded from: classes.dex */
public class C2281bj {

    /* renamed from: a */
    private C2283bk f11143a;

    /* renamed from: b */
    private AbstractC2290bm f11144b;

    /* compiled from: DownloadManager.java */
    /* renamed from: com.amap.api.b.a.bj$a */
    /* loaded from: classes.dex */
    public interface AbstractC2282a {
        /* renamed from: a */
        void mo13416a(Throwable th);

        /* renamed from: a */
        void mo13415a(byte[] bArr, long j);

        /* renamed from: c */
        void mo13414c();

        /* renamed from: d */
        void mo13413d();
    }

    public C2281bj(AbstractC2290bm bmVar) {
        this(bmVar, 0L, -1L);
    }

    public C2281bj(AbstractC2290bm bmVar, long j, long j2) {
        this(bmVar, j, j2, false);
    }

    public C2281bj(AbstractC2290bm bmVar, long j, long j2, boolean z) {
        this.f11144b = bmVar;
        this.f11143a = new C2283bk(this.f11144b.f11166f, this.f11144b.f11167g, bmVar.f11168h == null ? null : bmVar.f11168h, z);
        this.f11143a.m13402b(j2);
        this.f11143a.m13410a(j);
    }

    /* renamed from: a */
    public void m13417a(AbstractC2282a aVar) {
        this.f11143a.m13408a(this.f11144b.mo13213d_(), this.f11144b.m13382o(), this.f11144b.m13383n(), this.f11144b.mo13212e(), this.f11144b.mo13249d(), this.f11144b.mo13245h(), aVar);
    }
}
