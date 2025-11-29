package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.Parser<T> {

    /* renamed from: a */
    public final ParsingLoadable.Parser<? extends T> f16447a;
    @Nullable

    /* renamed from: b */
    public final List<StreamKey> f16448b;

    public FilteringManifestParser(ParsingLoadable.Parser<? extends T> parser, @Nullable List<StreamKey> list) {
        this.f16447a = parser;
        this.f16448b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* renamed from: a */
    public T mo12153a(Uri uri, InputStream inputStream) throws IOException {
        T a = this.f16447a.mo12153a(uri, inputStream);
        List<StreamKey> list = this.f16448b;
        return (list == null || list.isEmpty()) ? a : (T) a.mo27010a(this.f16448b);
    }
}
