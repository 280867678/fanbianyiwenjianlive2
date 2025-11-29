package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel versionedParcel) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f4757d = (AudioAttributesImpl) versionedParcel.m36321a((VersionedParcel) audioAttributesCompat.f4757d, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel versionedParcel) {
        versionedParcel.mo36297a(false, false);
        versionedParcel.m36309b(audioAttributesCompat.f4757d, 1);
    }
}
