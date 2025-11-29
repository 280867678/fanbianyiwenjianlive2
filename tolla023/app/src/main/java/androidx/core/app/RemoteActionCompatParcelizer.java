package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.AbstractC0819b;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0819b abstractC0819b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2678a = (IconCompat) abstractC0819b.m23917v(remoteActionCompat.f2678a, 1);
        remoteActionCompat.f2679b = abstractC0819b.m23923l(remoteActionCompat.f2679b, 2);
        remoteActionCompat.f2680c = abstractC0819b.m23923l(remoteActionCompat.f2680c, 3);
        remoteActionCompat.f2681d = (PendingIntent) abstractC0819b.m23920r(remoteActionCompat.f2681d, 4);
        remoteActionCompat.f2682e = abstractC0819b.m23925h(remoteActionCompat.f2682e, 5);
        remoteActionCompat.f2683f = abstractC0819b.m23925h(remoteActionCompat.f2683f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0819b abstractC0819b) {
        abstractC0819b.m23916x(false, false);
        abstractC0819b.m23931M(remoteActionCompat.f2678a, 1);
        abstractC0819b.m23937D(remoteActionCompat.f2679b, 2);
        abstractC0819b.m23937D(remoteActionCompat.f2680c, 3);
        abstractC0819b.m23935H(remoteActionCompat.f2681d, 4);
        abstractC0819b.m23915z(remoteActionCompat.f2682e, 5);
        abstractC0819b.m23915z(remoteActionCompat.f2683f, 6);
    }
}
