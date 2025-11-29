package d.b.a.q.q.y;

import a.b.a.g0;
import android.content.Context;
import android.net.Uri;
import com.stub.StubApp;
import d.b.a.q.k;
import d.b.a.q.o.o.b;
import d.b.a.q.o.o.c;
import d.b.a.q.q.n;
import d.b.a.q.q.o;
import d.b.a.q.q.r;
import java.io.InputStream;

/* compiled from: MediaStoreImageThumbLoader.java */
/* loaded from: classes.dex */
public class d implements n<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f6920a;

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f6921a;

        public a(Context context) {
            this.f6921a = context;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, InputStream> a(r rVar) {
            return new d(this.f6921a);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public d(Context context) {
        this.f6920a = StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    public n.a<InputStream> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        if (b.a(i2, i3)) {
            return new n.a<>(new d.b.a.v.d(uri), c.a(this.f6920a, uri));
        }
        return null;
    }

    public boolean a(@g0 Uri uri) {
        return b.a(uri);
    }
}
