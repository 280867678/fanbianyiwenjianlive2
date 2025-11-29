package mirror.android.app;

import android.app.Notification;
import android.graphics.drawable.Icon;
import mirror.RefClass;
import mirror.RefObject;

/* loaded from: classes.dex */
public class NotificationM {
    public static Class<?> TYPE = Notification.class;
    public static RefObject<Icon> mLargeIcon;
    public static RefObject<Icon> mSmallIcon;

    static {
        RefClass.load(NotificationM.class, Notification.class);
    }
}
