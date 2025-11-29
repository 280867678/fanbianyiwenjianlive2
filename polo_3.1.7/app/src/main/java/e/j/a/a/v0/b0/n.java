package e.j.a.a.v0.b0;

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

/* compiled from: DefaultContentMetadata.java */
/* loaded from: classes.dex */
public final class n implements k {

    /* renamed from: c  reason: collision with root package name */
    public static final n f10717c = new n(Collections.emptyMap());

    /* renamed from: a  reason: collision with root package name */
    public int f10718a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, byte[]> f10719b;

    public n(Map<String, byte[]> map) {
        this.f10719b = Collections.unmodifiableMap(map);
    }

    public static n a(DataInputStream dataInputStream) throws IOException {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < readInt; i2++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0 || readInt2 > 10485760) {
                throw new IOException("Invalid value size: " + readInt2);
            }
            byte[] bArr = new byte[readInt2];
            dataInputStream.readFully(bArr);
            hashMap.put(readUTF, bArr);
        }
        return new n(hashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        return a(((n) obj).f10719b);
    }

    public int hashCode() {
        if (this.f10718a == 0) {
            int i2 = 0;
            for (Map.Entry<String, byte[]> entry : this.f10719b.entrySet()) {
                i2 += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f10718a = i2;
        }
        return this.f10718a;
    }

    public n a(m mVar) {
        Map<String, byte[]> a2 = a(this.f10719b, mVar);
        return a(a2) ? this : new n(a2);
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.f10719b.size());
        for (Map.Entry<String, byte[]> entry : this.f10719b.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // e.j.a.a.v0.b0.k
    public final String a(String str, String str2) {
        return this.f10719b.containsKey(str) ? new String(this.f10719b.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // e.j.a.a.v0.b0.k
    public final long a(String str, long j) {
        return this.f10719b.containsKey(str) ? ByteBuffer.wrap(this.f10719b.get(str)).getLong() : j;
    }

    public final boolean a(Map<String, byte[]> map) {
        if (this.f10719b.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.f10719b.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static Map<String, byte[]> a(Map<String, byte[]> map, m mVar) {
        HashMap hashMap = new HashMap(map);
        a(hashMap, mVar.b());
        a(hashMap, mVar.a());
        return hashMap;
    }

    public static void a(HashMap<String, byte[]> hashMap, List<String> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            hashMap.remove(list.get(i2));
        }
    }

    public static void a(HashMap<String, byte[]> hashMap, Map<String, Object> map) {
        for (String str : map.keySet()) {
            byte[] a2 = a(map.get(str));
            if (a2.length <= 10485760) {
                hashMap.put(str, a2);
            } else {
                throw new IllegalArgumentException("The size of " + str + " (" + a2.length + ") is greater than maximum allowed: 10485760");
            }
        }
    }

    public static byte[] a(Object obj) {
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
