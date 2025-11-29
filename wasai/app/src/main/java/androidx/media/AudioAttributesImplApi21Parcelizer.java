package androidx.media;

import android.media.AudioAttributes;
import android.support.p025v4.media.AudioAttributesImplApi21;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel aVar) {
        AudioAttributesImplApi21 bVar = new AudioAttributesImplApi21();
        bVar.mAudioAttributes = (AudioAttributes) aVar.m21674b((VersionedParcel) bVar.mAudioAttributes, 1);
        bVar.mLegacyStreamType = aVar.m21675b(bVar.mLegacyStreamType, 2);
        return bVar;
    }

    public static void write(AudioAttributesImplApi21 bVar, VersionedParcel aVar) {
        aVar.m21677a(false, false);
        aVar.m21684a(bVar.mAudioAttributes, 1);
        aVar.m21685a(bVar.mLegacyStreamType, 2);
    }
}
