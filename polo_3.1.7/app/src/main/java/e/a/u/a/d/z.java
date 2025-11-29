package e.a.u.a.d;

import com.amazonaws.logging.LogFactory;
import e.a.m.f;
import e.a.o.c;
import e.a.v.a;
import java.io.InputStream;

/* compiled from: S3XmlResponseHandler.java */
/* loaded from: classes.dex */
public class z<T> extends b<T> {

    /* renamed from: d  reason: collision with root package name */
    public static final c f7800d = LogFactory.a("com.amazonaws.request");

    /* renamed from: c  reason: collision with root package name */
    public a<T, InputStream> f7801c;

    public z(a<T, InputStream> aVar) {
        this.f7801c = aVar;
    }

    @Override // e.a.m.g
    public e.a.c<T> a(f fVar) throws Exception {
        e.a.c<T> b2 = b(fVar);
        fVar.b();
        if (this.f7801c != null) {
            f7800d.e("Beginning to parse service response XML");
            T a2 = this.f7801c.a(fVar.a());
            f7800d.e("Done parsing service response XML");
            b2.a((e.a.c<T>) a2);
        }
        return b2;
    }
}
