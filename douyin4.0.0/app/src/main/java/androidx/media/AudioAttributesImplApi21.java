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
    static Method f7293c = null;

    /* renamed from: d */
    private static final String f7294d = "AudioAttributesCompat21";

    /* renamed from: a */
    AudioAttributes f7295a;

    /* renamed from: b */
    int f7296b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21() {
        this.f7296b = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i) {
        this.f7296b = -1;
        this.f7295a = audioAttributes;
        this.f7296b = i;
    }

    /* renamed from: i */
    static Method m36874i() {
        try {
            if (f7293c == null) {
                f7293c = AudioAttributes.class.getMethod("toLegacyStreamType", AudioAttributes.class);
            }
            return f7293c;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: a */
    public Object mo36873a() {
        return this.f7295a;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: b */
    public int mo36871b() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f7295a.getVolumeControlStream();
        }
        return AudioAttributesCompat.m36986a(true, mo36866g(), mo36867f());
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: c */
    public int mo36870c() {
        int i = this.f7296b;
        if (i != -1) {
            return i;
        }
        Method i2 = m36874i();
        if (i2 == null) {
            Log.w(f7294d, "No AudioAttributes#toLegacyStreamType() on API: " + Build.VERSION.SDK_INT);
            return -1;
        }
        try {
            return ((Integer) i2.invoke(null, this.f7295a)).intValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w(f7294d, "getLegacyStreamType() failed on API: " + Build.VERSION.SDK_INT, e);
            return -1;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: d */
    public int mo36869d() {
        return this.f7296b;
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: e */
    public int mo36868e() {
        return this.f7295a.getContentType();
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: f */
    public int mo36867f() {
        return this.f7295a.getUsage();
    }

    @Override // androidx.media.AudioAttributesImpl
    /* renamed from: g */
    public int mo36866g() {
        return this.f7295a.getFlags();
    }

    @Override // androidx.media.AudioAttributesImpl
    @NonNull
    /* renamed from: h */
    public Bundle mo36865h() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("androidx.media.audio_attrs.FRAMEWORKS", this.f7295a);
        int i = this.f7296b;
        if (i != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i);
        }
        return bundle;
    }

    public int hashCode() {
        return this.f7295a.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f7295a.equals(((AudioAttributesImplApi21) obj).f7295a);
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f7295a;
    }

    /* renamed from: a */
    public static AudioAttributesImpl m36875a(Bundle bundle) {
        AudioAttributes audioAttributes;
        if (bundle == null || (audioAttributes = (AudioAttributes) bundle.getParcelable("androidx.media.audio_attrs.FRAMEWORKS")) == null) {
            return null;
        }
        return new AudioAttributesImplApi21(audioAttributes, bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }
}
