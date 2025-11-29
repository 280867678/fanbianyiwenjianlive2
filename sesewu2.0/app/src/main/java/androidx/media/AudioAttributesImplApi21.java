package androidx.media;

import android.media.AudioAttributes;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f968a;

    /* renamed from: b */
    public int f969b = -1;

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f968a.equals(((AudioAttributesImplApi21) obj).f968a);
    }

    public int hashCode() {
        return this.f968a.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AudioAttributesCompat: audioattributes=");
        T.append(this.f968a);
        return T.toString();
    }
}
