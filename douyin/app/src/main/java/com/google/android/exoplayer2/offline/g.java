package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.f;
import com.google.android.exoplayer2.upstream.s;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: FilteringManifestParser.java */
/* loaded from: classes.dex */
public final class g<T extends f<T, K>, K> implements s.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final s.a<T> f5018a;

    /* renamed from: b  reason: collision with root package name */
    private final List<K> f5019b;

    public g(s.a<T> aVar, List<K> list) {
        this.f5018a = aVar;
        this.f5019b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.s.a
    public T a(Uri uri, InputStream inputStream) throws IOException {
        T a2 = this.f5018a.a(uri, inputStream);
        List<K> list = this.f5019b;
        return (list == null || list.isEmpty()) ? a2 : (T) ((f) a2.a(this.f5019b));
    }
}
