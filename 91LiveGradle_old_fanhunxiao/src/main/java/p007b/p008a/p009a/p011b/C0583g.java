package p007b.p008a.p009a.p011b;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: b.a.a.b.g */
public class C0583g<T> {

    /* renamed from: a */
    public final C0586j f142a;

    public C0583g(Context context, Class cls) {
        this.f142a = new C0586j(context, cls);
    }

    /* renamed from: a */
    public List<T> mo11226a() {
        return this.f142a.mo11230a();
    }

    /* renamed from: a */
    public boolean mo11227a(T t) {
        return this.f142a.mo11231a((Object) t);
    }

    /* renamed from: a */
    public boolean mo11228a(String str, Object obj) {
        HashMap hashMap = new HashMap();
        hashMap.put(str, obj);
        return mo11229a((Map<String, Object>) hashMap);
    }

    /* renamed from: a */
    public boolean mo11229a(Map<String, Object> map) {
        return this.f142a.mo11232a(map);
    }
}
