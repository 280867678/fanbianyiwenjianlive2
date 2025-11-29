package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;
import tencent.p521q1.VersionedParcel;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        Object obj = remoteActionCompat.f837a;
        if (aVar.mo4794i(1)) {
            obj = aVar.m4801o();
        }
        remoteActionCompat.f837a = (IconCompat) obj;
        CharSequence charSequence = remoteActionCompat.f838b;
        if (aVar.mo4794i(2)) {
            charSequence = aVar.mo4795h();
        }
        remoteActionCompat.f838b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f839c;
        if (aVar.mo4794i(3)) {
            charSequence2 = aVar.mo4795h();
        }
        remoteActionCompat.f839c = charSequence2;
        remoteActionCompat.f840d = (PendingIntent) aVar.m4802m(remoteActionCompat.f840d, 4);
        boolean z = remoteActionCompat.f841e;
        if (aVar.mo4794i(5)) {
            z = aVar.mo4797f();
        }
        remoteActionCompat.f841e = z;
        boolean z2 = remoteActionCompat.f842f;
        if (aVar.mo4794i(6)) {
            z2 = aVar.mo4797f();
        }
        remoteActionCompat.f842f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel aVar) {
        Objects.requireNonNull(aVar);
        IconCompat iconCompat = remoteActionCompat.f837a;
        aVar.mo4790p(1);
        aVar.m4800w(iconCompat);
        CharSequence charSequence = remoteActionCompat.f838b;
        aVar.mo4790p(2);
        aVar.mo4787s(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f839c;
        aVar.mo4790p(3);
        aVar.mo4787s(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f840d;
        aVar.mo4790p(4);
        aVar.mo4785u(pendingIntent);
        boolean z = remoteActionCompat.f841e;
        aVar.mo4790p(5);
        aVar.mo4789q(z);
        boolean z2 = remoteActionCompat.f842f;
        aVar.mo4790p(6);
        aVar.mo4789q(z2);
    }
}
