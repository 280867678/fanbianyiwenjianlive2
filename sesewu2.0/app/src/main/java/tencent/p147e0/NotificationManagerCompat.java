package tencent.p147e0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* renamed from: tencent.e0.j */
/* loaded from: classes.dex */
public final class NotificationManagerCompat {

    /* renamed from: a */
    public final Context f8149a;

    /* renamed from: b */
    public final NotificationManager f8150b;

    static {
        new HashSet();
    }

    public NotificationManagerCompat(Context context) {
        this.f8149a = context;
        this.f8150b = (NotificationManager) context.getSystemService("notification");
    }
}
