package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi21;
import androidx.media.AudioAttributesImplApi26;
import androidx.media.AudioAttributesImplBase;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements VersionedParcelable {

    /* renamed from: b */
    public static boolean f4755b;

    /* renamed from: d */
    public AudioAttributesImpl f4757d;

    /* renamed from: a */
    public static final SparseIntArray f4754a = new SparseIntArray();

    /* renamed from: c */
    public static final int[] f4756c = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AttributeContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AttributeUsage {
    }

    /* loaded from: classes.dex */
    static abstract class AudioManagerHidden {
    }

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        public final AudioAttributesImpl.Builder f4758a;

        public Builder() {
            if (AudioAttributesCompat.f4755b) {
                this.f4758a = new AudioAttributesImplBase.Builder();
                return;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                this.f4758a = new AudioAttributesImplApi26.Builder();
            } else if (i >= 21) {
                this.f4758a = new AudioAttributesImplApi21.Builder();
            } else {
                this.f4758a = new AudioAttributesImplBase.Builder();
            }
        }

        /* renamed from: a */
        public AudioAttributesCompat m38094a() {
            return new AudioAttributesCompat(this.f4758a.build());
        }

        /* renamed from: b */
        public Builder m38092b(int i) {
            this.f4758a.mo38084a(i);
            return this;
        }

        /* renamed from: a */
        public Builder m38093a(int i) {
            this.f4758a.mo38083b(i);
            return this;
        }
    }

    static {
        f4754a.put(5, 1);
        f4754a.put(6, 2);
        f4754a.put(7, 2);
        f4754a.put(8, 1);
        f4754a.put(9, 1);
        f4754a.put(10, 1);
    }

    public AudioAttributesCompat() {
    }

    /* renamed from: a */
    public int m38098a() {
        return this.f4757d.mo38089a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f4757d;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f4757d == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f4757d);
    }

    public int hashCode() {
        return this.f4757d.hashCode();
    }

    public String toString() {
        return this.f4757d.toString();
    }

    public AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f4757d = audioAttributesImpl;
    }

    @Nullable
    /* renamed from: a */
    public static AudioAttributesCompat m38096a(@NonNull Object obj) {
        if (f4755b) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
        }
        if (i >= 21) {
            return new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes) obj));
        }
        return null;
    }

    /* renamed from: a */
    public static String m38097a(int i) {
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

    /* renamed from: a */
    public static int m38095a(boolean z, int i, int i2) {
        if ((i & 1) == 1) {
            return z ? 1 : 7;
        }
        if ((i & 4) == 4) {
            return z ? 0 : 6;
        }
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
