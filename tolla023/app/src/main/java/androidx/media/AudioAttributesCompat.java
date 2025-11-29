package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi21;
import androidx.media.AudioAttributesImplApi26;
import androidx.media.AudioAttributesImplBase;
import androidx.versionedparcelable.AbstractC0821d;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements AbstractC0821d {

    /* renamed from: a */
    private static final SparseIntArray f3361a;

    /* renamed from: b */
    static boolean f3362b;

    /* renamed from: c */
    private static final int[] f3363c = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};

    /* renamed from: d */
    public AudioAttributesImpl f3364d;

    /* renamed from: androidx.media.AudioAttributesCompat$a */
    /* loaded from: classes.dex */
    public static class C0648a {

        /* renamed from: a */
        final AudioAttributesImpl.AbstractC0650a f3365a;

        public C0648a() {
            AudioAttributesImpl.AbstractC0650a c0653a;
            if (AudioAttributesCompat.f3362b) {
                c0653a = new AudioAttributesImplBase.C0655a();
            } else {
                int i = Build.VERSION.SDK_INT;
                c0653a = i >= 26 ? new AudioAttributesImplApi26.C0653a() : i >= 21 ? new AudioAttributesImplApi21.C0651a() : new AudioAttributesImplBase.C0655a();
            }
            this.f3365a = c0653a;
        }

        /* renamed from: a */
        public AudioAttributesCompat m24942a() {
            return new AudioAttributesCompat(this.f3365a.mo24934a());
        }

        /* renamed from: b */
        public C0648a m24941b(int i) {
            this.f3365a.mo24933b(i);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3361a = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f3364d = audioAttributesImpl;
    }

    /* renamed from: a */
    public static int m24945a(boolean z, int i, int i2) {
        if ((i & 1) == 1) {
            return z ? 1 : 7;
        } else if ((i & 4) == 4) {
            return z ? 0 : 6;
        } else {
            switch (i2) {
                case 0:
                case 1:
                case 12:
                case 14:
                case 16:
                    return 3;
                case 2:
                    return 0;
                case 3:
                    return z ? 0 : 8;
                case 4:
                    return 4;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    return 5;
                case 6:
                    return 2;
                case 11:
                    return 10;
                case 13:
                    return 1;
                case 15:
                default:
                    if (!z) {
                        return 3;
                    }
                    throw new IllegalArgumentException("Unknown usage value " + i2 + " in audio attributes");
            }
        }
    }

    /* renamed from: b */
    public static String m24944b(int i) {
        switch (i) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    /* renamed from: c */
    public static AudioAttributesCompat m24943c(Object obj) {
        if (f3362b) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
        }
        if (i < 21) {
            return null;
        }
        return new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes) obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesImpl audioAttributesImpl = this.f3364d;
        AudioAttributesImpl audioAttributesImpl2 = ((AudioAttributesCompat) obj).f3364d;
        return audioAttributesImpl == null ? audioAttributesImpl2 == null : audioAttributesImpl.equals(audioAttributesImpl2);
    }

    public int hashCode() {
        return this.f3364d.hashCode();
    }

    public String toString() {
        return this.f3364d.toString();
    }
}
