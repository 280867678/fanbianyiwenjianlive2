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
    public static final SparseArray<PowerManager.WakeLock> f4586a = new SparseArray<>();

    /* renamed from: b */
    public static int f4587b = 1;

    /* renamed from: a */
    public static boolean m38268a(Intent intent) {
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return false;
        }
        synchronized (f4586a) {
            PowerManager.WakeLock wakeLock = f4586a.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                f4586a.remove(intExtra);
                return true;
            }
            Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            return true;
        }
    }

    /* renamed from: b */
    public static ComponentName m38267b(Context context, Intent intent) {
        synchronized (f4586a) {
            int i = f4587b;
            f4587b++;
            if (f4587b <= 0) {
                f4587b = 1;
            }
            intent.putExtra("androidx.contentpager.content.wakelockid", i);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
            newWakeLock.setReferenceCounted(false);
            newWakeLock.acquire(60000L);
            f4586a.put(i, newWakeLock);
            return startService;
        }
    }
}
