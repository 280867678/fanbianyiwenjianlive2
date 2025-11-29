package d.b.a.q.q.y;

import a.b.a.g0;
import android.net.Uri;
import d.b.a.q.k;
import d.b.a.q.q.g;
import d.b.a.q.q.n;
import d.b.a.q.q.o;
import d.b.a.q.q.r;
import e.a.a.d.c.b;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: HttpUriLoader.java */
/* loaded from: classes.dex */
public class c implements n<Uri, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f6918b = Collections.unmodifiableSet(new HashSet(Arrays.asList(b.SCHEME_HTTP_TAG, b.SCHEME_HTTPS_TAG)));

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f6919a;

    /* compiled from: HttpUriLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {
        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, InputStream> a(r rVar) {
            return new c(rVar.a(g.class, InputStream.class));
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public c(n<g, InputStream> nVar) {
        this.f6919a = nVar;
    }

    public n.a<InputStream> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        return this.f6919a.a(new g(uri.toString()), i2, i3, kVar);
    }

    public boolean a(@g0 Uri uri) {
        return f6918b.contains(uri.getScheme());
    }
}
