package androidx.media;

import android.support.annotation.RestrictTo;
import android.support.p001v4.media.AudioAttributesCompat;
import android.support.p001v4.media.AudioAttributesImpl;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel versionedParcel) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.mImpl = (AudioAttributesImpl) versionedParcel.m21574a((VersionedParcel) audioAttributesCompat.mImpl, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel versionedParcel) {
        versionedParcel.m21569a(false, false);
        versionedParcel.m21564b(audioAttributesCompat.mImpl, 1);
    }
}
