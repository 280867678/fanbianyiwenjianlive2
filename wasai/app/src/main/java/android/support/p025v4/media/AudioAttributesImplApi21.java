package android.support.p025v4.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(21)
/* renamed from: android.support.v4.media.b */
/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    AudioAttributes f2318a;

    /* renamed from: b */
    int f2319b = -1;

    public int hashCode() {
        return this.f2318a.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f2318a.equals(((AudioAttributesImplApi21) obj).f2318a);
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f2318a;
    }
}
