package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.NonNull;
import androidx.media.AudioAttributesImpl;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f4759a;

    /* renamed from: b */
    public int f4760b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Builder implements AudioAttributesImpl.Builder {

        /* renamed from: a */
        public final AudioAttributes.Builder f4761a = new AudioAttributes.Builder();

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi21(this.f4761a.build());
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        /* renamed from: a */
        public Builder mo38084a(int i) {
            if (i == 16) {
                i = 12;
            }
            this.f4761a.setUsage(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        /* renamed from: b */
        public Builder mo38083b(int i) {
            this.f4761a.setLegacyStreamType(i);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f4760b = -1;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: a */
    public int mo38089a() {
        int i = this.f4760b;
        return i != -1 ? i : AudioAttributesCompat.m38095a(false, m38091b(), m38090c());
    }

    /* renamed from: b */
    public int m38091b() {
        return this.f4759a.getFlags();
    }

    /* renamed from: c */
    public int m38090c() {
        return this.f4759a.getUsage();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f4759a.equals(((AudioAttributesImplApi21) obj).f4759a);
    }

    public int hashCode() {
        return this.f4759a.hashCode();
    }

    @NonNull
    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f4759a;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.f4760b = -1;
        this.f4759a = audioAttributes;
        this.f4760b = i;
    }
}
