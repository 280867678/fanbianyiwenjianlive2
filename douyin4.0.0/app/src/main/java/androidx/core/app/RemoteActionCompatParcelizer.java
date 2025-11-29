package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f4420a = (IconCompat) versionedParcel.m35222b((VersionedParcel) remoteActionCompat.f4420a, 1);
        remoteActionCompat.f4421b = versionedParcel.m35221b(remoteActionCompat.f4421b, 2);
        remoteActionCompat.f4422c = versionedParcel.m35221b(remoteActionCompat.f4422c, 3);
        remoteActionCompat.f4423d = (PendingIntent) versionedParcel.m35227b((VersionedParcel) remoteActionCompat.f4423d, 4);
        remoteActionCompat.f4424e = versionedParcel.m35212b(remoteActionCompat.f4424e, 5);
        remoteActionCompat.f4425f = versionedParcel.m35212b(remoteActionCompat.f4425f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo35171a(false, false);
        versionedParcel.m35267a(remoteActionCompat.f4420a, 1);
        versionedParcel.m35263a(remoteActionCompat.f4421b, 2);
        versionedParcel.m35263a(remoteActionCompat.f4422c, 3);
        versionedParcel.m35272a(remoteActionCompat.f4423d, 4);
        versionedParcel.m35251a(remoteActionCompat.f4424e, 5);
        versionedParcel.m35251a(remoteActionCompat.f4425f, 6);
    }
}
