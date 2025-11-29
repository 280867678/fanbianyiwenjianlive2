package androidx.media;

import androidx.versionedparcelable.AbstractC0819b;

/* renamed from: androidx.media.AudioAttributesImplBaseParcelizer */
/* loaded from: classes.dex */
public class C0656xd44bbda5 {
    public static AudioAttributesImplBase read(AbstractC0819b abstractC0819b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f3369a = abstractC0819b.m23921p(audioAttributesImplBase.f3369a, 1);
        audioAttributesImplBase.f3370b = abstractC0819b.m23921p(audioAttributesImplBase.f3370b, 2);
        audioAttributesImplBase.f3371c = abstractC0819b.m23921p(audioAttributesImplBase.f3371c, 3);
        audioAttributesImplBase.f3372d = abstractC0819b.m23921p(audioAttributesImplBase.f3372d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC0819b abstractC0819b) {
        abstractC0819b.m23916x(false, false);
        abstractC0819b.m23936F(audioAttributesImplBase.f3369a, 1);
        abstractC0819b.m23936F(audioAttributesImplBase.f3370b, 2);
        abstractC0819b.m23936F(audioAttributesImplBase.f3371c, 3);
        abstractC0819b.m23936F(audioAttributesImplBase.f3372d, 4);
    }
}
