package androidx.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* renamed from: androidx.media.c */
/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    int f7297a;

    /* renamed from: b */
    int f7298b;

    /* renamed from: c */
    int f7299c;

    /* renamed from: d */
    int f7300d;

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: a */
    public Object mo36873a() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplBase() {
        this.f7297a = 0;
        this.f7298b = 0;
        this.f7299c = 0;
        this.f7300d = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f7297a = 0;
        this.f7298b = 0;
        this.f7299c = 0;
        this.f7300d = -1;
        this.f7298b = i;
        this.f7299c = i2;
        this.f7297a = i3;
        this.f7300d = i4;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: b */
    public int mo36871b() {
        return AudioAttributesCompat.m36986a(true, this.f7299c, this.f7297a);
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: c */
    public int mo36870c() {
        int i = this.f7300d;
        return i != -1 ? i : AudioAttributesCompat.m36986a(false, this.f7299c, this.f7297a);
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: d */
    public int mo36869d() {
        return this.f7300d;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: e */
    public int mo36868e() {
        return this.f7298b;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: f */
    public int mo36867f() {
        return this.f7297a;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: g */
    public int mo36866g() {
        int i = this.f7299c;
        int c = mo36870c();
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
    public Bundle mo36865h() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f7297a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f7298b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f7299c);
        int i = this.f7300d;
        if (i != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i);
        }
        return bundle;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7298b), Integer.valueOf(this.f7299c), Integer.valueOf(this.f7297a), Integer.valueOf(this.f7300d)});
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase cVar = (AudioAttributesImplBase) obj;
        return this.f7298b == cVar.mo36868e() && this.f7299c == cVar.mo36866g() && this.f7297a == cVar.mo36867f() && this.f7300d == cVar.f7300d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f7300d != -1) {
            sb.append(" stream=");
            sb.append(this.f7300d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m36990a(this.f7297a));
        sb.append(" content=");
        sb.append(this.f7298b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f7299c).toUpperCase());
        return sb.toString();
    }

    /* renamed from: a */
    public static AudioAttributesImpl m36872a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new AudioAttributesImplBase(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }
}
