package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.AbstractC0795b;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0795b abstractC0795b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2678a = (IconCompat) abstractC0795b.mo4811v(remoteActionCompat.f2678a, 1);
        remoteActionCompat.f2679b = abstractC0795b.mo4801l(remoteActionCompat.f2679b, 2);
        remoteActionCompat.f2680c = abstractC0795b.mo4801l(remoteActionCompat.f2680c, 3);
        remoteActionCompat.f2681d = (PendingIntent) abstractC0795b.mo4807r(remoteActionCompat.f2681d, 4);
        remoteActionCompat.f2682e = abstractC0795b.mo4797h(remoteActionCompat.f2682e, 5);
        remoteActionCompat.f2683f = abstractC0795b.mo4797h(remoteActionCompat.f2683f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0795b abstractC0795b) {
        abstractC0795b.mo4813x(false, false);
        abstractC0795b.mo4792M(remoteActionCompat.f2678a, 1);
        abstractC0795b.mo4783D(remoteActionCompat.f2679b, 2);
        abstractC0795b.mo4783D(remoteActionCompat.f2680c, 3);
        abstractC0795b.mo4787H(remoteActionCompat.f2681d, 4);
        abstractC0795b.mo4815z(remoteActionCompat.f2682e, 5);
        abstractC0795b.mo4815z(remoteActionCompat.f2683f, 6);
    }
}
