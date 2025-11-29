package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ContentMetadataMutations.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f5553a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f5554b = new ArrayList();

    public k a(String str, String str2) {
        return a(str, (Object) str2);
    }

    public List<String> b() {
        return Collections.unmodifiableList(new ArrayList(this.f5554b));
    }

    public k a(String str, long j) {
        return a(str, Long.valueOf(j));
    }

    public k a(String str, byte[] bArr) {
        return a(str, (Object) Arrays.copyOf(bArr, bArr.length));
    }

    public k a(String str) {
        this.f5554b.add(str);
        this.f5553a.remove(str);
        return this;
    }

    public Map<String, Object> a() {
        HashMap hashMap = new HashMap(this.f5553a);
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
    private k a(String str, Object obj) {
        this.f5553a.put(a.a(str), a.a(obj));
        this.f5554b.remove(str);
        return this;
    }
}
