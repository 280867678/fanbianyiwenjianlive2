package d.c.b.a.b;

import a.b.a.h0;
import a.b.a.t;
import d.c.b.a.d.b;
import d.c.b.a.e.c;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import java.io.UnsupportedEncodingException;

/* compiled from: StringRequest.java */
/* loaded from: classes.dex */
public class j extends c<String> {

    /* renamed from: c  reason: collision with root package name */
    private final Object f7360c = new Object();
    @h0
    @t("mLock")

    /* renamed from: d  reason: collision with root package name */
    private p.a<String> f7361d;

    public j(int i2, String str, @h0 p.a<String> aVar) {
        super(i2, str, aVar);
        this.f7361d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public void a(p<String> pVar) {
        p.a<String> aVar;
        synchronized (this.f7360c) {
            aVar = this.f7361d;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }

    @Override // d.c.b.a.e.c
    public void cancel() {
        super.cancel();
        synchronized (this.f7360c) {
            this.f7361d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public p<String> a(m mVar) {
        String str;
        try {
            str = new String(mVar.f7446b, b.a(mVar.f7447c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(mVar.f7446b);
        }
        return p.a(str, b.a(mVar));
    }
}
