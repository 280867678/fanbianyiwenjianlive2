package androidx.media;

import android.media.AudioAttributes;
import java.util.Objects;
import tencent.p521q1.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f968a = (AudioAttributes) aVar.m4802m(audioAttributesImplApi21.f968a, 1);
        audioAttributesImplApi21.f969b = aVar.m4803k(audioAttributesImplApi21.f969b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributes audioAttributes = audioAttributesImplApi21.f968a;
        aVar.mo4790p(1);
        aVar.mo4785u(audioAttributes);
        int i = audioAttributesImplApi21.f969b;
        aVar.mo4790p(2);
        aVar.mo4786t(i);
    }
}
