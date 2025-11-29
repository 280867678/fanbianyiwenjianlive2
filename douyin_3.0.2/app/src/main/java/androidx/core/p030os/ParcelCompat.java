package androidx.core.p030os;

import android.os.Parcel;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.k */
/* loaded from: classes.dex */
public final class ParcelCompat {
    /* renamed from: a */
    public static boolean m35489a(@NonNull Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: a */
    public static void m35488a(@NonNull Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    private ParcelCompat() {
    }
}
