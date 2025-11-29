package androidx.media;

import android.media.VolumeProvider;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class VolumeProviderCompat {

    /* renamed from: a */
    public final int f4869a;

    /* renamed from: b */
    public final int f4870b;

    /* renamed from: c */
    public final String f4871c;

    /* renamed from: d */
    public int f4872d;

    /* renamed from: e */
    public Callback f4873e;

    /* renamed from: f */
    public VolumeProvider f4874f;

    /* loaded from: classes.dex */
    public static abstract class Callback {
        public abstract void onVolumeChanged(VolumeProviderCompat volumeProviderCompat);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ControlType {
    }

    /* renamed from: a */
    public final int m38022a() {
        return this.f4872d;
    }

    /* renamed from: a */
    public void m38021a(int i) {
    }

    /* renamed from: b */
    public final int m38019b() {
        return this.f4870b;
    }

    /* renamed from: b */
    public void m38018b(int i) {
    }

    /* renamed from: c */
    public final int m38017c() {
        return this.f4869a;
    }

    /* renamed from: d */
    public Object m38016d() {
        if (this.f4874f == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.f4874f = new VolumeProvider(this.f4869a, this.f4870b, this.f4872d, this.f4871c) { // from class: androidx.media.VolumeProviderCompat.1
                    @Override // android.media.VolumeProvider
                    public void onAdjustVolume(int i2) {
                        VolumeProviderCompat.this.m38021a(i2);
                    }

                    @Override // android.media.VolumeProvider
                    public void onSetVolumeTo(int i2) {
                        VolumeProviderCompat.this.m38018b(i2);
                    }
                };
            } else if (i >= 21) {
                this.f4874f = new VolumeProvider(this.f4869a, this.f4870b, this.f4872d) { // from class: androidx.media.VolumeProviderCompat.2
                    @Override // android.media.VolumeProvider
                    public void onAdjustVolume(int i2) {
                        VolumeProviderCompat.this.m38021a(i2);
                    }

                    @Override // android.media.VolumeProvider
                    public void onSetVolumeTo(int i2) {
                        VolumeProviderCompat.this.m38018b(i2);
                    }
                };
            }
        }
        return this.f4874f;
    }

    /* renamed from: a */
    public void m38020a(Callback callback) {
        this.f4873e = callback;
    }
}
