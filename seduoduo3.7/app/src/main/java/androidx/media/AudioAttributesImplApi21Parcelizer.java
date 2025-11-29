package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f4759a = (AudioAttributes) versionedParcel.m36323a((VersionedParcel) audioAttributesImplApi21.f4759a, 1);
        audioAttributesImplApi21.f4760b = versionedParcel.m36324a(audioAttributesImplApi21.f4760b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel versionedParcel) {
        versionedParcel.mo36297a(false, false);
        versionedParcel.m36311b(audioAttributesImplApi21.f4759a, 1);
        versionedParcel.m36312b(audioAttributesImplApi21.f4760b, 2);
    }
}
