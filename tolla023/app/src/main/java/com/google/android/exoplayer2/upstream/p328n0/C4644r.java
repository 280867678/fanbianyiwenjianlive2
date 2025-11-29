package com.google.android.exoplayer2.upstream.p328n0;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: com.google.android.exoplayer2.upstream.n0.r */
/* loaded from: classes.dex */
public final class C4644r implements AbstractC4642p {

    /* renamed from: a */
    public static final C4644r f17684a = new C4644r(Collections.emptyMap());

    /* renamed from: b */
    private int f17685b;

    /* renamed from: c */
    private final Map<String, byte[]> f17686c;

    public C4644r() {
        this(Collections.emptyMap());
    }

    public C4644r(Map<String, byte[]> map) {
        this.f17686c = Collections.unmodifiableMap(map);
    }

    /* renamed from: c */
    private static void m11992c(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            hashMap.put(entry.getKey(), m11988g(entry.getValue()));
        }
    }

    /* renamed from: d */
    private static Map<String, byte[]> m11991d(Map<String, byte[]> map, C4643q c4643q) {
        HashMap hashMap = new HashMap(map);
        m11986i(hashMap, c4643q.m12000c());
        m11992c(hashMap, c4643q.m12001b());
        return hashMap;
    }

    /* renamed from: g */
    private static byte[] m11988g(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(C2665c.f12016c);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException();
        }
        return (byte[]) obj;
    }

    /* renamed from: h */
    private static boolean m11987h(Map<String, byte[]> map, Map<String, byte[]> map2) {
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
    private static void m11986i(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4642p
    /* renamed from: a */
    public final String mo11994a(String str, String str2) {
        byte[] bArr = this.f17686c.get(str);
        return bArr != null ? new String(bArr, C2665c.f12016c) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4642p
    /* renamed from: b */
    public final long mo11993b(String str, long j) {
        byte[] bArr = this.f17686c.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }

    /* renamed from: e */
    public C4644r m11990e(C4643q c4643q) {
        Map<String, byte[]> m11991d = m11991d(this.f17686c, c4643q);
        return m11987h(this.f17686c, m11991d) ? this : new C4644r(m11991d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4644r.class == obj.getClass()) {
            return m11987h(this.f17686c, ((C4644r) obj).f17686c);
        }
        return false;
    }

    /* renamed from: f */
    public Set<Map.Entry<String, byte[]>> m11989f() {
        return this.f17686c.entrySet();
    }

    public int hashCode() {
        if (this.f17685b == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f17686c.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f17685b = i;
        }
        return this.f17685b;
    }
}
