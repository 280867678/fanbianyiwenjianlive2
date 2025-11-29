package d.c.b.a.f;

import d.c.b.a.e.m;

/* compiled from: VAdError.java */
/* loaded from: classes.dex */
public class a extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final m f7477a;

    /* renamed from: b  reason: collision with root package name */
    private long f7478b;

    public a() {
        this.f7477a = null;
    }

    public void a(long j2) {
        this.f7478b = j2;
    }

    public long a() {
        return this.f7478b;
    }

    public a(m mVar) {
        this.f7477a = mVar;
    }

    public a(String str) {
        super(str);
        this.f7477a = null;
    }

    public a(String str, Throwable th) {
        super(str, th);
        this.f7477a = null;
    }

    public a(Throwable th) {
        super(th);
        this.f7477a = null;
    }
}
