package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC0795b;

/* renamed from: androidx.media.AudioAttributesImplApi21Parcelizer */
/* loaded from: classes.dex */
public class C7848x4545bab3 {
    public static AudioAttributesImplApi21 read(AbstractC0795b abstractC0795b) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f3365a = (AudioAttributes) abstractC0795b.mo4807r(audioAttributesImplApi21.f3365a, 1);
        audioAttributesImplApi21.f3366b = abstractC0795b.mo4805p(audioAttributesImplApi21.f3366b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC0795b abstractC0795b) {
        abstractC0795b.mo4813x(false, false);
        abstractC0795b.mo4787H(audioAttributesImplApi21.f3365a, 1);
        abstractC0795b.mo4785F(audioAttributesImplApi21.f3366b, 2);
    }
}
