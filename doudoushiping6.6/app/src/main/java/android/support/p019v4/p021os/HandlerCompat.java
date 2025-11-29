package android.support.p019v4.p021os;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;

/* renamed from: android.support.v4.os.HandlerCompat */
/* loaded from: classes3.dex */
public final class HandlerCompat {
    public static boolean postDelayed(@AbstractC0208af Handler handler, @AbstractC0208af Runnable runnable, @AbstractC0209ag Object obj, long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            return handler.postDelayed(runnable, obj, j);
        }
        Message obtain = Message.obtain(handler, runnable);
        obtain.obj = obj;
        return handler.sendMessageDelayed(obtain, j);
    }

    private HandlerCompat() {
    }
}
