package b.a.a.b;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class g<T> {

    /* renamed from: a  reason: collision with root package name */
    public final j f33a;

    public g(Context context, Class cls) {
        this.f33a = new j(context, cls);
    }

    public List<T> a() {
        return this.f33a.a();
    }

    public boolean a(T t) {
        return this.f33a.a((j) t);
    }

    public boolean a(String str, Object obj) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, obj);
        return a((Map<String, Object>) hashMap);
    }

    public boolean a(Map<String, Object> map) {
        return this.f33a.a(map);
    }
}
