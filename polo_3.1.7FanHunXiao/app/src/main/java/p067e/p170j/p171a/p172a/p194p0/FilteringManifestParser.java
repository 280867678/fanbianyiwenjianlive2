package p067e.p170j.p171a.p172a.p194p0;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p067e.p170j.p171a.p172a.p194p0.FilterableManifest;
import p067e.p170j.p171a.p172a.p217v0.ParsingLoadable;

/* renamed from: e.j.a.a.p0.c */
/* loaded from: classes.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.AbstractC4630a<T> {

    /* renamed from: b */
    public final ParsingLoadable.AbstractC4630a<T> f14842b;

    /* renamed from: c */
    public final List<StreamKey> f14843c;

    public FilteringManifestParser(ParsingLoadable.AbstractC4630a<T> aVar, List<StreamKey> list) {
        this.f14842b = aVar;
        this.f14843c = list;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.ParsingLoadable.AbstractC4630a
    /* renamed from: a */
    public T mo6405a(Uri uri, InputStream inputStream) throws IOException {
        T a = this.f14842b.mo6405a(uri, inputStream);
        List<StreamKey> list = this.f14843c;
        return (list == null || list.isEmpty()) ? a : (T) ((FilterableManifest) a.mo7130a(this.f14843c));
    }
}
