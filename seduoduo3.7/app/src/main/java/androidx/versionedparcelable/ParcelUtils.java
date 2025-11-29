package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ParcelUtils {
    /* renamed from: a */
    public static Parcelable m36325a(VersionedParcelable versionedParcelable) {
        return new ParcelImpl(versionedParcelable);
    }

    /* renamed from: a */
    public static <T extends VersionedParcelable> T m36326a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).m36329a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    /* renamed from: a */
    public static void m36327a(@NonNull Bundle bundle, @NonNull String str, @Nullable VersionedParcelable versionedParcelable) {
        if (versionedParcelable != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("a", m36325a(versionedParcelable));
            bundle.putParcelable(str, bundle2);
        }
    }

    @Nullable
    /* renamed from: a */
    public static <T extends VersionedParcelable> T m36328a(@NonNull Bundle bundle, @NonNull String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(ParcelUtils.class.getClassLoader());
            return (T) m36326a(bundle2.getParcelable("a"));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
