package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import java.util.HashMap;
import java.util.WeakHashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.l */
/* loaded from: classes.dex */
public class WakeLocks {

    /* renamed from: a */
    private static final String f8527a = Logger.m30898a("WakeLocks");

    /* renamed from: b */
    private static final WeakHashMap<PowerManager.WakeLock, String> f8528b = new WeakHashMap<>();

    /* renamed from: a */
    public static PowerManager.WakeLock m30535a(@NonNull Context context, @NonNull String str) {
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getApplicationContext().getSystemService("power")).newWakeLock(1, str2);
        synchronized (f8528b) {
            f8528b.put(newWakeLock, str2);
        }
        return newWakeLock;
    }

    /* renamed from: a */
    public static void m30536a() {
        HashMap hashMap = new HashMap();
        synchronized (f8528b) {
            hashMap.putAll(f8528b);
        }
        for (PowerManager.WakeLock wakeLock : hashMap.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                Logger.m30900a().mo30894d(f8527a, String.format("WakeLock held for %s", hashMap.get(wakeLock)), new Throwable[0]);
            }
        }
    }

    private WakeLocks() {
    }
}
