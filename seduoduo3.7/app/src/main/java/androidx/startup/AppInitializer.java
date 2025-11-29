package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class AppInitializer {

    /* renamed from: a */
    public static volatile AppInitializer f5832a;

    /* renamed from: b */
    public static final Object f5833b = new Object();
    @NonNull

    /* renamed from: e */
    public final Context f5836e;
    @NonNull

    /* renamed from: d */
    public final Set<Class<? extends Initializer<?>>> f5835d = new HashSet();
    @NonNull

    /* renamed from: c */
    public final Map<Class<?>, Object> f5834c = new HashMap();

    public AppInitializer(@NonNull Context context) {
        this.f5836e = context.getApplicationContext();
    }

    @NonNull
    /* renamed from: a */
    public static AppInitializer m36725a(@NonNull Context context) {
        if (f5832a == null) {
            synchronized (f5833b) {
                if (f5832a == null) {
                    f5832a = new AppInitializer(context);
                }
            }
        }
        return f5832a;
    }

    @NonNull
    /* renamed from: a */
    public <T> T m36724a(@NonNull Class<? extends Initializer<?>> cls, @NonNull Set<Class<?>> set) {
        T t;
        synchronized (f5833b) {
            if (Trace.m36656b()) {
                Trace.m36658a(cls.getSimpleName());
            }
            if (!set.contains(cls)) {
                if (!this.f5834c.containsKey(cls)) {
                    set.add(cls);
                    try {
                        Initializer<?> newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        List<Class<? extends Initializer<?>>> a = newInstance.mo6272a();
                        if (!a.isEmpty()) {
                            for (Class<? extends Initializer<?>> cls2 : a) {
                                if (!this.f5834c.containsKey(cls2)) {
                                    m36724a(cls2, set);
                                }
                            }
                        }
                        t = (T) newInstance.mo6271a(this.f5836e);
                        set.remove(cls);
                        this.f5834c.put(cls, t);
                    } catch (Throwable th) {
                        throw new StartupException(th);
                    }
                } else {
                    t = (T) this.f5834c.get(cls);
                }
                Trace.m36659a();
            } else {
                throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
            }
        }
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m36726a() {
        try {
            try {
                Trace.m36658a("Startup");
                Bundle bundle = this.f5836e.getPackageManager().getProviderInfo(new ComponentName(this.f5836e.getPackageName(), InitializationProvider.class.getName()), 128).metaData;
                String string = this.f5836e.getString(C0619R.string.androidx_startup);
                if (bundle != null) {
                    HashSet hashSet = new HashSet();
                    for (String str : bundle.keySet()) {
                        if (string.equals(bundle.getString(str, null))) {
                            Class<?> cls = Class.forName(str);
                            if (Initializer.class.isAssignableFrom(cls)) {
                                this.f5835d.add(cls);
                                m36724a(cls, hashSet);
                            }
                        }
                    }
                }
            } finally {
                Trace.m36659a();
            }
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException e) {
            throw new StartupException(e);
        }
    }
}
