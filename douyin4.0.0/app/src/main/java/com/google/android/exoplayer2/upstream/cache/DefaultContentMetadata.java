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

/* renamed from: com.google.android.exoplayer2.upstream.cache.l */
/* loaded from: classes.dex */
public final class DefaultContentMetadata implements ContentMetadata {

    /* renamed from: b */
    public static final DefaultContentMetadata f20198b = new DefaultContentMetadata(Collections.emptyMap());

    /* renamed from: c */
    private static final int f20199c = 10485760;

    /* renamed from: d */
    private int f20200d;

    /* renamed from: e */
    private final Map<String, byte[]> f20201e;

    /* renamed from: a */
    public static DefaultContentMetadata m23126a(DataInputStream dataInputStream) throws IOException {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0 || readInt2 > f20199c) {
                throw new IOException("Invalid value size: " + readInt2);
            }
            byte[] bArr = new byte[readInt2];
            dataInputStream.readFully(bArr);
            hashMap.put(readUTF, bArr);
        }
        return new DefaultContentMetadata(hashMap);
    }

    private DefaultContentMetadata(Map<String, byte[]> map) {
        this.f20201e = Collections.unmodifiableMap(map);
    }

    /* renamed from: a */
    public DefaultContentMetadata m23127a(ContentMetadataMutations kVar) {
        Map<String, byte[]> a = m23116a(this.f20201e, kVar);
        return m23117a(a) ? this : new DefaultContentMetadata(a);
    }

    /* renamed from: a */
    public void m23125a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f20201e.size());
        for (Map.Entry<String, byte[]> entry : this.f20201e.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    /* renamed from: a */
    public final byte[] mo23120a(String str, byte[] bArr) {
        if (!this.f20201e.containsKey(str)) {
            return bArr;
        }
        byte[] bArr2 = this.f20201e.get(str);
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    /* renamed from: a */
    public final String mo23121a(String str, String str2) {
        return this.f20201e.containsKey(str) ? new String(this.f20201e.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    /* renamed from: a */
    public final long mo23122a(String str, long j) {
        return this.f20201e.containsKey(str) ? ByteBuffer.wrap(this.f20201e.get(str)).getLong() : j;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.ContentMetadata
    /* renamed from: a */
    public final boolean mo23123a(String str) {
        return this.f20201e.containsKey(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return m23117a(((DefaultContentMetadata) obj).f20201e);
    }

    /* renamed from: a */
    private boolean m23117a(Map<String, byte[]> map) {
        if (this.f20201e.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.f20201e.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.f20200d == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f20201e.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f20200d = i;
        }
        return this.f20200d;
    }

    /* renamed from: a */
    private static Map<String, byte[]> m23116a(Map<String, byte[]> map, ContentMetadataMutations kVar) {
        HashMap hashMap = new HashMap(map);
        m23119a(hashMap, kVar.m23134a());
        m23118a(hashMap, kVar.m23128b());
        return hashMap;
    }

    /* renamed from: a */
    private static void m23119a(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    /* renamed from: a */
    private static void m23118a(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (String str : map.keySet()) {
            byte[] a = m23124a(map.get(str));
            if (a.length <= f20199c) {
                hashMap.put(str, a);
            } else {
                throw new IllegalArgumentException(String.format("The size of %s (%d) is greater than maximum allowed: %d", str, Integer.valueOf(a.length), Integer.valueOf((int) f20199c)));
            }
        }
    }

    /* renamed from: a */
    private static byte[] m23124a(Object obj) {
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
