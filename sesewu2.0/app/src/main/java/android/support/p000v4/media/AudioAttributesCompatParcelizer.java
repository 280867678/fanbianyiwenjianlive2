package android.support.p000v4.media;

import androidx.media.AudioAttributesCompat;
import tencent.p521q1.VersionedParcel;

/* renamed from: android.support.v4.media.AudioAttributesCompatParcelizer */
/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel aVar) {
        return androidx.media.AudioAttributesCompatParcelizer.read(aVar);
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel aVar) {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat, aVar);
    }
}
