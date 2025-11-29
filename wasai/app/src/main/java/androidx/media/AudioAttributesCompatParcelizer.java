package androidx.media;

import android.support.p025v4.media.AudioAttributesCompat;
import android.support.p025v4.media.AudioAttributesImpl;
import androidx.versionedparcelable.VersionedParcel;
import androidx.versionedparcelable.VersionedParcelable;

/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.mImpl = (AudioAttributesImpl) aVar.m21672b((VersionedParcel) audioAttributesCompat.mImpl, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel aVar) {
        aVar.m21677a(false, false);
        aVar.m21682a((VersionedParcelable) audioAttributesCompat.mImpl, 1);
    }
}
