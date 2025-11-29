package com.one.cucumber.utils;

import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.utils.u */
/* loaded from: classes3.dex */
public class C10721u {
    /* renamed from: a */
    public static void m36066a(Object obj) {
        if (obj != null && !EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().register(obj);
        }
    }

    /* renamed from: b */
    public static void m36065b(Object obj) {
        if (obj != null && !EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().registerSticky(obj);
        }
    }

    /* renamed from: c */
    public static void m36064c(Object obj) {
        if (obj != null && EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }

    /* renamed from: d */
    public static void m36063d(Object obj) {
        if (obj != null) {
            EventBus.getDefault().post(obj);
        }
    }

    /* renamed from: e */
    public static void m36062e(Object obj) {
        if (obj != null) {
            EventBus.getDefault().postSticky(obj);
        }
    }
}
