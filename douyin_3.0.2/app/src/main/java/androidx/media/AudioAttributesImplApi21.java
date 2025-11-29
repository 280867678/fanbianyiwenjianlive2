package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@TargetApi(21)
/* renamed from: androidx.media.b */
/* loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: c */
    static Method f5850c = null;

    /* renamed from: d */
    private static final String f5851d = "AudioAttributesCompat21";

    /* renamed from: a */
    AudioAttributes f5852a;

    /* renamed from: b */
    int f5853b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21() {
        this.f5853b = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.f5853b = -1;
        this.f5852a = audioAttributes;
        this.f5853b = i;
    }

    /* renamed from: i */
    static Method m33176i() {
        try {
            if (f5850c == null) {
                f5850c = AudioAttributes.class.getMethod("toLegacyStreamType", AudioAttributes.class);
            }
            return f5850c;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: a */
    public Object mo33175a() {
        return this.f5852a;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: b */
    public int mo33173b() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f5852a.getVolumeControlStream();
        }
        return AudioAttributesCompat.m33288a(true, mo33168g(), mo33169f());
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: c */
    public int mo33172c() {
        int i = this.f5853b;
        if (i != -1) {
            return i;
        }
        Method i2 = m33176i();
        if (i2 == null) {
            Log.w(f5851d, "No AudioAttributes#toLegacyStreamType() on API: " + Build.VERSION.SDK_INT);
            return -1;
        }
        try {
            return ((Integer) i2.invoke(null, this.f5852a)).intValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w(f5851d, "getLegacyStreamType() failed on API: " + Build.VERSION.SDK_INT, e);
            return -1;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: d */
    public int mo33171d() {
        return this.f5853b;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: e */
    public int mo33170e() {
        return this.f5852a.getContentType();
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: f */
    public int mo33169f() {
        return this.f5852a.getUsage();
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: g */
    public int mo33168g() {
        return this.f5852a.getFlags();
    }

    @Override // androidx.media.AudioAttributesImpl
    @NonNull
    /* renamed from: h */
    public Bundle mo33167h() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("androidx.media.audio_attrs.FRAMEWORKS", this.f5852a);
        int i = this.f5853b;
        if (i != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i);
        }
        return bundle;
    }

    public int hashCode() {
        return this.f5852a.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f5852a.equals(((AudioAttributesImplApi21) obj).f5852a);
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f5852a;
    }

    /* renamed from: a */
    public static AudioAttributesImpl m33177a(Bundle bundle) {
        AudioAttributes audioAttributes;
        if (bundle == null || (audioAttributes = (AudioAttributes) bundle.getParcelable("androidx.media.audio_attrs.FRAMEWORKS")) == null) {
            return null;
        }
        return new AudioAttributesImplApi21(audioAttributes, bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }
}
