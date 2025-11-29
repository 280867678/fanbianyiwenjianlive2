package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.b */
/* loaded from: classes2.dex */
public class C6997b implements AbstractC7007f {

    /* renamed from: a */
    private static Map<String, Boolean> f28437a = new HashMap();

    /* renamed from: b */
    private static Object f28438b = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.config.b$a */
    /* loaded from: classes2.dex */
    public static class C6999a {

        /* renamed from: a */
        private static final C6997b f28439a = new C6997b();

        private C6999a() {
        }
    }

    private C6997b() {
    }

    /* renamed from: a */
    public static boolean m3502a(String str) {
        if (!C7001d.m3499a(str)) {
            return false;
        }
        synchronized (f28438b) {
            if (!f28437a.containsKey(str)) {
                return true;
            }
            return f28437a.get(str).booleanValue();
        }
    }

    /* renamed from: b */
    public static C6997b m3501b() {
        return C6999a.f28439a;
    }

    /* renamed from: a */
    public void m3503a() {
        synchronized (f28438b) {
            f28437a.clear();
        }
    }

    @Override // com.umeng.commonsdk.config.AbstractC7007f
    /* renamed from: a */
    public void mo3497a(String str, Boolean bool) {
        if (!C7001d.m3499a(str)) {
            return;
        }
        synchronized (f28438b) {
            Map<String, Boolean> map = f28437a;
            if (map != null) {
                map.put(str, bool);
            }
        }
    }
}
