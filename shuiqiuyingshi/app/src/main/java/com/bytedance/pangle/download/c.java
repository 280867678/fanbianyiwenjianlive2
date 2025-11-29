package com.bytedance.pangle.download;

import android.os.Handler;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class c {
    private static volatile c e;

    /* renamed from: a  reason: collision with root package name */
    final Map<String, Long> f908a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Handler f909b = new Handler(Looper.getMainLooper());
    public final Map<String, Runnable> c = new ConcurrentHashMap();
    final Map<String, Runnable> d = new ConcurrentHashMap();

    private c() {
    }

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }
}
