package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.AbstractC0209ag;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.cache.m */
/* loaded from: classes4.dex */
public final class C6771m implements AbstractC6768j {

    /* renamed from: b */
    public static final C6771m f22312b = new C6771m(Collections.emptyMap());

    /* renamed from: c */
    private static final int f22313c = 10485760;

    /* renamed from: d */
    private int f22314d;

    /* renamed from: e */
    private final Map<String, byte[]> f22315e;

    /* renamed from: a */
    public static C6771m m47972a(DataInputStream dataInputStream) throws IOException {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0 || readInt2 > f22313c) {
                throw new IOException("Invalid value size: " + readInt2);
            }
            byte[] bArr = new byte[readInt2];
            dataInputStream.readFully(bArr);
            hashMap.put(readUTF, bArr);
        }
        return new C6771m(hashMap);
    }

    private C6771m(Map<String, byte[]> map) {
        this.f22315e = Collections.unmodifiableMap(map);
    }

    /* renamed from: a */
    public C6771m m47973a(C6770l lVar) {
        Map<String, byte[]> a = m47962a(this.f22315e, lVar);
        return m47963a(a) ? this : new C6771m(a);
    }

    /* renamed from: a */
    public void m47971a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f22315e.size());
        for (Map.Entry<String, byte[]> entry : this.f22315e.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.AbstractC6768j
    /* renamed from: a */
    public final byte[] mo47966a(String str, byte[] bArr) {
        if (!this.f22315e.containsKey(str)) {
            return bArr;
        }
        byte[] bArr2 = this.f22315e.get(str);
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.AbstractC6768j
    /* renamed from: a */
    public final String mo47967a(String str, String str2) {
        return this.f22315e.containsKey(str) ? new String(this.f22315e.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.AbstractC6768j
    /* renamed from: a */
    public final long mo47968a(String str, long j) {
        return this.f22315e.containsKey(str) ? ByteBuffer.wrap(this.f22315e.get(str)).getLong() : j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.AbstractC6768j
    /* renamed from: a */
    public final boolean mo47969a(String str) {
        return this.f22315e.containsKey(str);
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return m47963a(((C6771m) obj).f22315e);
    }

    /* renamed from: a */
    private boolean m47963a(Map<String, byte[]> map) {
        if (this.f22315e.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.f22315e.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.f22314d == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f22315e.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f22314d = i;
        }
        return this.f22314d;
    }

    /* renamed from: a */
    private static Map<String, byte[]> m47962a(Map<String, byte[]> map, C6770l lVar) {
        HashMap hashMap = new HashMap(map);
        m47965a(hashMap, lVar.m47980a());
        m47964a(hashMap, lVar.m47974b());
        return hashMap;
    }

    /* renamed from: a */
    private static void m47965a(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    /* renamed from: a */
    private static void m47964a(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (String str : map.keySet()) {
            byte[] a = m47970a(map.get(str));
            if (a.length <= f22313c) {
                hashMap.put(str, a);
            } else {
                throw new IllegalArgumentException(String.format("The size of %s (%d) is greater than maximum allowed: %d", str, Integer.valueOf(a.length), Integer.valueOf((int) f22313c)));
            }
        }
    }

    /* renamed from: a */
    private static byte[] m47970a(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charset.forName("UTF-8"));
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }
}
