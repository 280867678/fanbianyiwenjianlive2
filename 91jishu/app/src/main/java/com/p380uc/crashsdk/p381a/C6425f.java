package com.p380uc.crashsdk.p381a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* renamed from: com.uc.crashsdk.a.f */
/* loaded from: classes.dex */
public class C6425f {

    /* renamed from: a */
    static final /* synthetic */ boolean f25800a = true;

    /* renamed from: b */
    private static volatile HandlerThread f25801b;

    /* renamed from: c */
    private static volatile HandlerThread f25802c;

    /* renamed from: d */
    private static volatile HandlerThread f25803d;

    /* renamed from: e */
    private static Handler f25804e;

    /* renamed from: f */
    private static Handler f25805f;

    /* renamed from: g */
    private static Handler f25806g;

    /* renamed from: h */
    private static Handler f25807h;

    /* renamed from: i */
    private static final HashMap<Object, Object[]> f25808i = new HashMap<>();

    /* renamed from: a */
    public static Handler m4506a(int i) {
        if (i == 0) {
            if (f25801b == null) {
                m4507a();
            }
            return f25804e;
        } else if (i == 1) {
            if (f25802c == null) {
                m4501b();
            }
            return f25805f;
        } else if (i == 2) {
            if (f25806g == null) {
                f25806g = new Handler(Looper.getMainLooper());
            }
            return f25806g;
        } else if (i == 3) {
            if (f25807h == null) {
                m4499c();
            }
            return f25807h;
        } else {
            throw new RuntimeException("unknown thread type: " + i);
        }
    }

    /* renamed from: a */
    private static synchronized void m4507a() {
        synchronized (C6425f.class) {
            if (f25801b == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
                f25801b = handlerThread;
                handlerThread.start();
                f25804e = new Handler(f25801b.getLooper());
            }
        }
    }

    /* renamed from: a */
    public static void m4503a(int i, Object[] objArr) {
        if (i != 10) {
            if (!f25800a) {
                throw new AssertionError();
            }
        } else if (!f25800a && objArr == null) {
            throw new AssertionError();
        } else {
            Runnable runnable = (Runnable) objArr[0];
            HashMap<Object, Object[]> hashMap = f25808i;
            synchronized (hashMap) {
                if (hashMap.get(runnable) != null) {
                    hashMap.remove(runnable);
                }
            }
            runnable.run();
        }
    }

    /* renamed from: a */
    public static void m4502a(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return;
        }
        HashMap<Object, Object[]> hashMap = f25808i;
        synchronized (hashMap) {
            objArr = hashMap.get(runnable);
        }
        if (objArr == null) {
            return;
        }
        int intValue = ((Integer) objArr[1]).intValue();
        Handler handler = null;
        if (intValue == 0) {
            handler = f25804e;
        } else if (intValue == 1) {
            handler = f25805f;
        } else if (intValue == 2) {
            handler = f25806g;
        }
        if (handler != null) {
            handler.removeCallbacks((Runnable) objArr[0]);
        }
        synchronized (hashMap) {
            if (hashMap.get(runnable) != null) {
                hashMap.remove(runnable);
            }
        }
    }

    /* renamed from: a */
    public static boolean m4505a(int i, Runnable runnable) {
        return m4504a(i, runnable, 0L);
    }

    /* renamed from: a */
    public static boolean m4504a(int i, Runnable runnable, long j) {
        Handler m4506a;
        if (runnable == null || (m4506a = m4506a(i)) == null) {
            return false;
        }
        RunnableC6424e runnableC6424e = new RunnableC6424e(10, new Object[]{runnable});
        HashMap<Object, Object[]> hashMap = f25808i;
        synchronized (hashMap) {
            hashMap.put(runnable, new Object[]{runnableC6424e, Integer.valueOf(i)});
        }
        return m4506a.postDelayed(runnableC6424e, j);
    }

    /* renamed from: b */
    private static synchronized void m4501b() {
        synchronized (C6425f.class) {
            if (f25802c == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
                f25802c = handlerThread;
                handlerThread.start();
                f25805f = new Handler(f25802c.getLooper());
            }
        }
    }

    /* renamed from: b */
    public static boolean m4500b(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return false;
        }
        HashMap<Object, Object[]> hashMap = f25808i;
        synchronized (hashMap) {
            objArr = hashMap.get(runnable);
        }
        return objArr != null;
    }

    /* renamed from: c */
    private static synchronized void m4499c() {
        synchronized (C6425f.class) {
            if (f25803d == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
                f25803d = handlerThread;
                handlerThread.start();
                f25807h = new Handler(f25803d.getLooper());
            }
        }
    }
}
