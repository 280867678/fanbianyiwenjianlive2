package androidx.media;

import androidx.versionedparcelable.AbstractC0812b;

/* renamed from: androidx.media.AudioAttributesCompatParcelizer */
/* loaded from: classes.dex */
public class C0649xa6184a16 {
    public static AudioAttributesCompat read(AbstractC0812b abstractC0812b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f3364d = (AudioAttributesImpl) abstractC0812b.m22914v(audioAttributesCompat.f3364d, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC0812b abstractC0812b) {
        abstractC0812b.m22913x(false, false);
        abstractC0812b.m22928M(audioAttributesCompat.f3364d, 1);
    }
}
