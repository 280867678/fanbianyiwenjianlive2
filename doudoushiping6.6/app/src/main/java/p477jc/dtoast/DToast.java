package p477jc.dtoast;

import android.app.Activity;
import android.content.Context;
import android.support.p019v4.app.NotificationManagerCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p477jc.dtoast.inner.ActivityToast;
import p477jc.dtoast.inner.DovaToast;
import p477jc.dtoast.inner.IToast;
import p477jc.dtoast.inner.SystemToast;

/* renamed from: jc.dtoast.DToast */
/* loaded from: classes3.dex */
public class DToast {
    public static final int DURATION_LONG = 3500;
    public static final int DURATION_SHORT = 2000;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: jc.dtoast.DToast$Duration */
    /* loaded from: classes3.dex */
    public @interface Duration {
    }

    public static void enableLog(boolean z) {
        DUtil.enableLog = z;
    }

    public static IToast make(Context context) {
        if (context == null) {
            return null;
        }
        if (NotificationManagerCompat.from(context).areNotificationsEnabled() || SystemToast.isValid4HookINotificationManager() || DUtil.isWhiteList()) {
            return new SystemToast(context);
        }
        if (!(context instanceof Activity) || !DovaToast.isBadChoice()) {
            return new DovaToast(context);
        }
        return new ActivityToast(context);
    }

    public static void cancel() {
        DovaToast.cancelAll();
        SystemToast.cancelAll();
    }

    public static void cancelActivityToast(Activity activity) {
        DovaToast.cancelActivityToast(activity);
    }
}
