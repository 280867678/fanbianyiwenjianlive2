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
    private static final String f5482a = "androidx.contentpager.content.wakelockid";

    /* renamed from: b */
    private static final SparseArray<PowerManager.WakeLock> f5483b = new SparseArray<>();

    /* renamed from: c */
    private static int f5484c = 1;

    /* renamed from: a_ */
    public static ComponentName m33520a_(Context context, Intent intent) {
        synchronized (f5483b) {
            int i = f5484c;
            f5484c++;
            if (f5484c <= 0) {
                f5484c = 1;
            }
            intent.putExtra(f5482a, i);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
            newWakeLock.setReferenceCounted(false);
            newWakeLock.acquire(60000L);
            f5483b.put(i, newWakeLock);
            return startService;
        }
    }

    /* renamed from: a */
    public static boolean m33521a(Intent intent) {
        int intExtra = intent.getIntExtra(f5482a, 0);
        if (intExtra == 0) {
            return false;
        }
        synchronized (f5483b) {
            PowerManager.WakeLock wakeLock = f5483b.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                f5483b.remove(intExtra);
                return true;
            }
            Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            return true;
        }
    }
}
