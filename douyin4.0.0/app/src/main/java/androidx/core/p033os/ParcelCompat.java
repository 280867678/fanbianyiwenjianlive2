package androidx.core.p033os;

import android.os.Parcel;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.k */
/* loaded from: classes.dex */
public final class ParcelCompat {
    /* renamed from: a */
    public static boolean m39261a(@NonNull Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: a */
    public static void m39260a(@NonNull Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    private ParcelCompat() {
    }
}
