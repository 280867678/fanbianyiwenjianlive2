package androidx.media;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImpl;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f3365a;

    /* renamed from: b */
    public int f3366b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.media.AudioAttributesImplApi21$a */
    /* loaded from: classes.dex */
    public static class C0637a implements AudioAttributesImpl.AbstractC0636a {

        /* renamed from: a */
        final AudioAttributes.Builder f3367a = new AudioAttributes.Builder();

        @Override // androidx.media.AudioAttributesImpl.AbstractC0636a
        /* renamed from: a */
        public AudioAttributesImpl mo3628a() {
            return new AudioAttributesImplApi21(this.f3367a.build());
        }

        @Override // androidx.media.AudioAttributesImpl.AbstractC0636a
        /* renamed from: c */
        public C0637a mo3629b(int i) {
            this.f3367a.setLegacyStreamType(i);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f3366b = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.f3366b = -1;
        this.f3365a = audioAttributes;
        this.f3366b = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f3365a.equals(((AudioAttributesImplApi21) obj).f3365a);
    }

    public int hashCode() {
        return this.f3365a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f3365a;
    }
}
