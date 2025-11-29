package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import java.util.HashMap;
import java.util.WeakHashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.n */
/* loaded from: classes.dex */
public class WakeLocks {

    /* renamed from: a */
    private static final String f10007a = Logger.m34417a("WakeLocks");

    /* renamed from: b */
    private static final WeakHashMap<PowerManager.WakeLock, String> f10008b = new WeakHashMap<>();

    /* renamed from: a */
    public static PowerManager.WakeLock m34441a(@NonNull Context context, @NonNull String str) {
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getApplicationContext().getSystemService("power")).newWakeLock(1, str2);
        synchronized (f10008b) {
            f10008b.put(newWakeLock, str2);
        }
        return newWakeLock;
    }

    /* renamed from: a */
    public static void m34442a() {
        HashMap hashMap = new HashMap();
        synchronized (f10008b) {
            hashMap.putAll(f10008b);
        }
        for (PowerManager.WakeLock wakeLock : hashMap.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                Logger.m34419a().mo34413d(f10007a, String.format("WakeLock held for %s", hashMap.get(wakeLock)), new Throwable[0]);
            }
        }
    }

    private WakeLocks() {
    }
}
