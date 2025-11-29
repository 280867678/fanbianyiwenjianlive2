package androidx.media;

import androidx.versionedparcelable.AbstractC0819b;

/* renamed from: androidx.media.AudioAttributesCompatParcelizer */
/* loaded from: classes.dex */
public class C0649xa6184a16 {
    public static AudioAttributesCompat read(AbstractC0819b abstractC0819b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f3364d = (AudioAttributesImpl) abstractC0819b.m23917v(audioAttributesCompat.f3364d, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC0819b abstractC0819b) {
        abstractC0819b.m23916x(false, false);
        abstractC0819b.m23931M(audioAttributesCompat.f3364d, 1);
    }
}
