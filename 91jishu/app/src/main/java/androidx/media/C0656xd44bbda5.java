package androidx.media;

import androidx.versionedparcelable.AbstractC0812b;

/* renamed from: androidx.media.AudioAttributesImplBaseParcelizer */
/* loaded from: classes.dex */
public class C0656xd44bbda5 {
    public static AudioAttributesImplBase read(AbstractC0812b abstractC0812b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3369a = abstractC0812b.m22918p(audioAttributesImplBase.f3369a, 1);
        audioAttributesImplBase.f3370b = abstractC0812b.m22918p(audioAttributesImplBase.f3370b, 2);
        audioAttributesImplBase.f3371c = abstractC0812b.m22918p(audioAttributesImplBase.f3371c, 3);
        audioAttributesImplBase.f3372d = abstractC0812b.m22918p(audioAttributesImplBase.f3372d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC0812b abstractC0812b) {
        abstractC0812b.m22913x(false, false);
        abstractC0812b.m22933F(audioAttributesImplBase.f3369a, 1);
        abstractC0812b.m22933F(audioAttributesImplBase.f3370b, 2);
        abstractC0812b.m22933F(audioAttributesImplBase.f3371c, 3);
        abstractC0812b.m22933F(audioAttributesImplBase.f3372d, 4);
    }
}
