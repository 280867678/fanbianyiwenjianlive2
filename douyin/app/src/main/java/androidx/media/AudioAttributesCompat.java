package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements e {
    static boolean B = false;
    public static final int D = 1;
    static final int E = 2;
    static final int F = 4;
    static final int G = 8;
    public static final int H = 16;
    static final int I = 32;
    static final int J = 64;
    static final int K = 128;
    static final int L = 256;
    static final int M = 512;
    static final int N = 1023;
    static final int O = 273;
    static final int P = -1;
    static final String Q = "androidx.media.audio_attrs.FRAMEWORKS";
    static final String R = "androidx.media.audio_attrs.USAGE";
    static final String S = "androidx.media.audio_attrs.CONTENT_TYPE";
    static final String T = "androidx.media.audio_attrs.FLAGS";
    static final String U = "androidx.media.audio_attrs.LEGACY_STREAM_TYPE";

    /* renamed from: b  reason: collision with root package name */
    private static final String f1437b = "AudioAttributesCompat";

    /* renamed from: c  reason: collision with root package name */
    public static final int f1438c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f1439d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 4;
    public static final int m = 5;
    public static final int n = 6;
    public static final int o = 7;
    public static final int p = 8;
    public static final int q = 9;
    public static final int r = 10;
    public static final int s = 11;
    public static final int t = 12;
    public static final int u = 13;
    public static final int v = 14;
    private static final int w = 15;
    public static final int x = 16;
    private static final int y = 1;
    private static final int z = 2;

    /* renamed from: a  reason: collision with root package name */
    androidx.media.a f1440a;
    private static final SparseIntArray A = new SparseIntArray();
    private static final int[] C = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};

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

    /* loaded from: classes.dex */
    static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f1441a = 6;

        /* renamed from: b  reason: collision with root package name */
        public static final int f1442b = 7;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1443c = 9;

        /* renamed from: d  reason: collision with root package name */
        public static final int f1444d = 10;

        private a() {
        }
    }

    static {
        A.put(5, 1);
        A.put(6, 2);
        A.put(7, 2);
        A.put(8, 1);
        A.put(9, 1);
        A.put(10, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesCompat() {
    }

    static int a(int i2) {
        switch (i2) {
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

    @Nullable
    public static AudioAttributesCompat a(@NonNull Object obj) {
        if (Build.VERSION.SDK_INT < 21 || B) {
            return null;
        }
        androidx.media.b bVar = new androidx.media.b((AudioAttributes) obj);
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f1440a = bVar;
        return audioAttributesCompat;
    }

    public int b() {
        return this.f1440a.b();
    }

    int c() {
        return this.f1440a.c();
    }

    public int d() {
        return this.f1440a.d();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        androidx.media.a aVar = this.f1440a;
        if (aVar == null) {
            return audioAttributesCompat.f1440a == null;
        }
        return aVar.equals(audioAttributesCompat.f1440a);
    }

    public int f() {
        return this.f1440a.f();
    }

    public int g() {
        return this.f1440a.g();
    }

    public int getFlags() {
        return this.f1440a.getFlags();
    }

    @Nullable
    public Object h() {
        return this.f1440a.e();
    }

    public int hashCode() {
        return this.f1440a.hashCode();
    }

    public String toString() {
        return this.f1440a.toString();
    }

    AudioAttributesCompat(androidx.media.a aVar) {
        this.f1440a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(int i2) {
        switch (i2) {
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
                return "unknown usage " + i2;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private int f1445a;

        /* renamed from: b  reason: collision with root package name */
        private int f1446b;

        /* renamed from: c  reason: collision with root package name */
        private int f1447c;

        /* renamed from: d  reason: collision with root package name */
        private int f1448d;

        public b() {
            this.f1445a = 0;
            this.f1446b = 0;
            this.f1447c = 0;
            this.f1448d = -1;
        }

        public AudioAttributesCompat a() {
            androidx.media.a aVar;
            if (AudioAttributesCompat.B || Build.VERSION.SDK_INT < 21) {
                aVar = new c(this.f1446b, this.f1447c, this.f1445a, this.f1448d);
            } else {
                AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f1446b).setFlags(this.f1447c).setUsage(this.f1445a);
                int i = this.f1448d;
                if (i != -1) {
                    usage.setLegacyStreamType(i);
                }
                aVar = new androidx.media.b(usage.build(), this.f1448d);
            }
            return new AudioAttributesCompat(aVar);
        }

        public b b(int i) {
            this.f1447c = (i & AudioAttributesCompat.N) | this.f1447c;
            return this;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        b c(int i) {
            switch (i) {
                case 0:
                    this.f1446b = 1;
                    break;
                case 1:
                    this.f1446b = 4;
                    break;
                case 2:
                    this.f1446b = 4;
                    break;
                case 3:
                    this.f1446b = 2;
                    break;
                case 4:
                    this.f1446b = 4;
                    break;
                case 5:
                    this.f1446b = 4;
                    break;
                case 6:
                    this.f1446b = 1;
                    this.f1447c |= 4;
                    break;
                case 7:
                    this.f1447c = 1 | this.f1447c;
                    this.f1446b = 4;
                    break;
                case 8:
                    this.f1446b = 4;
                    break;
                case 9:
                    this.f1446b = 4;
                    break;
                case 10:
                    this.f1446b = 1;
                    break;
                default:
                    Log.e(AudioAttributesCompat.f1437b, "Invalid stream type " + i + " for AudioAttributesCompat");
                    break;
            }
            this.f1445a = AudioAttributesCompat.a(i);
            return this;
        }

        public b d(int i) {
            if (i != 10) {
                this.f1448d = i;
                return Build.VERSION.SDK_INT >= 21 ? c(i) : this;
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }

        public b e(int i) {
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
                    this.f1445a = i;
                    break;
                case 16:
                    if (!AudioAttributesCompat.B && Build.VERSION.SDK_INT > 25) {
                        this.f1445a = i;
                        break;
                    } else {
                        this.f1445a = 12;
                        break;
                    }
                default:
                    this.f1445a = 0;
                    break;
            }
            return this;
        }

        public b(AudioAttributesCompat audioAttributesCompat) {
            this.f1445a = 0;
            this.f1446b = 0;
            this.f1447c = 0;
            this.f1448d = -1;
            this.f1445a = audioAttributesCompat.d();
            this.f1446b = audioAttributesCompat.f();
            this.f1447c = audioAttributesCompat.getFlags();
            this.f1448d = audioAttributesCompat.c();
        }

        public b a(int i) {
            if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
                this.f1446b = i;
            } else {
                this.f1445a = 0;
            }
            return this;
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle a() {
        return this.f1440a.a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static AudioAttributesCompat a(Bundle bundle) {
        androidx.media.a aVar;
        if (Build.VERSION.SDK_INT >= 21) {
            aVar = androidx.media.b.a(bundle);
        } else {
            aVar = c.a(bundle);
        }
        if (aVar == null) {
            return null;
        }
        return new AudioAttributesCompat(aVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void a(boolean z2) {
        B = z2;
    }

    static int a(boolean z2, AudioAttributesCompat audioAttributesCompat) {
        return a(z2, audioAttributesCompat.getFlags(), audioAttributesCompat.d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(boolean z2, int i2, int i3) {
        if ((i2 & 1) == 1) {
            return z2 ? 1 : 7;
        }
        if ((i2 & 4) == 4) {
            return z2 ? 0 : 6;
        }
        switch (i3) {
            case 0:
                return z2 ? Integer.MIN_VALUE : 3;
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z2 ? 0 : 8;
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
                if (!z2) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i3 + " in audio attributes");
        }
    }
}
