package com.p232b;

/* compiled from: DownloadManager.java */
/* renamed from: com.b.aq */
/* loaded from: classes.dex */
public final class C2542aq {

    /* renamed from: a */
    private C2544ar f12494a;

    /* renamed from: b */
    private AbstractC2547as f12495b;

    /* compiled from: DownloadManager.java */
    /* renamed from: com.b.aq$a */
    /* loaded from: classes.dex */
    public interface AbstractC2543a {
        /* renamed from: a */
        void mo11608a(byte[] bArr, long j);

        /* renamed from: c */
        void mo11605c();

        /* renamed from: d */
        void mo11603d();

        /* renamed from: e */
        void mo11601e();
    }

    public C2542aq(AbstractC2547as asVar) {
        this(asVar, (byte) 0);
    }

    private C2542aq(AbstractC2547as asVar, byte b) {
        this(asVar, (char) 0);
    }

    private C2542aq(AbstractC2547as asVar, char c) {
        this.f12495b = asVar;
        this.f12494a = new C2544ar(this.f12495b.f12511c, this.f12495b.f12512d, asVar.f12513e == null ? null : asVar.f12513e, false);
        this.f12494a.m12452b();
        this.f12494a.m12459a();
    }

    /* renamed from: a */
    public final void m12460a(AbstractC2543a aVar) {
        this.f12494a.m12458a(this.f12495b.mo11579c(), this.f12495b.m12442l(), this.f12495b.mo12166k(), this.f12495b.mo11581a(), this.f12495b.mo11580b(), this.f12495b.mo11683d(), aVar);
    }
}
