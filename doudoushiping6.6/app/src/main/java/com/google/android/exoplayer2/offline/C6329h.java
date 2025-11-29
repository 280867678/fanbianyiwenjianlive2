package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.AbstractC6328g;
import com.google.android.exoplayer2.upstream.C6800t;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.h */
/* loaded from: classes4.dex */
public final class C6329h<T extends AbstractC6328g<T, K>, K> implements C6800t.AbstractC6801a<T> {

    /* renamed from: a */
    private final C6800t.AbstractC6801a<T> f19779a;

    /* renamed from: b */
    private final List<K> f19780b;

    public C6329h(C6800t.AbstractC6801a<T> aVar, List<K> list) {
        this.f19779a = aVar;
        this.f19780b = list;
    }

    /* renamed from: a */
    public T mo47853b(Uri uri, InputStream inputStream) throws IOException {
        T b = this.f19779a.mo47853b(uri, inputStream);
        List<K> list = this.f19780b;
        return (list == null || list.isEmpty()) ? b : (T) b.mo48885a(this.f19780b);
    }
}
