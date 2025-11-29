package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.g */
/* loaded from: classes.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T, K>, K> implements ParsingLoadable.AbstractC2491a<T> {

    /* renamed from: a */
    private final ParsingLoadable.AbstractC2491a<T> f15641a;

    /* renamed from: b */
    private final List<K> f15642b;

    public FilteringManifestParser(ParsingLoadable.AbstractC2491a<T> aVar, List<K> list) {
        this.f15641a = aVar;
        this.f15642b = list;
    }

    /* renamed from: a */
    public T mo20431b(Uri uri, InputStream inputStream) throws IOException {
        T b = this.f15641a.mo20431b(uri, inputStream);
        List<K> list = this.f15642b;
        return (list == null || list.isEmpty()) ? b : (T) ((FilterableManifest) b.mo21460a(this.f15642b));
    }
}
