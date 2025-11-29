package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.b */
/* loaded from: classes.dex */
public class C6628b implements AbstractC6638f {

    /* renamed from: a */
    private static Map<String, Boolean> f24831a = new HashMap();

    /* renamed from: b */
    private static Object f24832b = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.config.b$a */
    /* loaded from: classes.dex */
    public static class C6630a {

        /* renamed from: a */
        private static final C6628b f24833a = new C6628b();

        private C6630a() {
        }
    }

    private C6628b() {
    }

    /* renamed from: a */
    public static boolean m28890a(String str) {
        if (!C6632d.m28896a(str)) {
            return false;
        }
        synchronized (f24832b) {
            if (!f24831a.containsKey(str)) {
                return true;
            }
            return f24831a.get(str).booleanValue();
        }
    }

    /* renamed from: b */
    public static C6628b m28891b() {
        return C6630a.f24833a;
    }

    /* renamed from: a */
    public void mo23939a() {
        synchronized (f24832b) {
            f24831a.clear();
        }
    }

    @Override // com.umeng.commonsdk.config.AbstractC6638f
    /* renamed from: a */
    public void mo23940a(String str, Boolean bool) {
        if (!C6632d.m28896a(str)) {
            return;
        }
        synchronized (f24832b) {
            Map<String, Boolean> map = f24831a;
            if (map != null) {
                map.put(str, bool);
            }
        }
    }
}
