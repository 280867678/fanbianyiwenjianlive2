package androidx.media;

import java.util.Objects;
import tencent.p521q1.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f970a = aVar.m4803k(audioAttributesImplBase.f970a, 1);
        audioAttributesImplBase.f971b = aVar.m4803k(audioAttributesImplBase.f971b, 2);
        audioAttributesImplBase.f972c = aVar.m4803k(audioAttributesImplBase.f972c, 3);
        audioAttributesImplBase.f973d = aVar.m4803k(audioAttributesImplBase.f973d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel aVar) {
        Objects.requireNonNull(aVar);
        int i = audioAttributesImplBase.f970a;
        aVar.mo4790p(1);
        aVar.mo4786t(i);
        int i2 = audioAttributesImplBase.f971b;
        aVar.mo4790p(2);
        aVar.mo4786t(i2);
        int i3 = audioAttributesImplBase.f972c;
        aVar.mo4790p(3);
        aVar.mo4786t(i3);
        int i4 = audioAttributesImplBase.f973d;
        aVar.mo4790p(4);
        aVar.mo4786t(i4);
    }
}
