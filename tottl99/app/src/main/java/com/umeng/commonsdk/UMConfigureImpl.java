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

/* loaded from: classes.dex */
public class UMConfigureImpl {

    /* renamed from: a */
    private static String f24812a = "delayed_transmission_flag_new";

    /* renamed from: e */
    private static final int f24816e = 1000;

    /* renamed from: f */
    private static ScheduledExecutorService f24817f;

    /* renamed from: g */
    private static Context f24818g;

    /* renamed from: b */
    private static CopyOnWriteArrayList<onMessageSendListener> f24813b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    private static int f24814c = 0;

    /* renamed from: d */
    private static boolean f24815d = false;

    /* renamed from: h */
    private static int f24819h = 0;

    /* renamed from: i */
    private static Runnable f24820i = new Runnable() { // from class: com.umeng.commonsdk.UMConfigureImpl.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (UMConfigureImpl.f24814c == 0 || UMConfigureImpl.f24819h >= 10) {
                    if (!UMConfigureImpl.f24815d) {
                        boolean unused = UMConfigureImpl.f24815d = true;
                        UMConfigureImpl.m28870b(UMConfigureImpl.f24818g);
                    }
                    if (UMConfigureImpl.f24817f != null) {
                        UMConfigureImpl.f24817f.shutdown();
                        ScheduledExecutorService unused2 = UMConfigureImpl.f24817f = null;
                    }
                }
                UMConfigureImpl.m28876f();
            } catch (Exception unused3) {
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static synchronized void m28870b(Context context) {
        synchronized (UMConfigureImpl.class) {
            try {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
                CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f24813b;
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<onMessageSendListener> it = f24813b.iterator();
                    while (it.hasNext()) {
                        it.next().onMessageSend();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    private static void m28871c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f24812a, 0);
            if (sharedPreferences == null) {
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(f24812a, true);
            edit.commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static boolean m28874d(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f24812a, 0);
            if (sharedPreferences == null) {
                return false;
            }
            return sharedPreferences.getBoolean(f24812a, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    static /* synthetic */ int m28876f() {
        int i = f24819h;
        f24819h = i + 1;
        return i;
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        f24818g = context;
        try {
            if (f24814c < 1 || m28874d(context)) {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
            } else {
                UMEnvelopeBuild.setTransmissionSendFlag(false);
                m28871c(context);
                if (f24817f == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
                    f24817f = newScheduledThreadPool;
                    newScheduledThreadPool.scheduleAtFixedRate(f24820i, 0L, 100L, TimeUnit.MILLISECONDS);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized void registerInterruptFlag() {
        synchronized (UMConfigureImpl.class) {
            try {
                f24814c++;
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized void registerMessageSendListener(onMessageSendListener onmessagesendlistener) {
        CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList;
        synchronized (UMConfigureImpl.class) {
            try {
                CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList2 = f24813b;
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.add(onmessagesendlistener);
                }
                if (UMEnvelopeBuild.getTransmissionSendFlag() && (copyOnWriteArrayList = f24813b) != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<onMessageSendListener> it = f24813b.iterator();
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
                f24814c--;
            } catch (Exception unused) {
            }
        }
    }

    public static synchronized void removeMessageSendListener(onMessageSendListener onmessagesendlistener) {
        synchronized (UMConfigureImpl.class) {
            try {
                CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f24813b;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(onmessagesendlistener);
                }
            } catch (Exception unused) {
            }
        }
    }
}
