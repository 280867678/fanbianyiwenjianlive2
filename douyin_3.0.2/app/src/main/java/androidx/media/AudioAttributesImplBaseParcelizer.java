package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase cVar = new AudioAttributesImplBase();
        cVar.f5854a = versionedParcel.m31246b(cVar.f5854a, 1);
        cVar.f5855b = versionedParcel.m31246b(cVar.f5855b, 2);
        cVar.f5856c = versionedParcel.m31246b(cVar.f5856c, 3);
        cVar.f5857d = versionedParcel.m31246b(cVar.f5857d, 4);
        return cVar;
    }

    public static void write(AudioAttributesImplBase cVar, VersionedParcel versionedParcel) {
        versionedParcel.mo31185a(false, false);
        versionedParcel.m31292a(cVar.f5854a, 1);
        versionedParcel.m31292a(cVar.f5855b, 2);
        versionedParcel.m31292a(cVar.f5856c, 3);
        versionedParcel.m31292a(cVar.f5857d, 4);
    }
}
