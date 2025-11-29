package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC0795b;

/* renamed from: androidx.media.AudioAttributesImplApi26Parcelizer */
/* loaded from: classes.dex */
public class C7849x2dbd3878 {
    public static AudioAttributesImplApi26 read(AbstractC0795b abstractC0795b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f3365a = (AudioAttributes) abstractC0795b.mo4807r(audioAttributesImplApi26.f3365a, 1);
        audioAttributesImplApi26.f3366b = abstractC0795b.mo4805p(audioAttributesImplApi26.f3366b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC0795b abstractC0795b) {
        abstractC0795b.mo4813x(false, false);
        abstractC0795b.mo4787H(audioAttributesImplApi26.f3365a, 1);
        abstractC0795b.mo4785F(audioAttributesImplApi26.f3366b, 2);
    }
}
