package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC0819b;

/* renamed from: androidx.media.AudioAttributesImplApi26Parcelizer */
/* loaded from: classes.dex */
public class C0654x2dbd3878 {
    public static AudioAttributesImplApi26 read(AbstractC0819b abstractC0819b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f3366a = (AudioAttributes) abstractC0819b.m23920r(audioAttributesImplApi26.f3366a, 1);
        audioAttributesImplApi26.f3367b = abstractC0819b.m23921p(audioAttributesImplApi26.f3367b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC0819b abstractC0819b) {
        abstractC0819b.m23916x(false, false);
        abstractC0819b.m23935H(audioAttributesImplApi26.f3366a, 1);
        abstractC0819b.m23936F(audioAttributesImplApi26.f3367b, 2);
    }
}
