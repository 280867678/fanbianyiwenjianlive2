package com.google.android.gms.common.n;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.ScheduledExecutorService;

@KeepForSdk
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static AbstractC0224a f6058a;

    /* renamed from: com.google.android.gms.common.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0224a {
        @KeepForSdk
        ScheduledExecutorService a();
    }

    private a() {
    }

    @KeepForSdk
    public static synchronized AbstractC0224a a() {
        AbstractC0224a aVar;
        synchronized (a.class) {
            if (f6058a == null) {
                f6058a = new b();
            }
            aVar = f6058a;
        }
        return aVar;
    }
}
