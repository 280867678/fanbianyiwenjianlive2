package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f4764h = versionedParcel.m35232b(iconCompat.f4764h, 1);
        iconCompat.f4766j = versionedParcel.m35211b(iconCompat.f4766j, 2);
        iconCompat.f4767k = versionedParcel.m35227b((VersionedParcel) iconCompat.f4767k, 3);
        iconCompat.f4768l = versionedParcel.m35232b(iconCompat.f4768l, 4);
        iconCompat.f4769m = versionedParcel.m35232b(iconCompat.f4769m, 5);
        iconCompat.f4770n = (ColorStateList) versionedParcel.m35227b((VersionedParcel) iconCompat.f4770n, 6);
        iconCompat.f4772q = versionedParcel.m35217b(iconCompat.f4772q, 7);
        iconCompat.mo35285h();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo35171a(true, true);
        iconCompat.mo35286a(versionedParcel.mo35185a());
        if (-1 != iconCompat.f4764h) {
            versionedParcel.m35278a(iconCompat.f4764h, 1);
        }
        if (iconCompat.f4766j != null) {
            versionedParcel.m35250a(iconCompat.f4766j, 2);
        }
        if (iconCompat.f4767k != null) {
            versionedParcel.m35272a(iconCompat.f4767k, 3);
        }
        if (iconCompat.f4768l != 0) {
            versionedParcel.m35278a(iconCompat.f4768l, 4);
        }
        if (iconCompat.f4769m != 0) {
            versionedParcel.m35278a(iconCompat.f4769m, 5);
        }
        if (iconCompat.f4770n != null) {
            versionedParcel.m35272a(iconCompat.f4770n, 6);
        }
        if (iconCompat.f4772q != null) {
            versionedParcel.m35259a(iconCompat.f4772q, 7);
        }
    }
}
