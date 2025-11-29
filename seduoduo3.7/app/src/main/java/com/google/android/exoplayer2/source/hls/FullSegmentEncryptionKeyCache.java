package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class FullSegmentEncryptionKeyCache {

    /* renamed from: a */
    public final LinkedHashMap<Uri, byte[]> f17256a;

    public FullSegmentEncryptionKeyCache(final int i) {
        this.f17256a = new LinkedHashMap<Uri, byte[]>(this, i + 1, 1.0f, false) { // from class: com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
                return size() > i;
            }
        };
    }

    @Nullable
    /* renamed from: a */
    public byte[] m27609a(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f17256a.get(uri);
    }

    @Nullable
    /* renamed from: b */
    public byte[] m27607b(Uri uri) {
        LinkedHashMap<Uri, byte[]> linkedHashMap = this.f17256a;
        Assertions.m25717a(uri);
        return linkedHashMap.remove(uri);
    }

    @Nullable
    /* renamed from: a */
    public byte[] m27608a(Uri uri, byte[] bArr) {
        LinkedHashMap<Uri, byte[]> linkedHashMap = this.f17256a;
        Assertions.m25717a(uri);
        Assertions.m25717a(bArr);
        return linkedHashMap.put(uri, bArr);
    }
}
