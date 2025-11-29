package androidx.media;

import java.util.Objects;
import tencent.p521q1.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Object obj = audioAttributesCompat.f967a;
        if (aVar.mo4794i(1)) {
            obj = aVar.m4801o();
        }
        audioAttributesCompat.f967a = (AudioAttributesImpl) obj;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f967a;
        aVar.mo4790p(1);
        aVar.m4800w(audioAttributesImpl);
    }
}
