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

    /* renamed from: a  reason: collision with root package name */
    private static final String f1360a = "androidx.contentpager.content.wakelockid";

    /* renamed from: b  reason: collision with root package name */
    private static final SparseArray<PowerManager.WakeLock> f1361b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private static int f1362c = 1;

    public static boolean a(Intent intent) {
        int intExtra = intent.getIntExtra(f1360a, 0);
        if (intExtra == 0) {
            return false;
        }
        synchronized (f1361b) {
            PowerManager.WakeLock wakeLock = f1361b.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                f1361b.remove(intExtra);
                return true;
            }
            Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            return true;
        }
    }

    public static ComponentName b(Context context, Intent intent) {
        synchronized (f1361b) {
            int i = f1362c;
            f1362c++;
            if (f1362c <= 0) {
                f1362c = 1;
            }
            intent.putExtra(f1360a, i);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
            newWakeLock.setReferenceCounted(false);
            newWakeLock.acquire(60000L);
            f1361b.put(i, newWakeLock);
            return startService;
        }
    }
}
