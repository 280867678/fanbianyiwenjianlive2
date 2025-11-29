package com.p262mh.webappStart.util;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.mh.webappStart.util.i */
/* loaded from: classes3.dex */
public class HandlerC8254i extends Handler {

    /* renamed from: a */
    private static volatile HandlerC8254i f26505a;

    /* renamed from: a */
    public static HandlerC8254i m43332a() {
        if (f26505a == null) {
            synchronized (HandlerC8254i.class) {
                if (f26505a == null) {
                    f26505a = new HandlerC8254i();
                }
            }
        }
        return f26505a;
    }

    private HandlerC8254i() {
        super(Looper.getMainLooper());
    }
}
