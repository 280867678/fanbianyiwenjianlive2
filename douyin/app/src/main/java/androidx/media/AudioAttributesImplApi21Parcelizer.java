package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static b read(VersionedParcel versionedParcel) {
        b bVar = new b();
        bVar.f1478a = (AudioAttributes) versionedParcel.a((VersionedParcel) bVar.f1478a, 1);
        bVar.f1479b = versionedParcel.a(bVar.f1479b, 2);
        return bVar;
    }

    public static void write(b bVar, VersionedParcel versionedParcel) {
        versionedParcel.a(false, false);
        versionedParcel.b(bVar.f1478a, 1);
        versionedParcel.b(bVar.f1479b, 2);
    }
}
