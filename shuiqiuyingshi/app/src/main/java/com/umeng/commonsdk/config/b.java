package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* compiled from: CollectController.java */
/* loaded from: classes6.dex */
public class b implements f {

    /* renamed from: a  reason: collision with root package name */
    private static Map<String, Boolean> f5150a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static Object f5151b = new Object();

    private b() {
    }

    public void a() {
        synchronized (f5151b) {
            f5150a.clear();
        }
    }

    /* compiled from: CollectController.java */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final b f5152a = new b();

        private a() {
        }
    }

    public static b b() {
        return a.f5152a;
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (f5151b) {
            if (!f5150a.containsKey(str)) {
                return true;
            }
            return f5150a.get(str).booleanValue();
        }
    }

    @Override // com.umeng.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (!d.a(str)) {
            return;
        }
        synchronized (f5151b) {
            Map<String, Boolean> map = f5150a;
            if (map != null) {
                map.put(str, bool);
            }
        }
    }
}
