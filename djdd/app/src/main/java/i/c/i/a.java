package i.c.i;

import i.c.k.c;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: BasicMDCAdapter.java */
/* loaded from: classes.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private InheritableThreadLocal<Map<String, String>> f12738a = new C0343a();

    /* compiled from: BasicMDCAdapter.java */
    /* renamed from: i.c.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0343a extends InheritableThreadLocal<Map<String, String>> {
        C0343a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Map<String, String> childValue(Map<String, String> map) {
            if (map == null) {
                return null;
            }
            return new HashMap(map);
        }
    }

    @Override // i.c.k.c
    public void a(String str, String str2) {
        if (str != null) {
            Map<String, String> map = this.f12738a.get();
            if (map == null) {
                map = new HashMap<>();
                this.f12738a.set(map);
            }
            map.put(str, str2);
            return;
        }
        throw new IllegalArgumentException("key cannot be null");
    }

    public Set<String> b() {
        Map<String, String> map = this.f12738a.get();
        if (map != null) {
            return map.keySet();
        }
        return null;
    }

    @Override // i.c.k.c
    public void clear() {
        Map<String, String> map = this.f12738a.get();
        if (map != null) {
            map.clear();
            this.f12738a.remove();
        }
    }

    @Override // i.c.k.c
    public void remove(String str) {
        Map<String, String> map = this.f12738a.get();
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // i.c.k.c
    public String a(String str) {
        Map<String, String> map = this.f12738a.get();
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // i.c.k.c
    public Map<String, String> a() {
        Map<String, String> map = this.f12738a.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // i.c.k.c
    public void a(Map<String, String> map) {
        this.f12738a.set(new HashMap(map));
    }
}
