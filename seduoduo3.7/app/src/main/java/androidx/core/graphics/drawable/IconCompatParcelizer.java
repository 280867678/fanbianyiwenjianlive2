package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3301b = versionedParcel.m36324a(iconCompat.f3301b, 1);
        iconCompat.f3303d = versionedParcel.m36313a(iconCompat.f3303d, 2);
        iconCompat.f3304e = versionedParcel.m36323a((VersionedParcel) iconCompat.f3304e, 3);
        iconCompat.f3305f = versionedParcel.m36324a(iconCompat.f3305f, 4);
        iconCompat.f3306g = versionedParcel.m36324a(iconCompat.f3306g, 5);
        iconCompat.f3307h = (ColorStateList) versionedParcel.m36323a((VersionedParcel) iconCompat.f3307h, 6);
        iconCompat.f3309j = versionedParcel.m36316a(iconCompat.f3309j, 7);
        iconCompat.f3310k = versionedParcel.m36316a(iconCompat.f3310k, 8);
        iconCompat.m39932g();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo36297a(true, true);
        iconCompat.m39945a(versionedParcel.mo36292c());
        int i = iconCompat.f3301b;
        if (-1 != i) {
            versionedParcel.m36312b(i, 1);
        }
        byte[] bArr = iconCompat.f3303d;
        if (bArr != null) {
            versionedParcel.m36304b(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f3304e;
        if (parcelable != null) {
            versionedParcel.m36311b(parcelable, 3);
        }
        int i2 = iconCompat.f3305f;
        if (i2 != 0) {
            versionedParcel.m36312b(i2, 4);
        }
        int i3 = iconCompat.f3306g;
        if (i3 != 0) {
            versionedParcel.m36312b(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f3307h;
        if (colorStateList != null) {
            versionedParcel.m36311b(colorStateList, 6);
        }
        String str = iconCompat.f3309j;
        if (str != null) {
            versionedParcel.m36306b(str, 7);
        }
        String str2 = iconCompat.f3310k;
        if (str2 != null) {
            versionedParcel.m36306b(str2, 8);
        }
    }
}
