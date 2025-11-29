package e.j.a.a.p0;

import android.net.Uri;
import e.j.a.a.p0.b;
import e.j.a.a.v0.x;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: FilteringManifestParser.java */
/* loaded from: classes.dex */
public final class c<T extends b<T>> implements x.a<T> {

    /* renamed from: b  reason: collision with root package name */
    public final x.a<T> f9811b;

    /* renamed from: c  reason: collision with root package name */
    public final List<d> f9812c;

    public c(x.a<T> aVar, List<d> list) {
        this.f9811b = aVar;
        this.f9812c = list;
    }

    @Override // e.j.a.a.v0.x.a
    public T a(Uri uri, InputStream inputStream) throws IOException {
        T a2 = this.f9811b.a(uri, inputStream);
        List<d> list = this.f9812c;
        return (list == null || list.isEmpty()) ? a2 : (T) ((b) a2.a(this.f9812c));
    }
}
