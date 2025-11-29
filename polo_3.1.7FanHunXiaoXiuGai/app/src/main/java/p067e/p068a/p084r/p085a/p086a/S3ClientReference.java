package p067e.p068a.p084r.p085a.p086a;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p067e.p068a.p089u.p090a.AmazonS3;

/* renamed from: e.a.r.a.a.b */
/* loaded from: classes.dex */
public class S3ClientReference {

    /* renamed from: a */
    public static Map<Integer, AmazonS3> f11882a = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m10760a(Integer num, AmazonS3 aVar) {
        f11882a.put(num, aVar);
    }

    /* renamed from: b */
    public static void m10759b(Integer num) {
        f11882a.remove(num);
    }

    /* renamed from: a */
    public static AmazonS3 m10761a(Integer num) {
        return f11882a.get(num);
    }
}
