package androidx.core.os;

import android.os.Parcel;
import androidx.annotation.NonNull;

/* compiled from: ParcelCompat.java */
/* loaded from: classes.dex */
public final class k {
    private k() {
    }

    public static boolean a(@NonNull Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static void a(@NonNull Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }
}
