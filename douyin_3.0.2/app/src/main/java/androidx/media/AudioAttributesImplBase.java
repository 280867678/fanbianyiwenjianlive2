package androidx.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* renamed from: androidx.media.c */
/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    int f5854a;

    /* renamed from: b */
    int f5855b;

    /* renamed from: c */
    int f5856c;

    /* renamed from: d */
    int f5857d;

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: a */
    public Object mo33175a() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplBase() {
        this.f5854a = 0;
        this.f5855b = 0;
        this.f5856c = 0;
        this.f5857d = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f5854a = 0;
        this.f5855b = 0;
        this.f5856c = 0;
        this.f5857d = -1;
        this.f5855b = i;
        this.f5856c = i2;
        this.f5854a = i3;
        this.f5857d = i4;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: b */
    public int mo33173b() {
        return AudioAttributesCompat.m33288a(true, this.f5856c, this.f5854a);
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: c */
    public int mo33172c() {
        int i = this.f5857d;
        return i != -1 ? i : AudioAttributesCompat.m33288a(false, this.f5856c, this.f5854a);
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: d */
    public int mo33171d() {
        return this.f5857d;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: e */
    public int mo33170e() {
        return this.f5855b;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: f */
    public int mo33169f() {
        return this.f5854a;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: g */
    public int mo33168g() {
        int i = this.f5856c;
        int c = mo33172c();
        if (c == 6) {
            i |= 4;
        } else if (c == 7) {
            i |= 1;
        }
        return i & 273;
    }

    @Override // androidx.media.AudioAttributesImpl
    @NonNull
    /* renamed from: h */
    public Bundle mo33167h() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f5854a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f5855b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f5856c);
        int i = this.f5857d;
        if (i != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i);
        }
        return bundle;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5855b), Integer.valueOf(this.f5856c), Integer.valueOf(this.f5854a), Integer.valueOf(this.f5857d)});
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase cVar = (AudioAttributesImplBase) obj;
        return this.f5855b == cVar.mo33170e() && this.f5856c == cVar.mo33168g() && this.f5854a == cVar.mo33169f() && this.f5857d == cVar.f5857d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f5857d != -1) {
            sb.append(" stream=");
            sb.append(this.f5857d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m33292a(this.f5854a));
        sb.append(" content=");
        sb.append(this.f5855b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f5856c).toUpperCase());
        return sb.toString();
    }

    /* renamed from: a */
    public static AudioAttributesImpl m33174a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new AudioAttributesImplBase(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }
}
