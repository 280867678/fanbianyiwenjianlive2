package e.a.r.a.a;

import e.a.u.a.a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: S3ClientReference.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static Map<Integer, a> f7662a = new ConcurrentHashMap();

    public static void a(Integer num, a aVar) {
        f7662a.put(num, aVar);
    }

    public static void b(Integer num) {
        f7662a.remove(num);
    }

    public static a a(Integer num) {
        return f7662a.get(num);
    }
}
