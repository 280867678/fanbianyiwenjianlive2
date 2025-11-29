package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: AudioAttributesImplApi21.java */
@TargetApi(21)
/* loaded from: classes.dex */
class b implements a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f1476c = "AudioAttributesCompat21";

    /* renamed from: d  reason: collision with root package name */
    static Method f1477d;

    /* renamed from: a  reason: collision with root package name */
    AudioAttributes f1478a;

    /* renamed from: b  reason: collision with root package name */
    int f1479b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b() {
        this.f1479b = -1;
    }

    static Method h() {
        try {
            if (f1477d == null) {
                f1477d = AudioAttributes.class.getMethod("toLegacyStreamType", AudioAttributes.class);
            }
            return f1477d;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // androidx.media.a
    @NonNull
    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("androidx.media.audio_attrs.FRAMEWORKS", this.f1478a);
        int i = this.f1479b;
        if (i != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i);
        }
        return bundle;
    }

    @Override // androidx.media.a
    public int b() {
        int i = this.f1479b;
        if (i != -1) {
            return i;
        }
        Method h = h();
        if (h == null) {
            Log.w(f1476c, "No AudioAttributes#toLegacyStreamType() on API: " + Build.VERSION.SDK_INT);
            return -1;
        }
        try {
            return ((Integer) h.invoke(null, this.f1478a)).intValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w(f1476c, "getLegacyStreamType() failed on API: " + Build.VERSION.SDK_INT, e);
            return -1;
        }
    }

    @Override // androidx.media.a
    public int c() {
        return this.f1479b;
    }

    @Override // androidx.media.a
    public int d() {
        return this.f1478a.getUsage();
    }

    @Override // androidx.media.a
    public Object e() {
        return this.f1478a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f1478a.equals(((b) obj).f1478a);
    }

    @Override // androidx.media.a
    public int f() {
        return this.f1478a.getContentType();
    }

    @Override // androidx.media.a
    public int g() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f1478a.getVolumeControlStream();
        }
        return AudioAttributesCompat.a(true, getFlags(), d());
    }

    @Override // androidx.media.a
    public int getFlags() {
        return this.f1478a.getFlags();
    }

    public int hashCode() {
        return this.f1478a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f1478a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(AudioAttributes audioAttributes, int i) {
        this.f1479b = -1;
        this.f1478a = audioAttributes;
        this.f1479b = i;
    }

    public static a a(Bundle bundle) {
        AudioAttributes audioAttributes;
        if (bundle == null || (audioAttributes = (AudioAttributes) bundle.getParcelable("androidx.media.audio_attrs.FRAMEWORKS")) == null) {
            return null;
        }
        return new b(audioAttributes, bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }
}
