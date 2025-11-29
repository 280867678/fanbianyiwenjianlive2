package androidx.media;

import android.util.Log;
import androidx.media.AudioAttributesImpl;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    public int f3369a;

    /* renamed from: b */
    public int f3370b;

    /* renamed from: c */
    public int f3371c;

    /* renamed from: d */
    public int f3372d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.media.AudioAttributesImplBase$a */
    /* loaded from: classes.dex */
    public static class C0655a implements AudioAttributesImpl.AbstractC0650a {

        /* renamed from: a */
        private int f3373a = 0;

        /* renamed from: b */
        private int f3374b = 0;

        /* renamed from: c */
        private int f3375c = 0;

        /* renamed from: d */
        private int f3376d = -1;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: c */
        private C0655a m24932c(int i) {
            int i2 = 1;
            switch (i) {
                case 0:
                case 10:
                    this.f3374b = i2;
                    break;
                case 1:
                case 2:
                case 4:
                case 5:
                case 8:
                case 9:
                    this.f3374b = 4;
                    break;
                case 3:
                    i2 = 2;
                    this.f3374b = i2;
                    break;
                case 6:
                    this.f3374b = 1;
                    this.f3375c |= 4;
                    break;
                case 7:
                    this.f3375c = 1 | this.f3375c;
                    this.f3374b = 4;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.f3373a = AudioAttributesImplBase.m24935e(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.AbstractC0650a
        /* renamed from: a */
        public AudioAttributesImpl mo24934a() {
            return new AudioAttributesImplBase(this.f3374b, this.f3375c, this.f3373a, this.f3376d);
        }

        @Override // androidx.media.AudioAttributesImpl.AbstractC0650a
        /* renamed from: d */
        public C0655a mo24933b(int i) {
            if (i != 10) {
                this.f3376d = i;
                return m24932c(i);
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }
    }

    public AudioAttributesImplBase() {
        this.f3369a = 0;
        this.f3370b = 0;
        this.f3371c = 0;
        this.f3372d = -1;
    }

    AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f3369a = 0;
        this.f3370b = 0;
        this.f3371c = 0;
        this.f3372d = -1;
        this.f3370b = i;
        this.f3371c = i2;
        this.f3369a = i3;
        this.f3372d = i4;
    }

    /* renamed from: e */
    static int m24935e(int i) {
        switch (i) {
            case 0:
                return 2;
            case 1:
            case 7:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 2;
            case 8:
                return 3;
            case 9:
            default:
                return 0;
            case 10:
                return 11;
        }
    }

    /* renamed from: a */
    public int m24939a() {
        return this.f3370b;
    }

    /* renamed from: b */
    public int m24938b() {
        int i = this.f3371c;
        int m24937c = m24937c();
        if (m24937c == 6) {
            i |= 4;
        } else if (m24937c == 7) {
            i |= 1;
        }
        return i & 273;
    }

    /* renamed from: c */
    public int m24937c() {
        int i = this.f3372d;
        return i != -1 ? i : AudioAttributesCompat.m24945a(false, this.f3371c, this.f3369a);
    }

    /* renamed from: d */
    public int m24936d() {
        return this.f3369a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f3370b == audioAttributesImplBase.m24939a() && this.f3371c == audioAttributesImplBase.m24938b() && this.f3369a == audioAttributesImplBase.m24936d() && this.f3372d == audioAttributesImplBase.f3372d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3370b), Integer.valueOf(this.f3371c), Integer.valueOf(this.f3369a), Integer.valueOf(this.f3372d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f3372d != -1) {
            sb.append(" stream=");
            sb.append(this.f3372d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m24944b(this.f3369a));
        sb.append(" content=");
        sb.append(this.f3370b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f3371c).toUpperCase());
        return sb.toString();
    }
}
