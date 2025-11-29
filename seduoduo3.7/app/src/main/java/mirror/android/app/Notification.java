package mirror.android.app;

import android.app.PendingIntent;
import android.content.Context;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefMethod;

/* loaded from: classes.dex */
public class Notification {
    public static Class<?> TYPE = android.app.Notification.class;
    @MethodParams({Context.class, CharSequence.class, CharSequence.class, PendingIntent.class})
    public static RefMethod<Void> setLatestEventInfo;

    static {
        RefClass.load(Notification.class, android.app.Notification.class);
    }
}
