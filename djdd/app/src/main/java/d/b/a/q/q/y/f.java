package d.b.a.q.q.y;

import a.b.a.g0;
import d.b.a.q.k;
import d.b.a.q.q.g;
import d.b.a.q.q.n;
import d.b.a.q.q.o;
import d.b.a.q.q.r;
import java.io.InputStream;
import java.net.URL;

/* compiled from: UrlLoader.java */
/* loaded from: classes.dex */
public class f implements n<URL, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f6924a;

    /* compiled from: UrlLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<URL, InputStream> {
        @Override // d.b.a.q.q.o
        @g0
        public n<URL, InputStream> a(r rVar) {
            return new f(rVar.a(g.class, InputStream.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public f(n<g, InputStream> nVar) {
        this.f6924a = nVar;
    }

    public boolean a(@g0 URL url) {
        return true;
    }

    public n.a<InputStream> a(@g0 URL url, int i2, int i3, @g0 k kVar) {
        return this.f6924a.a(new g(url), i2, i3, kVar);
    }
}
