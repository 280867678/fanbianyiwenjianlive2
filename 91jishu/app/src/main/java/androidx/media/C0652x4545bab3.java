package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC0812b;

/* renamed from: androidx.media.AudioAttributesImplApi21Parcelizer */
/* loaded from: classes.dex */
public class C0652x4545bab3 {
    public static AudioAttributesImplApi21 read(AbstractC0812b abstractC0812b) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f3366a = (AudioAttributes) abstractC0812b.m22917r(audioAttributesImplApi21.f3366a, 1);
        audioAttributesImplApi21.f3367b = abstractC0812b.m22918p(audioAttributesImplApi21.f3367b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC0812b abstractC0812b) {
        abstractC0812b.m22913x(false, false);
        abstractC0812b.m22932H(audioAttributesImplApi21.f3366a, 1);
        abstractC0812b.m22933F(audioAttributesImplApi21.f3367b, 2);
    }
}
