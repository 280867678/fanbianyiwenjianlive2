package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.support.annotation.RestrictTo;
import android.support.p001v4.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.mType = versionedParcel.m21577a(iconCompat.mType, 1);
        iconCompat.mData = versionedParcel.m21568a(iconCompat.mData, 2);
        iconCompat.mParcelable = versionedParcel.m21576a((VersionedParcel) iconCompat.mParcelable, 3);
        iconCompat.mInt1 = versionedParcel.m21577a(iconCompat.mInt1, 4);
        iconCompat.mInt2 = versionedParcel.m21577a(iconCompat.mInt2, 5);
        iconCompat.mTintList = (ColorStateList) versionedParcel.m21576a((VersionedParcel) iconCompat.mTintList, 6);
        iconCompat.mTintModeStr = versionedParcel.m21571a(iconCompat.mTintModeStr, 7);
        iconCompat.onPostParceling();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.m21569a(true, true);
        iconCompat.onPreParceling(versionedParcel.m21561c());
        versionedParcel.m21567b(iconCompat.mType, 1);
        versionedParcel.m21562b(iconCompat.mData, 2);
        versionedParcel.m21566b(iconCompat.mParcelable, 3);
        versionedParcel.m21567b(iconCompat.mInt1, 4);
        versionedParcel.m21567b(iconCompat.mInt2, 5);
        versionedParcel.m21566b(iconCompat.mTintList, 6);
        versionedParcel.m21563b(iconCompat.mTintModeStr, 7);
    }
}
