package com.google.android.gms.common.p208c;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.ScheduledExecutorService;

@KeepForSdk
/* renamed from: com.google.android.gms.common.c.a */
/* loaded from: classes.dex */
public class C3112a {

    /* renamed from: a */
    private static AbstractC3113a f21297a;

    /* renamed from: com.google.android.gms.common.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3113a {
        @KeepForSdk
        /* renamed from: a */
        ScheduledExecutorService mo21885a();
    }

    @KeepForSdk
    /* renamed from: a */
    public static synchronized AbstractC3113a m21886a() {
        AbstractC3113a aVar;
        synchronized (C3112a.class) {
            if (f21297a == null) {
                f21297a = new C3114b();
            }
            aVar = f21297a;
        }
        return aVar;
    }

    private C3112a() {
    }
}
