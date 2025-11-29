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
        remoteActionCompat.f3068a = (IconCompat) versionedParcel.m31236b((VersionedParcel) remoteActionCompat.f3068a, 1);
        remoteActionCompat.f3069b = versionedParcel.m31235b(remoteActionCompat.f3069b, 2);
        remoteActionCompat.f3070c = versionedParcel.m31235b(remoteActionCompat.f3070c, 3);
        remoteActionCompat.f3071d = (PendingIntent) versionedParcel.m31241b((VersionedParcel) remoteActionCompat.f3071d, 4);
        remoteActionCompat.f3072e = versionedParcel.m31226b(remoteActionCompat.f3072e, 5);
        remoteActionCompat.f3073f = versionedParcel.m31226b(remoteActionCompat.f3073f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo31185a(false, false);
        versionedParcel.m31281a(remoteActionCompat.f3068a, 1);
        versionedParcel.m31277a(remoteActionCompat.f3069b, 2);
        versionedParcel.m31277a(remoteActionCompat.f3070c, 3);
        versionedParcel.m31286a(remoteActionCompat.f3071d, 4);
        versionedParcel.m31265a(remoteActionCompat.f3072e, 5);
        versionedParcel.m31265a(remoteActionCompat.f3073f, 6);
    }
}
