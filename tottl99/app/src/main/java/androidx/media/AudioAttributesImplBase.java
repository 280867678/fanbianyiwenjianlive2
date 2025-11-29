package androidx.media;

import android.util.Log;
import androidx.media.AudioAttributesImpl;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    public int f3368a;

    /* renamed from: b */
    public int f3369b;

    /* renamed from: c */
    public int f3370c;

    /* renamed from: d */
    public int f3371d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.media.AudioAttributesImplBase$a */
    /* loaded from: classes.dex */
    public static class C0639a implements AudioAttributesImpl.AbstractC0636a {

        /* renamed from: a */
        private int f3372a = 0;

        /* renamed from: b */
        private int f3373b = 0;

        /* renamed from: c */
        private int f3374c = 0;

        /* renamed from: d */
        private int f3375d = -1;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: c */
        private C0639a m3352c(int i) {
            int i2 = 1;
            switch (i) {
                case 0:
                case 10:
                    this.f3373b = i2;
                    break;
                case 1:
                case 2:
                case 4:
                case 5:
                case 8:
                case 9:
                    this.f3373b = 4;
                    break;
                case 3:
                    i2 = 2;
                    this.f3373b = i2;
                    break;
                case 6:
                    this.f3373b = 1;
                    this.f3374c |= 4;
                    break;
                case 7:
                    this.f3374c = 1 | this.f3374c;
                    this.f3373b = 4;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.f3372a = AudioAttributesImplBase.m3347e(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.AbstractC0636a
        /* renamed from: a */
        public AudioAttributesImpl mo3628a() {
            return new AudioAttributesImplBase(this.f3373b, this.f3374c, this.f3372a, this.f3375d);
        }

        @Override // androidx.media.AudioAttributesImpl.AbstractC0636a
        /* renamed from: d */
        public C0639a mo3629b(int i) {
            if (i != 10) {
                this.f3375d = i;
                return m3352c(i);
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }
    }

    public AudioAttributesImplBase() {
        this.f3368a = 0;
        this.f3369b = 0;
        this.f3370c = 0;
        this.f3371d = -1;
    }

    AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f3368a = 0;
        this.f3369b = 0;
        this.f3370c = 0;
        this.f3371d = -1;
        this.f3369b = i;
        this.f3370c = i2;
        this.f3368a = i3;
        this.f3371d = i4;
    }

    /* renamed from: e */
    static int m3347e(int i) {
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
    public int mo3634a() {
        return this.f3369b;
    }

    /* renamed from: b */
    public int mo3635b() {
        int i = this.f3370c;
        int mo3636c = mo3636c();
        if (mo3636c == 6) {
            i |= 4;
        } else if (mo3636c == 7) {
            i |= 1;
        }
        return i & 273;
    }

    /* renamed from: c */
    public int mo3636c() {
        int i = this.f3371d;
        return i != -1 ? i : AudioAttributesCompat.m3336a(false, this.f3370c, this.f3368a);
    }

    /* renamed from: d */
    public int mo3637d() {
        return this.f3368a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f3369b == audioAttributesImplBase.mo3634a() && this.f3370c == audioAttributesImplBase.mo3635b() && this.f3368a == audioAttributesImplBase.mo3637d() && this.f3371d == audioAttributesImplBase.f3371d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3369b), Integer.valueOf(this.f3370c), Integer.valueOf(this.f3368a), Integer.valueOf(this.f3371d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f3371d != -1) {
            sb.append(" stream=");
            sb.append(this.f3371d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m3337b(this.f3368a));
        sb.append(" content=");
        sb.append(this.f3369b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f3370c).toUpperCase());
        return sb.toString();
    }
}
