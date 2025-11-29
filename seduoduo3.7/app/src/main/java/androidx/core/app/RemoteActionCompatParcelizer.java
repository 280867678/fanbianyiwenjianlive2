package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f3178a = (IconCompat) versionedParcel.m36321a((VersionedParcel) remoteActionCompat.f3178a, 1);
        remoteActionCompat.f3179b = versionedParcel.m36319a(remoteActionCompat.f3179b, 2);
        remoteActionCompat.f3180c = versionedParcel.m36319a(remoteActionCompat.f3180c, 3);
        remoteActionCompat.f3181d = (PendingIntent) versionedParcel.m36323a((VersionedParcel) remoteActionCompat.f3181d, 4);
        remoteActionCompat.f3182e = versionedParcel.m36314a(remoteActionCompat.f3182e, 5);
        remoteActionCompat.f3183f = versionedParcel.m36314a(remoteActionCompat.f3183f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo36297a(false, false);
        versionedParcel.m36309b(remoteActionCompat.f3178a, 1);
        versionedParcel.m36308b(remoteActionCompat.f3179b, 2);
        versionedParcel.m36308b(remoteActionCompat.f3180c, 3);
        versionedParcel.m36311b(remoteActionCompat.f3181d, 4);
        versionedParcel.m36305b(remoteActionCompat.f3182e, 5);
        versionedParcel.m36305b(remoteActionCompat.f3183f, 6);
    }
}
