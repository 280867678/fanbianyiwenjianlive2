package android.support.p025v4.content;

import android.content.BroadcastReceiver;
import android.os.PowerManager;
import android.util.SparseArray;

@Deprecated
/* renamed from: android.support.v4.content.WakefulBroadcastReceiver */
/* loaded from: classes.dex */
public abstract class WakefulBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final SparseArray<PowerManager.WakeLock> f1905a = new SparseArray<>();

    /* renamed from: b */
    private static int f1906b = 1;
}
