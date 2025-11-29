package com.niming.framework.p267a;

import org.greenrobot.eventbus.EventBus;

/* renamed from: com.niming.framework.a.d */
/* loaded from: classes2.dex */
public class EventUtils {
    /* renamed from: a */
    public static void m9792a(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().register(obj);
        }
    }

    /* renamed from: b */
    public static void m9791b(Object obj) {
        if (EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }

    /* renamed from: c */
    public static void m9790c(Object obj) {
        EventBus.getDefault().post(obj);
    }
}
