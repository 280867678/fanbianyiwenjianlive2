package com.google.android.gms.common.p188c;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.ScheduledExecutorService;

@KeepForSdk
/* renamed from: com.google.android.gms.common.c.a */
/* loaded from: classes.dex */
public class C2749a {

    /* renamed from: a */
    private static AbstractC2750a f19271a;

    /* renamed from: com.google.android.gms.common.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2750a {
        @KeepForSdk
        /* renamed from: a */
        ScheduledExecutorService mo19300a();
    }

    @KeepForSdk
    /* renamed from: a */
    public static synchronized AbstractC2750a m19301a() {
        AbstractC2750a aVar;
        synchronized (C2749a.class) {
            if (f19271a == null) {
                f19271a = new C2751b();
            }
            aVar = f19271a;
        }
        return aVar;
    }

    private C2749a() {
    }
}
