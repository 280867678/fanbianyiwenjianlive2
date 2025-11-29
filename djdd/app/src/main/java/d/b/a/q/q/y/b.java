package d.b.a.q.q.y;

import a.b.a.g0;
import a.b.a.h0;
import d.b.a.q.j;
import d.b.a.q.k;
import d.b.a.q.q.g;
import d.b.a.q.q.m;
import d.b.a.q.q.n;
import d.b.a.q.q.o;
import d.b.a.q.q.r;
import java.io.InputStream;

/* compiled from: HttpGlideUrlLoader.java */
/* loaded from: classes.dex */
public class b implements n<g, InputStream> {
    public static final j<Integer> TIMEOUT = j.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    @h0

    /* renamed from: a  reason: collision with root package name */
    private final m<g, g> f6916a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<g, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final m<g, g> f6917a = new m<>(500);

        @Override // d.b.a.q.q.o
        @g0
        public n<g, InputStream> a(r rVar) {
            return new b(this.f6917a);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public b() {
        this(null);
    }

    public boolean a(@g0 g gVar) {
        return true;
    }

    public b(@h0 m<g, g> mVar) {
        this.f6916a = mVar;
    }

    public n.a<InputStream> a(@g0 g gVar, int i2, int i3, @g0 k kVar) {
        m<g, g> mVar = this.f6916a;
        if (mVar != null) {
            g a2 = mVar.a(gVar, 0, 0);
            if (a2 == null) {
                this.f6916a.a(gVar, 0, 0, gVar);
            } else {
                gVar = a2;
            }
        }
        return new n.a<>(gVar, new d.b.a.q.o.j(gVar, ((Integer) kVar.a(TIMEOUT)).intValue()));
    }
}
