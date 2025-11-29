package androidx.media;

import android.media.AudioAttributes;
import java.util.Objects;
import tencent.p521q1.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel aVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f968a = (AudioAttributes) aVar.m4802m(audioAttributesImplApi26.f968a, 1);
        audioAttributesImplApi26.f969b = aVar.m4803k(audioAttributesImplApi26.f969b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel aVar) {
        Objects.requireNonNull(aVar);
        AudioAttributes audioAttributes = audioAttributesImplApi26.f968a;
        aVar.mo4790p(1);
        aVar.mo4785u(audioAttributes);
        int i = audioAttributesImplApi26.f969b;
        aVar.mo4790p(2);
        aVar.mo4786t(i);
    }
}
