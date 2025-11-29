package d.c.b.a.b;

import a.b.a.h0;
import a.b.a.t;
import d.c.b.a.e.c;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import d.c.b.a.e.r;
import java.io.UnsupportedEncodingException;

/* compiled from: JsonRequest.java */
/* loaded from: classes.dex */
public abstract class g<T> extends c<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f7353c = String.format("application/json; charset=%s", "utf-8");

    /* renamed from: d  reason: collision with root package name */
    private final Object f7354d = new Object();
    @h0
    @t("mLock")

    /* renamed from: e  reason: collision with root package name */
    private p.a<T> f7355e;
    @h0

    /* renamed from: f  reason: collision with root package name */
    private final String f7356f;

    public g(int i2, String str, @h0 String str2, @h0 p.a<T> aVar) {
        super(i2, str, aVar);
        this.f7355e = aVar;
        this.f7356f = str2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public abstract p<T> a(m mVar);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public void a(p<T> pVar) {
        p.a<T> aVar;
        synchronized (this.f7354d) {
            aVar = this.f7355e;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }

    @Override // d.c.b.a.e.c
    public void cancel() {
        super.cancel();
        synchronized (this.f7354d) {
            this.f7355e = null;
        }
    }

    @Override // d.c.b.a.e.c
    public byte[] getBody() {
        try {
            if (this.f7356f == null) {
                return null;
            }
            return this.f7356f.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            r.d("Unsupported Encoding while trying to get the bytes of %s using %s", this.f7356f, "utf-8");
            return null;
        }
    }

    @Override // d.c.b.a.e.c
    public String getBodyContentType() {
        return f7353c;
    }

    @Override // d.c.b.a.e.c
    @Deprecated
    public byte[] getPostBody() {
        return getBody();
    }
}
