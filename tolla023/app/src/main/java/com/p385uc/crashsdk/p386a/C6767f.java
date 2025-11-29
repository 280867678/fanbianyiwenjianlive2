package com.p385uc.crashsdk.p386a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* renamed from: com.uc.crashsdk.a.f */
/* loaded from: classes.dex */
public class C6767f {

    /* renamed from: a */
    static final /* synthetic */ boolean f26558a = true;

    /* renamed from: b */
    private static volatile HandlerThread f26559b;

    /* renamed from: c */
    private static volatile HandlerThread f26560c;

    /* renamed from: d */
    private static volatile HandlerThread f26561d;

    /* renamed from: e */
    private static Handler f26562e;

    /* renamed from: f */
    private static Handler f26563f;

    /* renamed from: g */
    private static Handler f26564g;

    /* renamed from: h */
    private static Handler f26565h;

    /* renamed from: i */
    private static final HashMap<Object, Object[]> f26566i = new HashMap<>();

    /* renamed from: a */
    public static Handler m4635a(int i) {
        if (i == 0) {
            if (f26559b == null) {
                m4636a();
            }
            return f26562e;
        } else if (i == 1) {
            if (f26560c == null) {
                m4630b();
            }
            return f26563f;
        } else if (i == 2) {
            if (f26564g == null) {
                f26564g = new Handler(Looper.getMainLooper());
            }
            return f26564g;
        } else if (i == 3) {
            if (f26565h == null) {
                m4628c();
            }
            return f26565h;
        } else {
            throw new RuntimeException("unknown thread type: " + i);
        }
    }

    /* renamed from: a */
    private static synchronized void m4636a() {
        synchronized (C6767f.class) {
            if (f26559b == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
                f26559b = handlerThread;
                handlerThread.start();
                f26562e = new Handler(f26559b.getLooper());
            }
        }
    }

    /* renamed from: a */
    public static void m4632a(int i, Object[] objArr) {
        if (i != 10) {
            if (!f26558a) {
                throw new AssertionError();
            }
        } else if (!f26558a && objArr == null) {
            throw new AssertionError();
        } else {
            Runnable runnable = (Runnable) objArr[0];
            HashMap<Object, Object[]> hashMap = f26566i;
            synchronized (hashMap) {
                if (hashMap.get(runnable) != null) {
                    hashMap.remove(runnable);
                }
            }
            runnable.run();
        }
    }

    /* renamed from: a */
    public static void m4631a(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return;
        }
        HashMap<Object, Object[]> hashMap = f26566i;
        synchronized (hashMap) {
            objArr = hashMap.get(runnable);
        }
        if (objArr == null) {
            return;
        }
        int intValue = ((Integer) objArr[1]).intValue();
        Handler handler = null;
        if (intValue == 0) {
            handler = f26562e;
        } else if (intValue == 1) {
            handler = f26563f;
        } else if (intValue == 2) {
            handler = f26564g;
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
    public static boolean m4634a(int i, Runnable runnable) {
        return m4633a(i, runnable, 0L);
    }

    /* renamed from: a */
    public static boolean m4633a(int i, Runnable runnable, long j) {
        Handler m4635a;
        if (runnable == null || (m4635a = m4635a(i)) == null) {
            return false;
        }
        RunnableC6766e runnableC6766e = new RunnableC6766e(10, new Object[]{runnable});
        HashMap<Object, Object[]> hashMap = f26566i;
        synchronized (hashMap) {
            hashMap.put(runnable, new Object[]{runnableC6766e, Integer.valueOf(i)});
        }
        return m4635a.postDelayed(runnableC6766e, j);
    }

    /* renamed from: b */
    private static synchronized void m4630b() {
        synchronized (C6767f.class) {
            if (f26560c == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
                f26560c = handlerThread;
                handlerThread.start();
                f26563f = new Handler(f26560c.getLooper());
            }
        }
    }

    /* renamed from: b */
    public static boolean m4629b(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return false;
        }
        HashMap<Object, Object[]> hashMap = f26566i;
        synchronized (hashMap) {
            objArr = hashMap.get(runnable);
        }
        return objArr != null;
    }

    /* renamed from: c */
    private static synchronized void m4628c() {
        synchronized (C6767f.class) {
            if (f26561d == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
                f26561d = handlerThread;
                handlerThread.start();
                f26565h = new Handler(f26561d.getLooper());
            }
        }
    }
}
