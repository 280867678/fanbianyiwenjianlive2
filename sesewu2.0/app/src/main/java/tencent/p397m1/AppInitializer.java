package tencent.p397m1;

import android.content.Context;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import tencent.p148e1.C1685a;

/* renamed from: tencent.m1.a */
/* loaded from: classes.dex */
public final class AppInitializer {

    /* renamed from: d */
    public static volatile AppInitializer f13634d;

    /* renamed from: e */
    public static final Object f13635e = new Object();

    /* renamed from: c */
    public final Context f13638c;

    /* renamed from: b */
    public final Set<Class<? extends Initializer<?>>> f13637b = new HashSet();

    /* renamed from: a */
    public final Map<Class<?>, Object> f13636a = new HashMap();

    public AppInitializer(Context context) {
        this.f13638c = context.getApplicationContext();
    }

    /* renamed from: a */
    public <T> T m7077a(Class<? extends Initializer<?>> cls, Set<Class<?>> set) {
        T t;
        synchronized (f13635e) {
            if (C1685a.m8971e()) {
                Trace.beginSection(cls.getSimpleName());
            }
            if (!set.contains(cls)) {
                if (!this.f13636a.containsKey(cls)) {
                    set.add(cls);
                    try {
                        Initializer<?> newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        List<Class<? extends Initializer<?>>> a = newInstance.mo7076a();
                        if (!a.isEmpty()) {
                            for (Class<? extends Initializer<?>> cls2 : a) {
                                if (!this.f13636a.containsKey(cls2)) {
                                    m7077a(cls2, set);
                                }
                            }
                        }
                        t = (T) newInstance.mo7075b(this.f13638c);
                        set.remove(cls);
                        this.f13636a.put(cls, t);
                    } catch (Throwable th) {
                        throw new StartupException(th);
                    }
                } else {
                    t = (T) this.f13636a.get(cls);
                }
                Trace.endSection();
            } else {
                throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
            }
        }
        return t;
    }
}
