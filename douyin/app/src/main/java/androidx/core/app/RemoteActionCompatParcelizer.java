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
        remoteActionCompat.f723a = (IconCompat) versionedParcel.a((VersionedParcel) remoteActionCompat.f723a, 1);
        remoteActionCompat.f724b = versionedParcel.a(remoteActionCompat.f724b, 2);
        remoteActionCompat.f725c = versionedParcel.a(remoteActionCompat.f725c, 3);
        remoteActionCompat.f726d = (PendingIntent) versionedParcel.a((VersionedParcel) remoteActionCompat.f726d, 4);
        remoteActionCompat.e = versionedParcel.a(remoteActionCompat.e, 5);
        remoteActionCompat.f = versionedParcel.a(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.a(false, false);
        versionedParcel.b(remoteActionCompat.f723a, 1);
        versionedParcel.b(remoteActionCompat.f724b, 2);
        versionedParcel.b(remoteActionCompat.f725c, 3);
        versionedParcel.b(remoteActionCompat.f726d, 4);
        versionedParcel.b(remoteActionCompat.e, 5);
        versionedParcel.b(remoteActionCompat.f, 6);
    }
}
