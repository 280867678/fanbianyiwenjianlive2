package com.google.android.exoplayer2.upstream.p324n0;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: com.google.android.exoplayer2.upstream.n0.r */
/* loaded from: classes.dex */
public final class C4549r implements AbstractC4547p {

    /* renamed from: a */
    public static final C4549r f17498a = new C4549r(Collections.emptyMap());

    /* renamed from: b */
    private int f17499b;

    /* renamed from: c */
    private final Map<String, byte[]> f17500c;

    public C4549r() {
        this(Collections.emptyMap());
    }

    public C4549r(Map<String, byte[]> map) {
        this.f17500c = Collections.unmodifiableMap(map);
    }

    /* renamed from: c */
    private static void m19681c(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            hashMap.put(entry.getKey(), m19683g(entry.getValue()));
        }
    }

    /* renamed from: d */
    private static Map<String, byte[]> m19682d(Map<String, byte[]> map, C4548q c4548q) {
        HashMap hashMap = new HashMap(map);
        m19685i(hashMap, c4548q.mo15844c());
        m19681c(hashMap, c4548q.mo15843b());
        return hashMap;
    }

    /* renamed from: g */
    private static byte[] m19683g(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(C2623c.f11982c);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException();
        }
        return (byte[]) obj;
    }

    /* renamed from: h */
    private static boolean m19684h(Map<String, byte[]> map, Map<String, byte[]> map2) {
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

    /* renamed from: i */
    private static void m19685i(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4547p
    /* renamed from: a */
    public final String mo15841a(String str, String str2) {
        byte[] bArr = this.f17500c.get(str);
        return bArr != null ? new String(bArr, C2623c.f11982c) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4547p
    /* renamed from: b */
    public final long mo15842b(String str, long j) {
        byte[] bArr = this.f17500c.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }

    /* renamed from: e */
    public C4549r mo15848e(C4548q c4548q) {
        Map<String, byte[]> m19682d = m19682d(this.f17500c, c4548q);
        return m19684h(this.f17500c, m19682d) ? this : new C4549r(m19682d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4549r.class == obj.getClass()) {
            return m19684h(this.f17500c, ((C4549r) obj).f17500c);
        }
        return false;
    }

    /* renamed from: f */
    public Set<Map.Entry<String, byte[]>> mo15850f() {
        return this.f17500c.entrySet();
    }

    public int hashCode() {
        if (this.f17499b == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f17500c.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f17499b = i;
        }
        return this.f17499b;
    }
}
