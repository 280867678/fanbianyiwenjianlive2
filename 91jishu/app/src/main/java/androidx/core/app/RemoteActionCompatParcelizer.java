package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.AbstractC0812b;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0812b abstractC0812b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2678a = (IconCompat) abstractC0812b.m22914v(remoteActionCompat.f2678a, 1);
        remoteActionCompat.f2679b = abstractC0812b.m22920l(remoteActionCompat.f2679b, 2);
        remoteActionCompat.f2680c = abstractC0812b.m22920l(remoteActionCompat.f2680c, 3);
        remoteActionCompat.f2681d = (PendingIntent) abstractC0812b.m22917r(remoteActionCompat.f2681d, 4);
        remoteActionCompat.f2682e = abstractC0812b.m22922h(remoteActionCompat.f2682e, 5);
        remoteActionCompat.f2683f = abstractC0812b.m22922h(remoteActionCompat.f2683f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0812b abstractC0812b) {
        abstractC0812b.m22913x(false, false);
        abstractC0812b.m22928M(remoteActionCompat.f2678a, 1);
        abstractC0812b.m22934D(remoteActionCompat.f2679b, 2);
        abstractC0812b.m22934D(remoteActionCompat.f2680c, 3);
        abstractC0812b.m22932H(remoteActionCompat.f2681d, 4);
        abstractC0812b.m22912z(remoteActionCompat.f2682e, 5);
        abstractC0812b.m22912z(remoteActionCompat.f2683f, 6);
    }
}
