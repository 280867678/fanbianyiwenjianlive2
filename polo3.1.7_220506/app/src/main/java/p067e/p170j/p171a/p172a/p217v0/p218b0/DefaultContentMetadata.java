package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.support.annotation.Nullable;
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

/* renamed from: e.j.a.a.v0.b0.n */
/* loaded from: classes.dex */
public final class DefaultContentMetadata implements ContentMetadata {

    /* renamed from: c */
    public static final DefaultContentMetadata f16261c = new DefaultContentMetadata(Collections.emptyMap());

    /* renamed from: a */
    public int f16262a;

    /* renamed from: b */
    public final Map<String, byte[]> f16263b;

    public DefaultContentMetadata(Map<String, byte[]> map) {
        this.f16263b = Collections.unmodifiableMap(map);
    }

    /* renamed from: a */
    public static DefaultContentMetadata m6521a(DataInputStream dataInputStream) throws IOException {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0 || readInt2 > 10485760) {
                throw new IOException("Invalid value size: " + readInt2);
            }
            byte[] bArr = new byte[readInt2];
            dataInputStream.readFully(bArr);
            hashMap.put(readUTF, bArr);
        }
        return new DefaultContentMetadata(hashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DefaultContentMetadata.class != obj.getClass()) {
            return false;
        }
        return m6514a(((DefaultContentMetadata) obj).f16263b);
    }

    public int hashCode() {
        if (this.f16262a == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f16263b.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f16262a = i;
        }
        return this.f16262a;
    }

    /* renamed from: a */
    public DefaultContentMetadata m6522a(ContentMetadataMutations mVar) {
        Map<String, byte[]> a = m6513a(this.f16263b, mVar);
        return m6514a(a) ? this : new DefaultContentMetadata(a);
    }

    /* renamed from: a */
    public void m6520a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f16263b.size());
        for (Map.Entry<String, byte[]> entry : this.f16263b.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.p218b0.ContentMetadata
    /* renamed from: a */
    public final String mo6517a(String str, String str2) {
        return this.f16263b.containsKey(str) ? new String(this.f16263b.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.p218b0.ContentMetadata
    /* renamed from: a */
    public final long mo6518a(String str, long j) {
        return this.f16263b.containsKey(str) ? ByteBuffer.wrap(this.f16263b.get(str)).getLong() : j;
    }

    /* renamed from: a */
    public final boolean m6514a(Map<String, byte[]> map) {
        if (this.f16263b.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.f16263b.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static Map<String, byte[]> m6513a(Map<String, byte[]> map, ContentMetadataMutations mVar) {
        HashMap hashMap = new HashMap(map);
        m6516a(hashMap, mVar.m6523b());
        m6515a(hashMap, mVar.m6528a());
        return hashMap;
    }

    /* renamed from: a */
    public static void m6516a(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    /* renamed from: a */
    public static void m6515a(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (String str : map.keySet()) {
            byte[] a = m6519a(map.get(str));
            if (a.length <= 10485760) {
                hashMap.put(str, a);
            } else {
                throw new IllegalArgumentException("The size of " + str + " (" + a.length + ") is greater than maximum allowed: 10485760");
            }
        }
    }

    /* renamed from: a */
    public static byte[] m6519a(Object obj) {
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
