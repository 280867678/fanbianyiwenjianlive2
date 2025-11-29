package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4762a = versionedParcel.m36324a(audioAttributesImplBase.f4762a, 1);
        audioAttributesImplBase.f4763b = versionedParcel.m36324a(audioAttributesImplBase.f4763b, 2);
        audioAttributesImplBase.f4764c = versionedParcel.m36324a(audioAttributesImplBase.f4764c, 3);
        audioAttributesImplBase.f4765d = versionedParcel.m36324a(audioAttributesImplBase.f4765d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.mo36297a(false, false);
        versionedParcel.m36312b(audioAttributesImplBase.f4762a, 1);
        versionedParcel.m36312b(audioAttributesImplBase.f4763b, 2);
        versionedParcel.m36312b(audioAttributesImplBase.f4764c, 3);
        versionedParcel.m36312b(audioAttributesImplBase.f4765d, 4);
    }
}
