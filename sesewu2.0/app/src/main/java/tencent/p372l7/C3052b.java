package tencent.p372l7;

import android.os.Looper;
import android.util.Log;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.l7.b */
/* loaded from: classes.dex */
public final class C3052b {

    /* renamed from: a */
    public static volatile ClassLoader f13234a;

    /* renamed from: b */
    public static volatile Thread f13235b;

    /* renamed from: a */
    public static synchronized ClassLoader m7206a() {
        ClassLoader classLoader;
        synchronized (C3052b.class) {
            if (f13234a == null) {
                f13234a = m7205b();
            }
            classLoader = f13234a;
        }
        return classLoader;
    }

    /* renamed from: b */
    public static synchronized ClassLoader m7205b() {
        synchronized (C3052b.class) {
            ClassLoader classLoader = null;
            if (f13235b == null) {
                f13235b = m7204c();
                if (f13235b == null) {
                    return null;
                }
            }
            synchronized (f13235b) {
                try {
                    classLoader = f13235b.getContextClassLoader();
                } catch (SecurityException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("DynamiteLoaderV2CL", valueOf.length() != 0 ? "Failed to get thread context classloader ".concat(valueOf) : new String("Failed to get thread context classloader "));
                }
            }
            return classLoader;
        }
    }

    /* renamed from: c */
    public static synchronized Thread m7204c() {
        C3051a aVar;
        C3051a aVar2;
        SecurityException e;
        ThreadGroup threadGroup;
        synchronized (C3052b.class) {
            ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
            if (threadGroup2 == null) {
                return null;
            }
            synchronized (Void.class) {
                try {
                    int activeGroupCount = threadGroup2.activeGroupCount();
                    ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                    threadGroup2.enumerate(threadGroupArr);
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= activeGroupCount) {
                            threadGroup = null;
                            break;
                        }
                        threadGroup = threadGroupArr[i2];
                        if ("dynamiteLoader".equals(threadGroup.getName())) {
                            break;
                        }
                        i2++;
                    }
                    if (threadGroup == null) {
                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                    }
                    int activeCount = threadGroup.activeCount();
                    Thread[] threadArr = new Thread[activeCount];
                    threadGroup.enumerate(threadArr);
                    while (true) {
                        if (i >= activeCount) {
                            aVar = null;
                            break;
                        }
                        aVar = threadArr[i];
                        if ("GmsDynamite".equals(aVar.getName())) {
                            break;
                        }
                        i++;
                    }
                } catch (SecurityException e2) {
                    e = e2;
                    aVar2 = null;
                }
                if (aVar == null) {
                    try {
                        aVar2 = new C3051a(threadGroup);
                        try {
                            aVar2.setContextClassLoader(null);
                            aVar2.start();
                        } catch (SecurityException e3) {
                            e = e3;
                            String valueOf = String.valueOf(e.getMessage());
                            Log.w("DynamiteLoaderV2CL", valueOf.length() != 0 ? "Failed to enumerate thread/threadgroup ".concat(valueOf) : new String("Failed to enumerate thread/threadgroup "));
                            aVar = aVar2;
                            return aVar;
                        }
                    } catch (SecurityException e4) {
                        e = e4;
                        aVar2 = aVar;
                    }
                    aVar = aVar2;
                }
            }
            return aVar;
        }
    }
}
