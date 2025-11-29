package e.a.u.a.e;

import e.a.p.i;
import e.a.p.j;
import e.a.p.k;

/* compiled from: S3ServiceMetric.java */
/* loaded from: classes.dex */
public class a extends j implements i {

    /* renamed from: c  reason: collision with root package name */
    public static final c f7802c = new C0071a(a("DownloadThroughput"));

    /* renamed from: d  reason: collision with root package name */
    public static final a f7803d = new a(a("DownloadByteCount"));

    /* renamed from: e  reason: collision with root package name */
    public static final c f7804e = new b(a("UploadThroughput"));

    /* renamed from: f  reason: collision with root package name */
    public static final a f7805f = new a(a("UploadByteCount"));

    /* renamed from: g  reason: collision with root package name */
    public static final a[] f7806g = {f7802c, f7803d, f7804e, f7805f};

    /* renamed from: b  reason: collision with root package name */
    public final String f7807b;

    /* compiled from: S3ServiceMetric.java */
    /* renamed from: e.a.u.a.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0071a extends c {
        public C0071a(String str) {
            super(str, null);
        }
    }

    /* compiled from: S3ServiceMetric.java */
    /* loaded from: classes.dex */
    public static class b extends c {
        public b(String str) {
            super(str, null);
        }
    }

    /* compiled from: S3ServiceMetric.java */
    /* loaded from: classes.dex */
    public static abstract class c extends a implements k {
        public /* synthetic */ c(String str, C0071a aVar) {
            this(str);
        }

        public c(String str) {
            super(str, null);
        }
    }

    public /* synthetic */ a(String str, C0071a aVar) {
        this(str);
    }

    public static final String a(String str) {
        return "S3" + str;
    }

    @Override // e.a.p.j, e.a.p.e
    public String name() {
        return this.f7807b;
    }

    public a(String str) {
        this.f7807b = str;
    }

    public static a[] a() {
        return (a[]) f7806g.clone();
    }
}
