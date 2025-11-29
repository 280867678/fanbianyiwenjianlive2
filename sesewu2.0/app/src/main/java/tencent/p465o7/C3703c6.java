package tencent.p465o7;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import tencent.p643u.ArrayMap;
import tencent.p643u.MapCollections;
import tencent.p643u.SimpleArrayMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.c6 */
/* loaded from: classes.dex */
public final class C3703c6 {

    /* renamed from: a */
    public static final Map f15581a = new ArrayMap();

    /* renamed from: a */
    public static synchronized void m6320a() {
        synchronized (C3703c6.class) {
            Map map = f15581a;
            Iterator it = ((MapCollections.C5543e) ((ArrayMap) map).values()).iterator();
            if (!it.hasNext()) {
                ((SimpleArrayMap) map).clear();
            } else {
                Objects.requireNonNull((C3703c6) it.next());
                throw null;
            }
        }
    }
}
