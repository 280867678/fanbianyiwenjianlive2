package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.cache.k */
/* loaded from: classes.dex */
public class ContentMetadataMutations {

    /* renamed from: a */
    private final Map<String, Object> f20196a = new HashMap();

    /* renamed from: b */
    private final List<String> f20197b = new ArrayList();

    /* renamed from: a */
    public ContentMetadataMutations m23130a(String str, String str2) {
        return m23131a(str, (Object) str2);
    }

    /* renamed from: a */
    public ContentMetadataMutations m23132a(String str, long j) {
        return m23131a(str, Long.valueOf(j));
    }

    /* renamed from: a */
    public ContentMetadataMutations m23129a(String str, byte[] bArr) {
        return m23131a(str, (Object) Arrays.copyOf(bArr, bArr.length));
    }

    /* renamed from: a */
    public ContentMetadataMutations m23133a(String str) {
        this.f20197b.add(str);
        this.f20196a.remove(str);
        return this;
    }

    /* renamed from: a */
    public List<String> m23134a() {
        return Collections.unmodifiableList(new ArrayList(this.f20197b));
    }

    /* renamed from: b */
    public Map<String, Object> m23128b() {
        HashMap hashMap = new HashMap(this.f20196a);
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
    private ContentMetadataMutations m23131a(String str, Object obj) {
        this.f20196a.put(Assertions.m22991a(str), Assertions.m22991a(obj));
        this.f20197b.remove(str);
        return this;
    }
}
