package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 bVar = new AudioAttributesImplApi21();
        bVar.f5852a = (AudioAttributes) versionedParcel.m31241b((VersionedParcel) bVar.f5852a, 1);
        bVar.f5853b = versionedParcel.m31246b(bVar.f5853b, 2);
        return bVar;
    }

    public static void write(AudioAttributesImplApi21 bVar, VersionedParcel versionedParcel) {
        versionedParcel.mo31185a(false, false);
        versionedParcel.m31286a(bVar.f5852a, 1);
        versionedParcel.m31292a(bVar.f5853b, 2);
    }
}
