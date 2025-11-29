package com.niming.framework.b;

import org.greenrobot.eventbus.EventBus;

/* compiled from: EventUtils.java */
/* loaded from: classes2.dex */
public class d {
    public static void a(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().register(obj);
        }
    }

    public static void b(Object obj) {
        EventBus.getDefault().post(obj);
    }

    public static void c(Object obj) {
        if (EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }
}
