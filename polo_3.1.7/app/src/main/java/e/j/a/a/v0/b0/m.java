package e.j.a.a.v0.b0;

import e.j.a.a.w0.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ContentMetadataMutations.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f10715a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final List<String> f10716b = new ArrayList();

    public m a(String str, String str2) {
        a(str, (Object) str2);
        return this;
    }

    public List<String> b() {
        return Collections.unmodifiableList(new ArrayList(this.f10716b));
    }

    public m a(String str, long j) {
        a(str, Long.valueOf(j));
        return this;
    }

    public m a(String str) {
        this.f10716b.add(str);
        this.f10715a.remove(str);
        return this;
    }

    public Map<String, Object> a() {
        HashMap hashMap = new HashMap(this.f10715a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public final m a(String str, Object obj) {
        Map<String, Object> map = this.f10715a;
        e.a(str);
        e.a(obj);
        map.put(str, obj);
        this.f10716b.remove(str);
        return this;
    }
}
