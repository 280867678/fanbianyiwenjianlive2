package androidx.media;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.media.AudioAttributesImpl;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    public int f4762a;

    /* renamed from: b */
    public int f4763b;

    /* renamed from: c */
    public int f4764c;

    /* renamed from: d */
    public int f4765d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Builder implements AudioAttributesImpl.Builder {

        /* renamed from: a */
        public int f4766a = 0;

        /* renamed from: b */
        public int f4767b = 0;

        /* renamed from: c */
        public int f4768c = 0;

        /* renamed from: d */
        public int f4769d = -1;

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        public AudioAttributesImpl build() {
            return new AudioAttributesImplBase(this.f4767b, this.f4768c, this.f4766a, this.f4769d);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: c */
        public final Builder m38082c(int i) {
            switch (i) {
                case 0:
                    this.f4767b = 1;
                    break;
                case 1:
                    this.f4767b = 4;
                    break;
                case 2:
                    this.f4767b = 4;
                    break;
                case 3:
                    this.f4767b = 2;
                    break;
                case 4:
                    this.f4767b = 4;
                    break;
                case 5:
                    this.f4767b = 4;
                    break;
                case 6:
                    this.f4767b = 1;
                    this.f4768c |= 4;
                    break;
                case 7:
                    this.f4768c = 1 | this.f4768c;
                    this.f4767b = 4;
                    break;
                case 8:
                    this.f4767b = 4;
                    break;
                case 9:
                    this.f4767b = 4;
                    break;
                case 10:
                    this.f4767b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.f4766a = AudioAttributesImplBase.m38088a(i);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        /* renamed from: a */
        public Builder mo38084a(int i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    this.f4766a = i;
                    break;
                case 16:
                    this.f4766a = 12;
                    break;
                default:
                    this.f4766a = 0;
                    break;
            }
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.Builder
        @NonNull
        /* renamed from: b */
        public Builder mo38083b(int i) {
            if (i != 10) {
                this.f4769d = i;
                m38082c(i);
                return this;
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }
    }

    public AudioAttributesImplBase() {
        this.f4762a = 0;
        this.f4763b = 0;
        this.f4764c = 0;
        this.f4765d = -1;
    }

    /* renamed from: a */
    public static int m38088a(int i) {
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

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: a */
    public int mo38089a() {
        int i = this.f4765d;
        return i != -1 ? i : AudioAttributesCompat.m38095a(false, this.f4764c, this.f4762a);
    }

    /* renamed from: b */
    public int m38087b() {
        return this.f4763b;
    }

    /* renamed from: c */
    public int m38086c() {
        int i = this.f4764c;
        int a = mo38089a();
        if (a == 6) {
            i |= 4;
        } else if (a == 7) {
            i |= 1;
        }
        return i & 273;
    }

    /* renamed from: d */
    public int m38085d() {
        return this.f4762a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f4763b == audioAttributesImplBase.m38087b() && this.f4764c == audioAttributesImplBase.m38086c() && this.f4762a == audioAttributesImplBase.m38085d() && this.f4765d == audioAttributesImplBase.f4765d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4763b), Integer.valueOf(this.f4764c), Integer.valueOf(this.f4762a), Integer.valueOf(this.f4765d)});
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f4765d != -1) {
            sb.append(" stream=");
            sb.append(this.f4765d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m38097a(this.f4762a));
        sb.append(" content=");
        sb.append(this.f4763b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f4764c).toUpperCase());
        return sb.toString();
    }

    public AudioAttributesImplBase(int i, int i2, int i3, int i4) {
        this.f4762a = 0;
        this.f4763b = 0;
        this.f4764c = 0;
        this.f4765d = -1;
        this.f4763b = i;
        this.f4764c = i2;
        this.f4762a = i3;
        this.f4765d = i4;
    }
}
