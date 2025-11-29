package com.p381uc.crashsdk.p382a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* renamed from: com.uc.crashsdk.a.f */
/* loaded from: classes.dex */
public class C6398f {

    /* renamed from: a */
    static final /* synthetic */ boolean f23643a = true;

    /* renamed from: b */
    private static volatile HandlerThread f23644b;

    /* renamed from: c */
    private static volatile HandlerThread f23645c;

    /* renamed from: d */
    private static volatile HandlerThread f23646d;

    /* renamed from: e */
    private static Handler f23647e;

    /* renamed from: f */
    private static Handler f23648f;

    /* renamed from: g */
    private static Handler f23649g;

    /* renamed from: h */
    private static Handler f23650h;

    /* renamed from: i */
    private static final HashMap<Object, Object[]> f23651i = new HashMap<>();

    /* renamed from: a */
    public static Handler m27597a(int i) {
        if (i == 0) {
            if (f23644b == null) {
                m27598a();
            }
            return f23647e;
        } else if (i == 1) {
            if (f23645c == null) {
                m27603b();
            }
            return f23648f;
        } else if (i == 2) {
            if (f23649g == null) {
                f23649g = new Handler(Looper.getMainLooper());
            }
            return f23649g;
        } else if (i == 3) {
            if (f23650h == null) {
                m27605c();
            }
            return f23650h;
        } else {
            throw new RuntimeException("unknown thread type: " + i);
        }
    }

    /* renamed from: a */
    private static synchronized void m27598a() {
        synchronized (C6398f.class) {
            if (f23644b == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
                f23644b = handlerThread;
                handlerThread.start();
                f23647e = new Handler(f23644b.getLooper());
            }
        }
    }

    /* renamed from: a */
    public static void m27599a(int i, Object[] objArr) {
        if (i != 10) {
            if (!f23643a) {
                throw new AssertionError();
            }
        } else if (!f23643a && objArr == null) {
            throw new AssertionError();
        } else {
            Runnable runnable = (Runnable) objArr[0];
            HashMap<Object, Object[]> hashMap = f23651i;
            synchronized (hashMap) {
                if (hashMap.get(runnable) != null) {
                    hashMap.remove(runnable);
                }
            }
            runnable.run();
        }
    }

    /* renamed from: a */
    public static void m27600a(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return;
        }
        HashMap<Object, Object[]> hashMap = f23651i;
        synchronized (hashMap) {
            objArr = hashMap.get(runnable);
        }
        if (objArr == null) {
            return;
        }
        int intValue = ((Integer) objArr[1]).intValue();
        Handler handler = null;
        if (intValue == 0) {
            handler = f23647e;
        } else if (intValue == 1) {
            handler = f23648f;
        } else if (intValue == 2) {
            handler = f23649g;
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
    public static boolean m27601a(int i, Runnable runnable) {
        return m27602a(i, runnable, 0L);
    }

    /* renamed from: a */
    public static boolean m27602a(int i, Runnable runnable, long j) {
        Handler m27597a;
        if (runnable == null || (m27597a = m27597a(i)) == null) {
            return false;
        }
        RunnableC6397e runnableC6397e = new RunnableC6397e(10, new Object[]{runnable});
        HashMap<Object, Object[]> hashMap = f23651i;
        synchronized (hashMap) {
            hashMap.put(runnable, new Object[]{runnableC6397e, Integer.valueOf(i)});
        }
        return m27597a.postDelayed(runnableC6397e, j);
    }

    /* renamed from: b */
    private static synchronized void m27603b() {
        synchronized (C6398f.class) {
            if (f23645c == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
                f23645c = handlerThread;
                handlerThread.start();
                f23648f = new Handler(f23645c.getLooper());
            }
        }
    }

    /* renamed from: b */
    public static boolean m27604b(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return false;
        }
        HashMap<Object, Object[]> hashMap = f23651i;
        synchronized (hashMap) {
            objArr = hashMap.get(runnable);
        }
        return objArr != null;
    }

    /* renamed from: c */
    private static synchronized void m27605c() {
        synchronized (C6398f.class) {
            if (f23646d == null) {
                HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
                f23646d = handlerThread;
                handlerThread.start();
                f23650h = new Handler(f23646d.getLooper());
            }
        }
    }
}
