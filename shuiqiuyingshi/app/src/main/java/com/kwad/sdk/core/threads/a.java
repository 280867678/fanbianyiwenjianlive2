package com.kwad.sdk.core.threads;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, WeakReference<C0316a>> f3431a = new ConcurrentHashMap();

    /* renamed from: com.kwad.sdk.core.threads.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0316a {

        /* renamed from: a  reason: collision with root package name */
        private HandlerThread f3432a;

        /* renamed from: b  reason: collision with root package name */
        private Handler f3433b;

        public C0316a(String str) {
            String str2;
            if (TextUtils.isEmpty(str)) {
                str2 = "ksad-HT";
            } else {
                str2 = "ksad-" + str;
            }
            HandlerThread handlerThread = new HandlerThread(str2);
            this.f3432a = handlerThread;
            handlerThread.start();
            this.f3433b = new Handler(this.f3432a.getLooper());
        }

        public final Handler a() {
            return this.f3433b;
        }
    }

    public static synchronized Handler a() {
        Handler a2;
        synchronized (a.class) {
            a2 = a("commonHT").a();
        }
        return a2;
    }

    private static C0316a a(String str) {
        WeakReference<C0316a> weakReference = f3431a.get(str);
        if (weakReference == null || weakReference.get() == null) {
            C0316a c0316a = new C0316a(str);
            f3431a.put(str, new WeakReference<>(c0316a));
            return c0316a;
        }
        return weakReference.get();
    }

    public static synchronized Handler b() {
        Handler a2;
        synchronized (a.class) {
            a2 = a("reportHT").a();
        }
        return a2;
    }
}
