package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.g */
/* loaded from: classes.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T, K>, K> implements ParsingLoadable.AbstractC2853a<T> {

    /* renamed from: a */
    private final ParsingLoadable.AbstractC2853a<T> f17667a;

    /* renamed from: b */
    private final List<K> f17668b;

    public FilteringManifestParser(ParsingLoadable.AbstractC2853a<T> aVar, List<K> list) {
        this.f17667a = aVar;
        this.f17668b = list;
    }

    /* renamed from: a */
    public T mo23016b(Uri uri, InputStream inputStream) throws IOException {
        T b = this.f17667a.mo23016b(uri, inputStream);
        List<K> list = this.f17668b;
        return (list == null || list.isEmpty()) ? b : (T) ((FilterableManifest) b.mo24045a(this.f17668b));
    }
}
