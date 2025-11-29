package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class DefaultContentMetadata implements ContentMetadata {

    /* renamed from: a */
    public static final DefaultContentMetadata f19398a = new DefaultContentMetadata(Collections.emptyMap());

    /* renamed from: b */
    public int f19399b;

    /* renamed from: c */
    public final Map<String, byte[]> f19400c;

    public DefaultContentMetadata() {
        this(Collections.emptyMap());
    }

    /* renamed from: a */
    public DefaultContentMetadata m25782a(ContentMetadataMutations contentMetadataMutations) {
        Map<String, byte[]> a = m25776a(this.f19400c, contentMetadataMutations);
        return m25775a(this.f19400c, a) ? this : new DefaultContentMetadata(a);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DefaultContentMetadata.class != obj.getClass()) {
            return false;
        }
        return m25775a(this.f19400c, ((DefaultContentMetadata) obj).f19400c);
    }

    public int hashCode() {
        if (this.f19399b == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f19400c.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f19399b = i;
        }
        return this.f19399b;
    }

    public DefaultContentMetadata(Map<String, byte[]> map) {
        this.f19400c = Collections.unmodifiableMap(map);
    }

    /* renamed from: a */
    public Set<Map.Entry<String, byte[]>> m25783a() {
        return this.f19400c.entrySet();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    @Nullable
    /* renamed from: a */
    public final String mo25779a(String str, @Nullable String str2) {
        byte[] bArr = this.f19400c.get(str);
        return bArr != null ? new String(bArr, Charsets.f24390c) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    /* renamed from: a */
    public final long mo25780a(String str, long j) {
        byte[] bArr = this.f19400c.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }

    /* renamed from: a */
    public static boolean m25775a(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static Map<String, byte[]> m25776a(Map<String, byte[]> map, ContentMetadataMutations contentMetadataMutations) {
        HashMap hashMap = new HashMap(map);
        m25778a(hashMap, contentMetadataMutations.m25784b());
        m25777a(hashMap, contentMetadataMutations.m25791a());
        return hashMap;
    }

    /* renamed from: a */
    public static void m25778a(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    /* renamed from: a */
    public static void m25777a(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            hashMap.put(entry.getKey(), m25781a(entry.getValue()));
        }
    }

    /* renamed from: a */
    public static byte[] m25781a(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charsets.f24390c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }
}
