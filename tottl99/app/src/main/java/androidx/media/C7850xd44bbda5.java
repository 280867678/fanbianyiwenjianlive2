package androidx.media;

import androidx.versionedparcelable.AbstractC0795b;

/* renamed from: androidx.media.AudioAttributesImplBaseParcelizer */
/* loaded from: classes.dex */
public class C7850xd44bbda5 {
    public static AudioAttributesImplBase read(AbstractC0795b abstractC0795b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3368a = abstractC0795b.mo4805p(audioAttributesImplBase.f3368a, 1);
        audioAttributesImplBase.f3369b = abstractC0795b.mo4805p(audioAttributesImplBase.f3369b, 2);
        audioAttributesImplBase.f3370c = abstractC0795b.mo4805p(audioAttributesImplBase.f3370c, 3);
        audioAttributesImplBase.f3371d = abstractC0795b.mo4805p(audioAttributesImplBase.f3371d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC0795b abstractC0795b) {
        abstractC0795b.mo4813x(false, false);
        abstractC0795b.mo4785F(audioAttributesImplBase.f3368a, 1);
        abstractC0795b.mo4785F(audioAttributesImplBase.f3369b, 2);
        abstractC0795b.mo4785F(audioAttributesImplBase.f3370c, 3);
        abstractC0795b.mo4785F(audioAttributesImplBase.f3371d, 4);
    }
}
