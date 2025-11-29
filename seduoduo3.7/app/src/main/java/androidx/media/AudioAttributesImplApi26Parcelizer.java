package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f4759a = (AudioAttributes) versionedParcel.m36323a((VersionedParcel) audioAttributesImplApi26.f4759a, 1);
        audioAttributesImplApi26.f4760b = versionedParcel.m36324a(audioAttributesImplApi26.f4760b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel versionedParcel) {
        versionedParcel.mo36297a(false, false);
        versionedParcel.m36311b(audioAttributesImplApi26.f4759a, 1);
        versionedParcel.m36312b(audioAttributesImplApi26.f4760b, 2);
    }
}
