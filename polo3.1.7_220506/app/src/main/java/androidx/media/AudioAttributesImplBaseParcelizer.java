package androidx.media;

import android.support.annotation.RestrictTo;
import android.support.p001v4.media.AudioAttributesImplBase;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.mUsage = versionedParcel.m21577a(audioAttributesImplBase.mUsage, 1);
        audioAttributesImplBase.mContentType = versionedParcel.m21577a(audioAttributesImplBase.mContentType, 2);
        audioAttributesImplBase.mFlags = versionedParcel.m21577a(audioAttributesImplBase.mFlags, 3);
        audioAttributesImplBase.mLegacyStream = versionedParcel.m21577a(audioAttributesImplBase.mLegacyStream, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.m21569a(false, false);
        versionedParcel.m21567b(audioAttributesImplBase.mUsage, 1);
        versionedParcel.m21567b(audioAttributesImplBase.mContentType, 2);
        versionedParcel.m21567b(audioAttributesImplBase.mFlags, 3);
        versionedParcel.m21567b(audioAttributesImplBase.mLegacyStream, 4);
    }
}
