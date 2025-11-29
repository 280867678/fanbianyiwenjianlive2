package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.C3535dq;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eb */
/* loaded from: classes.dex */
abstract class AbstractC3548eb<T extends C3535dq> {

    /* renamed from: a */
    private static final Logger f22128a = Logger.getLogger(zzen.class.getName());

    /* renamed from: b */
    private static String f22129b = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";

    AbstractC3548eb() {
    }

    /* renamed from: a */
    protected abstract T m20587a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends C3535dq> T m20586a(Class<T> cls) {
        String str;
        ClassLoader classLoader = AbstractC3548eb.class.getClassLoader();
        if (cls.equals(C3535dq.class)) {
            str = f22129b;
        } else if (cls.getPackage().equals(AbstractC3548eb.class.getPackage())) {
            str = String.format("%s.BlazeGenerated%sLoader", cls.getPackage().getName(), cls.getSimpleName());
        } else {
            throw new IllegalArgumentException(cls.getName());
        }
        try {
            try {
                try {
                    try {
                        return cls.cast(((AbstractC3548eb) Class.forName(str, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0])).m20587a());
                    } catch (InstantiationException e) {
                        throw new IllegalStateException(e);
                    }
                } catch (InvocationTargetException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new IllegalStateException(e3);
            } catch (NoSuchMethodException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            Iterator it = ServiceLoader.load(AbstractC3548eb.class, classLoader).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    arrayList.add(cls.cast(((AbstractC3548eb) it.next()).m20587a()));
                } catch (ServiceConfigurationError e5) {
                    Logger logger = f22128a;
                    Level level = Level.SEVERE;
                    String valueOf = String.valueOf(cls.getSimpleName());
                    logger.logp(level, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", valueOf.length() != 0 ? "Unable to load ".concat(valueOf) : new String("Unable to load "), (Throwable) e5);
                }
            }
            if (arrayList.size() == 1) {
                return (T) ((C3535dq) arrayList.get(0));
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (T) ((C3535dq) cls.getMethod("combine", Collection.class).invoke(null, arrayList));
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(e6);
            } catch (NoSuchMethodException e7) {
                throw new IllegalStateException(e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(e8);
            }
        }
    }
}
