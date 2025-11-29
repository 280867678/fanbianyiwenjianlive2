package androidx.media;

import androidx.versionedparcelable.AbstractC0795b;

/* renamed from: androidx.media.AudioAttributesCompatParcelizer */
/* loaded from: classes.dex */
public class C7847xa6184a16 {
    public static AudioAttributesCompat read(AbstractC0795b abstractC0795b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f3363d = (AudioAttributesImpl) abstractC0795b.mo4811v(audioAttributesCompat.f3363d, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC0795b abstractC0795b) {
        abstractC0795b.mo4813x(false, false);
        abstractC0795b.mo4792M(audioAttributesCompat.f3363d, 1);
    }
}
