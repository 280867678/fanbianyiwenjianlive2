package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.C6808a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.cache.l */
/* loaded from: classes4.dex */
public class C6770l {

    /* renamed from: a */
    private final Map<String, Object> f22310a = new HashMap();

    /* renamed from: b */
    private final List<String> f22311b = new ArrayList();

    /* renamed from: a */
    public C6770l m47976a(String str, String str2) {
        return m47977a(str, (Object) str2);
    }

    /* renamed from: a */
    public C6770l m47978a(String str, long j) {
        return m47977a(str, Long.valueOf(j));
    }

    /* renamed from: a */
    public C6770l m47975a(String str, byte[] bArr) {
        return m47977a(str, (Object) Arrays.copyOf(bArr, bArr.length));
    }

    /* renamed from: a */
    public C6770l m47979a(String str) {
        this.f22311b.add(str);
        this.f22310a.remove(str);
        return this;
    }

    /* renamed from: a */
    public List<String> m47980a() {
        return Collections.unmodifiableList(new ArrayList(this.f22311b));
    }

    /* renamed from: b */
    public Map<String, Object> m47974b() {
        HashMap hashMap = new HashMap(this.f22310a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private C6770l m47977a(String str, Object obj) {
        this.f22310a.put(C6808a.m47828a(str), C6808a.m47828a(obj));
        this.f22311b.remove(str);
        return this;
    }
}
