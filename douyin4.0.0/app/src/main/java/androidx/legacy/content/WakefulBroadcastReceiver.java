package androidx.legacy.content;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;

@Deprecated
/* loaded from: classes.dex */
public abstract class WakefulBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final String f6937a = "androidx.contentpager.content.wakelockid";

    /* renamed from: b */
    private static final SparseArray<PowerManager.WakeLock> f6938b = new SparseArray<>();

    /* renamed from: c */
    private static int f6939c = 1;

    /* renamed from: a_ */
    public static ComponentName m37201a_(Context context, Intent intent) {
        synchronized (f6938b) {
            int i = f6939c;
            f6939c++;
            if (f6939c <= 0) {
                f6939c = 1;
            }
            intent.putExtra(f6937a, i);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
            newWakeLock.setReferenceCounted(false);
            newWakeLock.acquire(60000L);
            f6938b.put(i, newWakeLock);
            return startService;
        }
    }

    /* renamed from: a */
    public static boolean m37202a(Intent intent) {
        int intExtra = intent.getIntExtra(f6937a, 0);
        if (intExtra == 0) {
            return false;
        }
        synchronized (f6938b) {
            PowerManager.WakeLock wakeLock = f6938b.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                f6938b.remove(intExtra);
                return true;
            }
            Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            return true;
        }
    }
}
