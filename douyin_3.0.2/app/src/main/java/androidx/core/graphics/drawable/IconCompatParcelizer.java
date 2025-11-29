package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3403b = versionedParcel.m31246b(iconCompat.f3403b, 1);
        iconCompat.f3405d = versionedParcel.m31225b(iconCompat.f3405d, 2);
        iconCompat.f3406e = versionedParcel.m31241b((VersionedParcel) iconCompat.f3406e, 3);
        iconCompat.f3407f = versionedParcel.m31246b(iconCompat.f3407f, 4);
        iconCompat.f3408g = versionedParcel.m31246b(iconCompat.f3408g, 5);
        iconCompat.f3409h = (ColorStateList) versionedParcel.m31241b((VersionedParcel) iconCompat.f3409h, 6);
        iconCompat.f3411k = versionedParcel.m31231b(iconCompat.f3411k, 7);
        iconCompat.mo31299h();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo31185a(true, true);
        iconCompat.mo31300a(versionedParcel.mo31199a());
        if (-1 != iconCompat.f3403b) {
            versionedParcel.m31292a(iconCompat.f3403b, 1);
        }
        if (iconCompat.f3405d != null) {
            versionedParcel.m31264a(iconCompat.f3405d, 2);
        }
        if (iconCompat.f3406e != null) {
            versionedParcel.m31286a(iconCompat.f3406e, 3);
        }
        if (iconCompat.f3407f != 0) {
            versionedParcel.m31292a(iconCompat.f3407f, 4);
        }
        if (iconCompat.f3408g != 0) {
            versionedParcel.m31292a(iconCompat.f3408g, 5);
        }
        if (iconCompat.f3409h != null) {
            versionedParcel.m31286a(iconCompat.f3409h, 6);
        }
        if (iconCompat.f3411k != null) {
            versionedParcel.m31273a(iconCompat.f3411k, 7);
        }
    }
}
