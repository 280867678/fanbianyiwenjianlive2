package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements VersionedParcelable {

    /* renamed from: A */
    public static final int f5654A = 16;

    /* renamed from: B */
    static final int f5655B = 32;

    /* renamed from: C */
    static final int f5656C = 64;

    /* renamed from: D */
    static final int f5657D = 128;

    /* renamed from: E */
    static final int f5658E = 256;

    /* renamed from: F */
    static final int f5659F = 512;

    /* renamed from: G */
    static final int f5660G = 1023;

    /* renamed from: H */
    static final int f5661H = 273;

    /* renamed from: I */
    static final int f5662I = -1;

    /* renamed from: J */
    static final String f5663J = "androidx.media.audio_attrs.FRAMEWORKS";

    /* renamed from: K */
    static final String f5664K = "androidx.media.audio_attrs.USAGE";

    /* renamed from: L */
    static final String f5665L = "androidx.media.audio_attrs.CONTENT_TYPE";

    /* renamed from: M */
    static final String f5666M = "androidx.media.audio_attrs.FLAGS";

    /* renamed from: N */
    static final String f5667N = "androidx.media.audio_attrs.LEGACY_STREAM_TYPE";

    /* renamed from: P */
    private static final String f5668P = "AudioAttributesCompat";

    /* renamed from: Q */
    private static final int f5669Q = 15;

    /* renamed from: R */
    private static final int f5670R = 1;

    /* renamed from: S */
    private static final int f5671S = 2;

    /* renamed from: T */
    private static final SparseIntArray f5672T = new SparseIntArray();

    /* renamed from: U */
    private static final int[] f5673U = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};

    /* renamed from: a */
    public static final int f5674a = 0;

    /* renamed from: b */
    public static final int f5675b = 1;

    /* renamed from: c */
    public static final int f5676c = 2;

    /* renamed from: d */
    public static final int f5677d = 3;

    /* renamed from: e */
    public static final int f5678e = 4;

    /* renamed from: f */
    public static final int f5679f = 0;

    /* renamed from: g */
    public static final int f5680g = 1;

    /* renamed from: h */
    public static final int f5681h = 2;

    /* renamed from: i */
    public static final int f5682i = 3;

    /* renamed from: j */
    public static final int f5683j = 4;

    /* renamed from: k */
    public static final int f5684k = 5;

    /* renamed from: l */
    public static final int f5685l = 6;

    /* renamed from: m */
    public static final int f5686m = 7;

    /* renamed from: n */
    public static final int f5687n = 8;

    /* renamed from: o */
    public static final int f5688o = 9;

    /* renamed from: p */
    public static final int f5689p = 10;

    /* renamed from: q */
    public static final int f5690q = 11;

    /* renamed from: r */
    public static final int f5691r = 12;

    /* renamed from: s */
    public static final int f5692s = 13;

    /* renamed from: t */
    public static final int f5693t = 14;

    /* renamed from: u */
    public static final int f5694u = 16;

    /* renamed from: v */
    static boolean f5695v = false;

    /* renamed from: w */
    public static final int f5696w = 1;

    /* renamed from: x */
    static final int f5697x = 2;

    /* renamed from: y */
    static final int f5698y = 4;

    /* renamed from: z */
    static final int f5699z = 8;

    /* renamed from: O */
    AudioAttributesImpl f5700O;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface AttributeContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface AttributeUsage {
    }

    /* renamed from: b */
    static int m33285b(int i) {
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

    static {
        f5672T.put(5, 1);
        f5672T.put(6, 2);
        f5672T.put(7, 2);
        f5672T.put(8, 1);
        f5672T.put(9, 1);
        f5672T.put(10, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl aVar) {
        this.f5700O = aVar;
    }

    /* renamed from: a */
    public int m33293a() {
        return this.f5700O.mo33173b();
    }

    @Nullable
    /* renamed from: b */
    public Object m33286b() {
        return this.f5700O.mo33175a();
    }

    /* renamed from: c */
    public int m33284c() {
        return this.f5700O.mo33172c();
    }

    @Nullable
    /* renamed from: a */
    public static AudioAttributesCompat m33290a(@NonNull Object obj) {
        if (Build.VERSION.SDK_INT < 21 || f5695v) {
            return null;
        }
        AudioAttributesImplApi21 bVar = new AudioAttributesImplApi21((AudioAttributes) obj);
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f5700O = bVar;
        return audioAttributesCompat;
    }

    /* renamed from: d */
    public int m33283d() {
        return this.f5700O.mo33170e();
    }

    /* renamed from: e */
    public int m33282e() {
        return this.f5700O.mo33169f();
    }

    /* renamed from: f */
    public int m33281f() {
        return this.f5700O.mo33168g();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public Bundle m33280g() {
        return this.f5700O.mo33167h();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static AudioAttributesCompat m33291a(Bundle bundle) {
        AudioAttributesImpl aVar;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar = AudioAttributesImplApi21.m33177a(bundle);
        } else {
            aVar = AudioAttributesImplBase.m33174a(bundle);
        }
        if (aVar == null) {
            return null;
        }
        return new AudioAttributesCompat(aVar);
    }

    /* renamed from: androidx.media.AudioAttributesCompat$b */
    /* loaded from: classes.dex */
    public static class C0723b {

        /* renamed from: a */
        private int f5705a;

        /* renamed from: b */
        private int f5706b;

        /* renamed from: c */
        private int f5707c;

        /* renamed from: d */
        private int f5708d;

        public C0723b() {
            this.f5705a = 0;
            this.f5706b = 0;
            this.f5707c = 0;
            this.f5708d = -1;
        }

        public C0723b(AudioAttributesCompat audioAttributesCompat) {
            this.f5705a = 0;
            this.f5706b = 0;
            this.f5707c = 0;
            this.f5708d = -1;
            this.f5705a = audioAttributesCompat.m33282e();
            this.f5706b = audioAttributesCompat.m33283d();
            this.f5707c = audioAttributesCompat.m33281f();
            this.f5708d = audioAttributesCompat.m33279h();
        }

        /* renamed from: a */
        public AudioAttributesCompat m33278a() {
            AudioAttributesImpl aVar;
            if (AudioAttributesCompat.f5695v || Build.VERSION.SDK_INT < 21) {
                aVar = new AudioAttributesImplBase(this.f5706b, this.f5707c, this.f5705a, this.f5708d);
            } else {
                AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f5706b).setFlags(this.f5707c).setUsage(this.f5705a);
                int i = this.f5708d;
                if (i != -1) {
                    usage.setLegacyStreamType(i);
                }
                aVar = new AudioAttributesImplApi21(usage.build(), this.f5708d);
            }
            return new AudioAttributesCompat(aVar);
        }

        /* renamed from: a */
        public C0723b m33277a(int i) {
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
                    this.f5705a = i;
                    break;
                case 16:
                    if (!AudioAttributesCompat.f5695v && Build.VERSION.SDK_INT > 25) {
                        this.f5705a = i;
                        break;
                    } else {
                        this.f5705a = 12;
                        break;
                    }
                default:
                    this.f5705a = 0;
                    break;
            }
            return this;
        }

        /* renamed from: b */
        public C0723b m33276b(int i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    this.f5706b = i;
                    break;
                default:
                    this.f5705a = 0;
                    break;
            }
            return this;
        }

        /* renamed from: c */
        public C0723b m33275c(int i) {
            this.f5707c = (i & AudioAttributesCompat.f5660G) | this.f5707c;
            return this;
        }

        /* renamed from: d */
        public C0723b m33274d(int i) {
            if (i != 10) {
                this.f5708d = i;
                return Build.VERSION.SDK_INT >= 21 ? m33273e(i) : this;
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: e */
        C0723b m33273e(int i) {
            switch (i) {
                case 0:
                    this.f5706b = 1;
                    break;
                case 1:
                    this.f5706b = 4;
                    break;
                case 2:
                    this.f5706b = 4;
                    break;
                case 3:
                    this.f5706b = 2;
                    break;
                case 4:
                    this.f5706b = 4;
                    break;
                case 5:
                    this.f5706b = 4;
                    break;
                case 6:
                    this.f5706b = 1;
                    this.f5707c |= 4;
                    break;
                case 7:
                    this.f5707c = 1 | this.f5707c;
                    this.f5706b = 4;
                    break;
                case 8:
                    this.f5706b = 4;
                    break;
                case 9:
                    this.f5706b = 4;
                    break;
                case 10:
                    this.f5706b = 1;
                    break;
                default:
                    Log.e(AudioAttributesCompat.f5668P, "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.f5705a = AudioAttributesCompat.m33285b(i);
            return this;
        }
    }

    public int hashCode() {
        return this.f5700O.hashCode();
    }

    public String toString() {
        return this.f5700O.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m33292a(int i) {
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

    /* renamed from: androidx.media.AudioAttributesCompat$a */
    /* loaded from: classes.dex */
    static abstract class AbstractC0722a {

        /* renamed from: a */
        public static final int f5701a = 6;

        /* renamed from: b */
        public static final int f5702b = 7;

        /* renamed from: c */
        public static final int f5703c = 9;

        /* renamed from: d */
        public static final int f5704d = 10;

        private AbstractC0722a() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static void m33289a(boolean z) {
        f5695v = z;
    }

    /* renamed from: a */
    static int m33287a(boolean z, AudioAttributesCompat audioAttributesCompat) {
        return m33288a(z, audioAttributesCompat.m33281f(), audioAttributesCompat.m33282e());
    }

    /* renamed from: h */
    int m33279h() {
        return this.f5700O.mo33171d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m33288a(boolean z, int i, int i2) {
        if ((i & 1) == 1) {
            return z ? 1 : 7;
        }
        if ((i & 4) == 4) {
            return z ? 0 : 6;
        }
        switch (i2) {
            case 0:
                return z ? Integer.MIN_VALUE : 3;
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

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl aVar = this.f5700O;
        if (aVar == null) {
            return audioAttributesCompat.f5700O == null;
        }
        return aVar.equals(audioAttributesCompat.f5700O);
    }
}
