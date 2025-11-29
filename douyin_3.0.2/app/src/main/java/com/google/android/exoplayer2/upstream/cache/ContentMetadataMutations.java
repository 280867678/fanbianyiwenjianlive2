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
    private final Map<String, Object> f18170a = new HashMap();

    /* renamed from: b */
    private final List<String> f18171b = new ArrayList();

    /* renamed from: a */
    public ContentMetadataMutations m20545a(String str, String str2) {
        return m20546a(str, (Object) str2);
    }

    /* renamed from: a */
    public ContentMetadataMutations m20547a(String str, long j) {
        return m20546a(str, Long.valueOf(j));
    }

    /* renamed from: a */
    public ContentMetadataMutations m20544a(String str, byte[] bArr) {
        return m20546a(str, (Object) Arrays.copyOf(bArr, bArr.length));
    }

    /* renamed from: a */
    public ContentMetadataMutations m20548a(String str) {
        this.f18171b.add(str);
        this.f18170a.remove(str);
        return this;
    }

    /* renamed from: a */
    public List<String> m20549a() {
        return Collections.unmodifiableList(new ArrayList(this.f18171b));
    }

    /* renamed from: b */
    public Map<String, Object> m20543b() {
        HashMap hashMap = new HashMap(this.f18170a);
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
    private ContentMetadataMutations m20546a(String str, Object obj) {
        this.f18170a.put(Assertions.m20406a(str), Assertions.m20406a(obj));
        this.f18171b.remove(str);
        return this;
    }
}
