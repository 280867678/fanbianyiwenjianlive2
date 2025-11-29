package mirror.android.app;

import android.app.Notification;
import android.content.Context;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

/* loaded from: classes.dex */
public class NotificationL {
    public static Class<?> TYPE = Notification.class;

    /* loaded from: classes.dex */
    public static class Builder {
        public static Class<?> TYPE = Notification.Builder.class;
        @MethodParams({Context.class, Notification.class})
        public static RefStaticMethod<Notification> rebuild;

        static {
            RefClass.load(Builder.class, Notification.Builder.class);
        }
    }

    static {
        RefClass.load(NotificationL.class, Notification.class);
    }
}
