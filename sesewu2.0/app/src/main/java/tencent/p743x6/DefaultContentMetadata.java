package tencent.p743x6;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p060b9.C1048c;

/* renamed from: tencent.x6.o */
/* loaded from: classes.dex */
public final class DefaultContentMetadata implements ContentMetadata {

    /* renamed from: c */
    public static final DefaultContentMetadata f25299c = new DefaultContentMetadata(Collections.emptyMap());

    /* renamed from: a */
    public int f25300a;

    /* renamed from: b */
    public final Map<String, byte[]> f25301b;

    public DefaultContentMetadata() {
        this(Collections.emptyMap());
    }

    /* renamed from: d */
    public static boolean m1304d(Map<String, byte[]> map, Map<String, byte[]> map2) {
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

    /* renamed from: b */
    public DefaultContentMetadata m1306b(ContentMetadataMutations nVar) {
        byte[] bArr;
        HashMap hashMap = new HashMap(this.f25301b);
        Objects.requireNonNull(nVar);
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(nVar.f25298b));
        for (int i = 0; i < unmodifiableList.size(); i++) {
            hashMap.remove(unmodifiableList.get(i));
        }
        HashMap hashMap2 = new HashMap(nVar.f25297a);
        for (Map.Entry entry : hashMap2.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr2 = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr2, bArr2.length));
            }
        }
        for (Map.Entry entry2 : Collections.unmodifiableMap(hashMap2).entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 instanceof Long) {
                bArr = ByteBuffer.allocate(8).putLong(((Long) value2).longValue()).array();
            } else if (value2 instanceof String) {
                bArr = ((String) value2).getBytes(C1048c.f5976c);
            } else if (value2 instanceof byte[]) {
                bArr = (byte[]) value2;
            } else {
                throw new IllegalArgumentException();
            }
            hashMap.put(str, bArr);
        }
        return m1304d(this.f25301b, hashMap) ? this : new DefaultContentMetadata(hashMap);
    }

    /* renamed from: c */
    public final long m1305c(String str, long j) {
        byte[] bArr = this.f25301b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DefaultContentMetadata.class != obj.getClass()) {
            return false;
        }
        return m1304d(this.f25301b, ((DefaultContentMetadata) obj).f25301b);
    }

    public int hashCode() {
        if (this.f25300a == 0) {
            int i = 0;
            for (Map.Entry<String, byte[]> entry : this.f25301b.entrySet()) {
                i += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f25300a = i;
        }
        return this.f25300a;
    }

    public DefaultContentMetadata(Map<String, byte[]> map) {
        this.f25301b = Collections.unmodifiableMap(map);
    }
}
