package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.b */
/* loaded from: classes.dex */
public class C6655b implements AbstractC6665f {

    /* renamed from: a */
    private static Map<String, Boolean> f27679a = new HashMap();

    /* renamed from: b */
    private static Object f27680b = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.config.b$a */
    /* loaded from: classes.dex */
    public static class C6657a {

        /* renamed from: a */
        private static final C6655b f27681a = new C6655b();

        private C6657a() {
        }
    }

    private C6655b() {
    }

    /* renamed from: a */
    public static boolean m3373a(String str) {
        if (!C6659d.m3370a(str)) {
            return false;
        }
        synchronized (f27680b) {
            if (!f27679a.containsKey(str)) {
                return true;
            }
            return f27679a.get(str).booleanValue();
        }
    }

    /* renamed from: b */
    public static C6655b m3372b() {
        return C6657a.f27681a;
    }

    /* renamed from: a */
    public void m3374a() {
        synchronized (f27680b) {
            f27679a.clear();
        }
    }

    @Override // com.umeng.commonsdk.config.AbstractC6665f
    /* renamed from: a */
    public void mo3368a(String str, Boolean bool) {
        if (!C6659d.m3370a(str)) {
            return;
        }
        synchronized (f27680b) {
            Map<String, Boolean> map = f27679a;
            if (map != null) {
                map.put(str, bool);
            }
        }
    }
}
