package com.umeng.commonsdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.utils.onMessageSendListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class UMConfigureImpl {

    /* renamed from: a */
    private static String f28418a = "delayed_transmission_flag_new";

    /* renamed from: e */
    private static final int f28422e = 1000;

    /* renamed from: f */
    private static ScheduledExecutorService f28423f;

    /* renamed from: g */
    private static Context f28424g;

    /* renamed from: b */
    private static CopyOnWriteArrayList<onMessageSendListener> f28419b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    private static int f28420c = 0;

    /* renamed from: d */
    private static boolean f28421d = false;

    /* renamed from: h */
    private static int f28425h = 0;

    /* renamed from: i */
    private static Runnable f28426i = new Runnable() { // from class: com.umeng.commonsdk.UMConfigureImpl.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (UMConfigureImpl.f28420c == 0 || UMConfigureImpl.f28425h >= 10) {
                    if (!UMConfigureImpl.f28421d) {
                        boolean unused = UMConfigureImpl.f28421d = true;
                        UMConfigureImpl.m3523b(UMConfigureImpl.f28424g);
                    }
                    if (UMConfigureImpl.f28423f != null) {
                        UMConfigureImpl.f28423f.shutdown();
                        ScheduledExecutorService unused2 = UMConfigureImpl.f28423f = null;
                    }
                }
                UMConfigureImpl.m3517f();
            } catch (Exception unused3) {
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static synchronized void m3523b(Context context) {
        synchronized (UMConfigureImpl.class) {
            try {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
                CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f28419b;
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<onMessageSendListener> it = f28419b.iterator();
                    while (it.hasNext()) {
                        it.next().onMessageSend();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    private static void m3521c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f28418a, 0);
            if (sharedPreferences == null) {
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(f28418a, true);
            edit.commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static boolean m3519d(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f28418a, 0);
            if (sharedPreferences == null) {
                return false;
            }
            return sharedPreferences.getBoolean(f28418a, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    static /* synthetic */ int m3517f() {
        int i = f28425h;
        f28425h = i + 1;
        return i;
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        f28424g = context;
        try {
            if (f28420c < 1 || m3519d(context)) {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
            } else {
                UMEnvelopeBuild.setTransmissionSendFlag(false);
                m3521c(context);
                if (f28423f == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
                    f28423f = newScheduledThreadPool;
                    newScheduledThreadPool.scheduleAtFixedRate(f28426i, 0L, 100L, TimeUnit.MILLISECONDS);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized void registerInterruptFlag() {
        synchronized (UMConfigureImpl.class) {
            try {
                f28420c++;
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized void registerMessageSendListener(onMessageSendListener onmessagesendlistener) {
        CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList;
        synchronized (UMConfigureImpl.class) {
            try {
                CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList2 = f28419b;
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.add(onmessagesendlistener);
                }
                if (UMEnvelopeBuild.getTransmissionSendFlag() && (copyOnWriteArrayList = f28419b) != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<onMessageSendListener> it = f28419b.iterator();
                    while (it.hasNext()) {
                        it.next().onMessageSend();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized void removeInterruptFlag() {
        synchronized (UMConfigureImpl.class) {
            try {
                f28420c--;
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized void removeMessageSendListener(onMessageSendListener onmessagesendlistener) {
        synchronized (UMConfigureImpl.class) {
            try {
                CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f28419b;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(onmessagesendlistener);
                }
            } catch (Exception unused) {
            }
        }
    }
}
