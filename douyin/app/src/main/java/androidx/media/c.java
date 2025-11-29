package androidx.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: AudioAttributesImplBase.java */
/* loaded from: classes.dex */
class c implements a {

    /* renamed from: a  reason: collision with root package name */
    int f1480a;

    /* renamed from: b  reason: collision with root package name */
    int f1481b;

    /* renamed from: c  reason: collision with root package name */
    int f1482c;

    /* renamed from: d  reason: collision with root package name */
    int f1483d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c() {
        this.f1480a = 0;
        this.f1481b = 0;
        this.f1482c = 0;
        this.f1483d = -1;
    }

    @Override // androidx.media.a
    @NonNull
    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f1480a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f1481b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f1482c);
        int i = this.f1483d;
        if (i != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i);
        }
        return bundle;
    }

    @Override // androidx.media.a
    public int b() {
        int i = this.f1483d;
        return i != -1 ? i : AudioAttributesCompat.a(false, this.f1482c, this.f1480a);
    }

    @Override // androidx.media.a
    public int c() {
        return this.f1483d;
    }

    @Override // androidx.media.a
    public int d() {
        return this.f1480a;
    }

    @Override // androidx.media.a
    public Object e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1481b == cVar.f() && this.f1482c == cVar.getFlags() && this.f1480a == cVar.d() && this.f1483d == cVar.f1483d;
    }

    @Override // androidx.media.a
    public int f() {
        return this.f1481b;
    }

    @Override // androidx.media.a
    public int g() {
        return AudioAttributesCompat.a(true, this.f1482c, this.f1480a);
    }

    @Override // androidx.media.a
    public int getFlags() {
        int i = this.f1482c;
        int b2 = b();
        if (b2 == 6) {
            i |= 4;
        } else if (b2 == 7) {
            i |= 1;
        }
        return i & 273;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1481b), Integer.valueOf(this.f1482c), Integer.valueOf(this.f1480a), Integer.valueOf(this.f1483d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f1483d != -1) {
            sb.append(" stream=");
            sb.append(this.f1483d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f1480a));
        sb.append(" content=");
        sb.append(this.f1481b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f1482c).toUpperCase());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i, int i2, int i3, int i4) {
        this.f1480a = 0;
        this.f1481b = 0;
        this.f1482c = 0;
        this.f1483d = -1;
        this.f1481b = i;
        this.f1482c = i2;
        this.f1480a = i3;
        this.f1483d = i4;
    }

    public static a a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new c(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }
}
