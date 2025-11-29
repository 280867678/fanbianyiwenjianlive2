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
    public static final int f7097A = 16;

    /* renamed from: B */
    static final int f7098B = 32;

    /* renamed from: C */
    static final int f7099C = 64;

    /* renamed from: D */
    static final int f7100D = 128;

    /* renamed from: E */
    static final int f7101E = 256;

    /* renamed from: F */
    static final int f7102F = 512;

    /* renamed from: G */
    static final int f7103G = 1023;

    /* renamed from: H */
    static final int f7104H = 273;

    /* renamed from: I */
    static final int f7105I = -1;

    /* renamed from: J */
    static final String f7106J = "androidx.media.audio_attrs.FRAMEWORKS";

    /* renamed from: K */
    static final String f7107K = "androidx.media.audio_attrs.USAGE";

    /* renamed from: L */
    static final String f7108L = "androidx.media.audio_attrs.CONTENT_TYPE";

    /* renamed from: M */
    static final String f7109M = "androidx.media.audio_attrs.FLAGS";

    /* renamed from: N */
    static final String f7110N = "androidx.media.audio_attrs.LEGACY_STREAM_TYPE";

    /* renamed from: P */
    private static final String f7111P = "AudioAttributesCompat";

    /* renamed from: Q */
    private static final int f7112Q = 15;

    /* renamed from: R */
    private static final int f7113R = 1;

    /* renamed from: S */
    private static final int f7114S = 2;

    /* renamed from: T */
    private static final SparseIntArray f7115T = new SparseIntArray();

    /* renamed from: U */
    private static final int[] f7116U = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};

    /* renamed from: a */
    public static final int f7117a = 0;

    /* renamed from: b */
    public static final int f7118b = 1;

    /* renamed from: c */
    public static final int f7119c = 2;

    /* renamed from: d */
    public static final int f7120d = 3;

    /* renamed from: e */
    public static final int f7121e = 4;

    /* renamed from: f */
    public static final int f7122f = 0;

    /* renamed from: g */
    public static final int f7123g = 1;

    /* renamed from: h */
    public static final int f7124h = 2;

    /* renamed from: i */
    public static final int f7125i = 3;

    /* renamed from: j */
    public static final int f7126j = 4;

    /* renamed from: k */
    public static final int f7127k = 5;

    /* renamed from: l */
    public static final int f7128l = 6;

    /* renamed from: m */
    public static final int f7129m = 7;

    /* renamed from: n */
    public static final int f7130n = 8;

    /* renamed from: o */
    public static final int f7131o = 9;

    /* renamed from: p */
    public static final int f7132p = 10;

    /* renamed from: q */
    public static final int f7133q = 11;

    /* renamed from: r */
    public static final int f7134r = 12;

    /* renamed from: s */
    public static final int f7135s = 13;

    /* renamed from: t */
    public static final int f7136t = 14;

    /* renamed from: u */
    public static final int f7137u = 16;

    /* renamed from: v */
    static boolean f7138v = false;

    /* renamed from: w */
    public static final int f7139w = 1;

    /* renamed from: x */
    static final int f7140x = 2;

    /* renamed from: y */
    static final int f7141y = 4;

    /* renamed from: z */
    static final int f7142z = 8;

    /* renamed from: O */
    AudioAttributesImpl f7143O;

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
    static int m36983b(int i) {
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
        f7115T.put(5, 1);
        f7115T.put(6, 2);
        f7115T.put(7, 2);
        f7115T.put(8, 1);
        f7115T.put(9, 1);
        f7115T.put(10, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl aVar) {
        this.f7143O = aVar;
    }

    /* renamed from: a */
    public int m36991a() {
        return this.f7143O.mo36871b();
    }

    @Nullable
    /* renamed from: b */
    public Object m36984b() {
        return this.f7143O.mo36873a();
    }

    /* renamed from: c */
    public int m36982c() {
        return this.f7143O.mo36870c();
    }

    @Nullable
    /* renamed from: a */
    public static AudioAttributesCompat m36988a(@NonNull Object obj) {
        if (Build.VERSION.SDK_INT < 21 || f7138v) {
            return null;
        }
        AudioAttributesImplApi21 bVar = new AudioAttributesImplApi21((AudioAttributes) obj);
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f7143O = bVar;
        return audioAttributesCompat;
    }

    /* renamed from: d */
    public int m36981d() {
        return this.f7143O.mo36868e();
    }

    /* renamed from: e */
    public int m36980e() {
        return this.f7143O.mo36867f();
    }

    /* renamed from: f */
    public int m36979f() {
        return this.f7143O.mo36866g();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public Bundle m36978g() {
        return this.f7143O.mo36865h();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static AudioAttributesCompat m36989a(Bundle bundle) {
        AudioAttributesImpl aVar;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar = AudioAttributesImplApi21.m36875a(bundle);
        } else {
            aVar = AudioAttributesImplBase.m36872a(bundle);
        }
        if (aVar == null) {
            return null;
        }
        return new AudioAttributesCompat(aVar);
    }

    /* renamed from: androidx.media.AudioAttributesCompat$b */
    /* loaded from: classes.dex */
    public static class C0849b {

        /* renamed from: a */
        private int f7148a;

        /* renamed from: b */
        private int f7149b;

        /* renamed from: c */
        private int f7150c;

        /* renamed from: d */
        private int f7151d;

        public C0849b() {
            this.f7148a = 0;
            this.f7149b = 0;
            this.f7150c = 0;
            this.f7151d = -1;
        }

        public C0849b(AudioAttributesCompat audioAttributesCompat) {
            this.f7148a = 0;
            this.f7149b = 0;
            this.f7150c = 0;
            this.f7151d = -1;
            this.f7148a = audioAttributesCompat.m36980e();
            this.f7149b = audioAttributesCompat.m36981d();
            this.f7150c = audioAttributesCompat.m36979f();
            this.f7151d = audioAttributesCompat.m36977h();
        }

        /* renamed from: a */
        public AudioAttributesCompat m36976a() {
            AudioAttributesImpl aVar;
            if (AudioAttributesCompat.f7138v || Build.VERSION.SDK_INT < 21) {
                aVar = new AudioAttributesImplBase(this.f7149b, this.f7150c, this.f7148a, this.f7151d);
            } else {
                AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f7149b).setFlags(this.f7150c).setUsage(this.f7148a);
                int i = this.f7151d;
                if (i != -1) {
                    usage.setLegacyStreamType(i);
                }
                aVar = new AudioAttributesImplApi21(usage.build(), this.f7151d);
            }
            return new AudioAttributesCompat(aVar);
        }

        /* renamed from: a */
        public C0849b m36975a(int i) {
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
                    this.f7148a = i;
                    break;
                case 16:
                    if (!AudioAttributesCompat.f7138v && Build.VERSION.SDK_INT > 25) {
                        this.f7148a = i;
                        break;
                    } else {
                        this.f7148a = 12;
                        break;
                    }
                default:
                    this.f7148a = 0;
                    break;
            }
            return this;
        }

        /* renamed from: b */
        public C0849b m36974b(int i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    this.f7149b = i;
                    break;
                default:
                    this.f7148a = 0;
                    break;
            }
            return this;
        }

        /* renamed from: c */
        public C0849b m36973c(int i) {
            this.f7150c = (i & AudioAttributesCompat.f7103G) | this.f7150c;
            return this;
        }

        /* renamed from: d */
        public C0849b m36972d(int i) {
            if (i != 10) {
                this.f7151d = i;
                return Build.VERSION.SDK_INT >= 21 ? m36971e(i) : this;
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: e */
        C0849b m36971e(int i) {
            switch (i) {
                case 0:
                    this.f7149b = 1;
                    break;
                case 1:
                    this.f7149b = 4;
                    break;
                case 2:
                    this.f7149b = 4;
                    break;
                case 3:
                    this.f7149b = 2;
                    break;
                case 4:
                    this.f7149b = 4;
                    break;
                case 5:
                    this.f7149b = 4;
                    break;
                case 6:
                    this.f7149b = 1;
                    this.f7150c |= 4;
                    break;
                case 7:
                    this.f7150c = 1 | this.f7150c;
                    this.f7149b = 4;
                    break;
                case 8:
                    this.f7149b = 4;
                    break;
                case 9:
                    this.f7149b = 4;
                    break;
                case 10:
                    this.f7149b = 1;
                    break;
                default:
                    Log.e(AudioAttributesCompat.f7111P, "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.f7148a = AudioAttributesCompat.m36983b(i);
            return this;
        }
    }

    public int hashCode() {
        return this.f7143O.hashCode();
    }

    public String toString() {
        return this.f7143O.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m36990a(int i) {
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
    static abstract class AbstractC0848a {

        /* renamed from: a */
        public static final int f7144a = 6;

        /* renamed from: b */
        public static final int f7145b = 7;

        /* renamed from: c */
        public static final int f7146c = 9;

        /* renamed from: d */
        public static final int f7147d = 10;

        private AbstractC0848a() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static void m36987a(boolean z) {
        f7138v = z;
    }

    /* renamed from: a */
    static int m36985a(boolean z, AudioAttributesCompat audioAttributesCompat) {
        return m36986a(z, audioAttributesCompat.m36979f(), audioAttributesCompat.m36980e());
    }

    /* renamed from: h */
    int m36977h() {
        return this.f7143O.mo36869d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m36986a(boolean z, int i, int i2) {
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
        AudioAttributesImpl aVar = this.f7143O;
        if (aVar == null) {
            return audioAttributesCompat.f7143O == null;
        }
        return aVar.equals(audioAttributesCompat.f7143O);
    }
}
