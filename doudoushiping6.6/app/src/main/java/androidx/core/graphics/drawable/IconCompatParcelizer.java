package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.support.annotation.RestrictTo;
import android.support.p019v4.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* loaded from: classes2.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.mType = versionedParcel.m70473b(iconCompat.mType, 1);
        iconCompat.mData = versionedParcel.m70457b(iconCompat.mData, 2);
        iconCompat.mParcelable = versionedParcel.m70468b((VersionedParcel) iconCompat.mParcelable, 3);
        iconCompat.mInt1 = versionedParcel.m70473b(iconCompat.mInt1, 4);
        iconCompat.mInt2 = versionedParcel.m70473b(iconCompat.mInt2, 5);
        iconCompat.mTintList = (ColorStateList) versionedParcel.m70468b((VersionedParcel) iconCompat.mTintList, 6);
        iconCompat.mTintModeStr = versionedParcel.m70461b(iconCompat.mTintModeStr, 7);
        iconCompat.onPostParceling();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo70419a(true, true);
        iconCompat.onPreParceling(versionedParcel.mo70432a());
        versionedParcel.m70517a(iconCompat.mType, 1);
        versionedParcel.m70491a(iconCompat.mData, 2);
        versionedParcel.m70510a(iconCompat.mParcelable, 3);
        versionedParcel.m70517a(iconCompat.mInt1, 4);
        versionedParcel.m70517a(iconCompat.mInt2, 5);
        versionedParcel.m70510a(iconCompat.mTintList, 6);
        versionedParcel.m70498a(iconCompat.mTintModeStr, 7);
    }
}
