package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC0812b;

/* renamed from: androidx.media.AudioAttributesImplApi26Parcelizer */
/* loaded from: classes.dex */
public class C0654x2dbd3878 {
    public static AudioAttributesImplApi26 read(AbstractC0812b abstractC0812b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f3366a = (AudioAttributes) abstractC0812b.m22917r(audioAttributesImplApi26.f3366a, 1);
        audioAttributesImplApi26.f3367b = abstractC0812b.m22918p(audioAttributesImplApi26.f3367b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC0812b abstractC0812b) {
        abstractC0812b.m22913x(false, false);
        abstractC0812b.m22932H(audioAttributesImplApi26.f3366a, 1);
        abstractC0812b.m22933F(audioAttributesImplApi26.f3367b, 2);
    }
}
