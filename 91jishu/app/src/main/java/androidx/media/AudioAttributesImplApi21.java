package androidx.media;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImpl;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f3366a;

    /* renamed from: b */
    public int f3367b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.media.AudioAttributesImplApi21$a */
    /* loaded from: classes.dex */
    public static class C0651a implements AudioAttributesImpl.AbstractC0650a {

        /* renamed from: a */
        final AudioAttributes.Builder f3368a = new AudioAttributes.Builder();

        @Override // androidx.media.AudioAttributesImpl.AbstractC0650a
        /* renamed from: a */
        public AudioAttributesImpl mo23899a() {
            return new AudioAttributesImplApi21(this.f3368a.build());
        }

        @Override // androidx.media.AudioAttributesImpl.AbstractC0650a
        /* renamed from: c */
        public C0651a mo23898b(int i) {
            this.f3368a.setLegacyStreamType(i);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f3367b = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.f3367b = -1;
        this.f3366a = audioAttributes;
        this.f3367b = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f3366a.equals(((AudioAttributesImplApi21) obj).f3366a);
    }

    public int hashCode() {
        return this.f3366a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f3366a;
    }
}
