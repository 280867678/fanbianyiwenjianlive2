package androidx.core.app;

import a.v.a;
import a.v.c;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVar = remoteActionCompat.f1712a;
        if (aVar.i(1)) {
            cVar = aVar.o();
        }
        remoteActionCompat.f1712a = (IconCompat) cVar;
        CharSequence charSequence = remoteActionCompat.f1713b;
        if (aVar.i(2)) {
            charSequence = aVar.h();
        }
        remoteActionCompat.f1713b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1714c;
        if (aVar.i(3)) {
            charSequence2 = aVar.h();
        }
        remoteActionCompat.f1714c = charSequence2;
        remoteActionCompat.f1715d = (PendingIntent) aVar.m(remoteActionCompat.f1715d, 4);
        boolean z = remoteActionCompat.f1716e;
        if (aVar.i(5)) {
            z = aVar.f();
        }
        remoteActionCompat.f1716e = z;
        boolean z2 = remoteActionCompat.f1717f;
        if (aVar.i(6)) {
            z2 = aVar.f();
        }
        remoteActionCompat.f1717f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f1712a;
        aVar.p(1);
        aVar.w(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1713b;
        aVar.p(2);
        aVar.s(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f1714c;
        aVar.p(3);
        aVar.s(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f1715d;
        aVar.p(4);
        aVar.u(pendingIntent);
        boolean z = remoteActionCompat.f1716e;
        aVar.p(5);
        aVar.q(z);
        boolean z2 = remoteActionCompat.f1717f;
        aVar.p(6);
        aVar.q(z2);
    }
}
