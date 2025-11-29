package p067e.p170j.p171a.p172a.p217v0.p218b0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.v0.b0.m */
/* loaded from: classes.dex */
public class ContentMetadataMutations {

    /* renamed from: a */
    public final Map<String, Object> f16259a = new HashMap();

    /* renamed from: b */
    public final List<String> f16260b = new ArrayList();

    /* renamed from: a */
    public ContentMetadataMutations m6524a(String str, String str2) {
        m6525a(str, (Object) str2);
        return this;
    }

    /* renamed from: b */
    public List<String> m6523b() {
        return Collections.unmodifiableList(new ArrayList(this.f16260b));
    }

    /* renamed from: a */
    public ContentMetadataMutations m6526a(String str, long j) {
        m6525a(str, Long.valueOf(j));
        return this;
    }

    /* renamed from: a */
    public ContentMetadataMutations m6527a(String str) {
        this.f16260b.add(str);
        this.f16259a.remove(str);
        return this;
    }

    /* renamed from: a */
    public Map<String, Object> m6528a() {
        HashMap hashMap = new HashMap(this.f16259a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public final ContentMetadataMutations m6525a(String str, Object obj) {
        Map<String, Object> map = this.f16259a;
        Assertions.m6345a(str);
        Assertions.m6345a(obj);
        map.put(str, obj);
        this.f16260b.remove(str);
        return this;
    }
}
