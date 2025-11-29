package tencent.p773y5;

import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import tencent.p712w6.ParsingLoadable;
import tencent.p773y5.FilterableManifest;

/* renamed from: tencent.y5.b */
/* loaded from: classes.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.AbstractC6151a<T> {

    /* renamed from: a */
    public final ParsingLoadable.AbstractC6151a<? extends T> f26270a;

    /* renamed from: b */
    public final List<StreamKey> f26271b;

    public FilteringManifestParser(ParsingLoadable.AbstractC6151a<? extends T> aVar, List<StreamKey> list) {
        this.f26270a = aVar;
        this.f26271b = list;
    }

    @Override // tencent.p712w6.ParsingLoadable.AbstractC6151a
    /* renamed from: a */
    public Object mo752a(Uri uri, InputStream inputStream) {
        T a = this.f26270a.mo752a(uri, inputStream);
        List<StreamKey> list = this.f26271b;
        return (list == null || list.isEmpty()) ? a : (FilterableManifest) a.mo753a(this.f26271b);
    }
}
