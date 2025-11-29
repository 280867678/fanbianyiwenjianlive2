package d.b.a.q.q.y;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.net.Uri;
import com.stub.StubApp;
import d.b.a.q.k;
import d.b.a.q.o.o.b;
import d.b.a.q.o.o.c;
import d.b.a.q.q.n;
import d.b.a.q.q.o;
import d.b.a.q.q.r;
import d.b.a.q.r.c.b0;
import d.b.a.v.d;
import java.io.InputStream;

/* compiled from: MediaStoreVideoThumbLoader.java */
/* loaded from: classes.dex */
public class e implements n<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f6922a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f6923a;

        public a(Context context) {
            this.f6923a = context;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, InputStream> a(r rVar) {
            return new e(this.f6923a);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public e(Context context) {
        this.f6922a = StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    @h0
    public n.a<InputStream> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        if (!b.a(i2, i3) || !a(kVar)) {
            return null;
        }
        return new n.a<>(new d(uri), c.b(this.f6922a, uri));
    }

    private boolean a(k kVar) {
        Long l = (Long) kVar.a(b0.TARGET_FRAME);
        return l != null && l.longValue() == -1;
    }

    public boolean a(@g0 Uri uri) {
        return b.c(uri);
    }
}
