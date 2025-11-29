package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 bVar = new AudioAttributesImplApi21();
        bVar.f7295a = (AudioAttributes) versionedParcel.m35227b((VersionedParcel) bVar.f7295a, 1);
        bVar.f7296b = versionedParcel.m35232b(bVar.f7296b, 2);
        return bVar;
    }

    public static void write(AudioAttributesImplApi21 bVar, VersionedParcel versionedParcel) {
        versionedParcel.mo35171a(false, false);
        versionedParcel.m35272a(bVar.f7295a, 1);
        versionedParcel.m35278a(bVar.f7296b, 2);
    }
}
