package org.dom4j.tree;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.dom4j.Namespace;

/* renamed from: org.dom4j.tree.f */
/* loaded from: classes.dex */
public class C20459f {

    /* renamed from: a */
    protected static Map<String, Map<String, WeakReference<Namespace>>> f63014a = new ConcurrentHashMap();

    /* renamed from: b */
    protected static Map<String, WeakReference<Namespace>> f63015b = new ConcurrentHashMap();

    /* renamed from: a */
    public Namespace m6101a(String str, String str2) {
        Map<String, WeakReference<Namespace>> b = m6100b(str2);
        WeakReference<Namespace> weakReference = b.get(str);
        Namespace namespace = weakReference != null ? weakReference.get() : null;
        if (namespace == null) {
            synchronized (b) {
                WeakReference<Namespace> weakReference2 = b.get(str);
                if (weakReference2 != null) {
                    namespace = weakReference2.get();
                }
                if (namespace == null) {
                    Namespace b2 = m6099b(str, str2);
                    b.put(str, new WeakReference<>(b2));
                    namespace = b2;
                }
            }
        }
        return namespace;
    }

    /* renamed from: a */
    public Namespace m6102a(String str) {
        WeakReference<Namespace> weakReference = f63015b.get(str);
        Namespace namespace = weakReference != null ? weakReference.get() : null;
        if (namespace == null) {
            synchronized (f63015b) {
                WeakReference<Namespace> weakReference2 = f63015b.get(str);
                if (weakReference2 != null) {
                    namespace = weakReference2.get();
                }
                if (namespace == null) {
                    namespace = m6099b("", str);
                    f63015b.put(str, new WeakReference<>(namespace));
                }
            }
        }
        return namespace;
    }

    /* renamed from: b */
    protected Map<String, WeakReference<Namespace>> m6100b(String str) {
        Map<String, WeakReference<Namespace>> map = f63014a.get(str);
        if (map == null) {
            synchronized (f63014a) {
                map = f63014a.get(str);
                if (map == null) {
                    map = new ConcurrentHashMap<>();
                    f63014a.put(str, map);
                }
            }
        }
        return map;
    }

    /* renamed from: b */
    protected Namespace m6099b(String str, String str2) {
        return new Namespace(str, str2);
    }
}
