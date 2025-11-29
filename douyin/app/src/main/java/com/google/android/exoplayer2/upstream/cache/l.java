package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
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

/* compiled from: DefaultContentMetadata.java */
/* loaded from: classes.dex */
public final class l implements i {

    /* renamed from: d  reason: collision with root package name */
    public static final l f5555d = new l(Collections.emptyMap());
    private static final int e = 10485760;

    /* renamed from: b  reason: collision with root package name */
    private int f5556b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, byte[]> f5557c;

    private l(Map<String, byte[]> map) {
        this.f5557c = Collections.unmodifiableMap(map);
    }

    public static l a(DataInputStream dataInputStream) throws IOException {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0 || readInt2 > e) {
                throw new IOException("Invalid value size: " + readInt2);
            }
            byte[] bArr = new byte[readInt2];
            dataInputStream.readFully(bArr);
            hashMap.put(readUTF, bArr);
        }
        return new l(hashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return a(((l) obj).f5557c);
    }

    public int hashCode() {
        if (this.f5556b == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f5557c.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f5556b = i;
        }
        return this.f5556b;
    }

    public l a(k kVar) {
        Map<String, byte[]> a2 = a(this.f5557c, kVar);
        return a(a2) ? this : new l(a2);
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f5557c.size());
        for (Map.Entry<String, byte[]> entry : this.f5557c.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.i
    public final byte[] a(String str, byte[] bArr) {
        if (!this.f5557c.containsKey(str)) {
            return bArr;
        }
        byte[] bArr2 = this.f5557c.get(str);
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.i
    public final String a(String str, String str2) {
        return this.f5557c.containsKey(str) ? new String(this.f5557c.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.i
    public final long a(String str, long j) {
        return this.f5557c.containsKey(str) ? ByteBuffer.wrap(this.f5557c.get(str)).getLong() : j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.i
    public final boolean a(String str) {
        return this.f5557c.containsKey(str);
    }

    private boolean a(Map<String, byte[]> map) {
        if (this.f5557c.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.f5557c.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static Map<String, byte[]> a(Map<String, byte[]> map, k kVar) {
        HashMap hashMap = new HashMap(map);
        a(hashMap, kVar.b());
        a(hashMap, kVar.a());
        return hashMap;
    }

    private static void a(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    private static void a(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (String str : map.keySet()) {
            byte[] a2 = a(map.get(str));
            if (a2.length <= e) {
                hashMap.put(str, a2);
            } else {
                throw new IllegalArgumentException(String.format("The size of %s (%d) is greater than maximum allowed: %d", str, Integer.valueOf(a2.length), Integer.valueOf((int) e)));
            }
        }
    }

    private static byte[] a(Object obj) {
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
