package androidx.media;

import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.media.VolumeProviderCompatApi21;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class VolumeProviderCompat {

    /* renamed from: a */
    public static final int f7278a = 0;

    /* renamed from: b */
    public static final int f7279b = 1;

    /* renamed from: c */
    public static final int f7280c = 2;

    /* renamed from: d */
    private final int f7281d;

    /* renamed from: e */
    private final int f7282e;

    /* renamed from: f */
    private int f7283f;

    /* renamed from: g */
    private AbstractC0891a f7284g;

    /* renamed from: h */
    private Object f7285h;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface ControlType {
    }

    /* renamed from: androidx.media.VolumeProviderCompat$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0891a {
        public abstract void onVolumeChanged(VolumeProviderCompat volumeProviderCompat);
    }

    /* renamed from: b */
    public void m36895b(int i) {
    }

    /* renamed from: c */
    public void m36893c(int i) {
    }

    public VolumeProviderCompat(int i, int i2, int i3) {
        this.f7281d = i;
        this.f7282e = i2;
        this.f7283f = i3;
    }

    /* renamed from: a */
    public final int m36899a() {
        return this.f7283f;
    }

    /* renamed from: b */
    public final int m36896b() {
        return this.f7281d;
    }

    /* renamed from: c */
    public final int m36894c() {
        return this.f7282e;
    }

    /* renamed from: a */
    public final void m36898a(int i) {
        this.f7283f = i;
        Object d = m36892d();
        if (d != null && Build.VERSION.SDK_INT >= 21) {
            VolumeProviderCompatApi21.m36828a(d, i);
        }
        AbstractC0891a aVar = this.f7284g;
        if (aVar != null) {
            aVar.onVolumeChanged(this);
        }
    }

    /* renamed from: a */
    public void m36897a(AbstractC0891a aVar) {
        this.f7284g = aVar;
    }

    /* renamed from: d */
    public Object m36892d() {
        if (this.f7285h == null && Build.VERSION.SDK_INT >= 21) {
            this.f7285h = VolumeProviderCompatApi21.m36829a(this.f7281d, this.f7282e, this.f7283f, new VolumeProviderCompatApi21.AbstractC0909a() { // from class: androidx.media.VolumeProviderCompat.1
                @Override // androidx.media.VolumeProviderCompatApi21.AbstractC0909a
                /* renamed from: a */
                public void mo36827a(int i) {
                    VolumeProviderCompat.this.m36895b(i);
                }

                @Override // androidx.media.VolumeProviderCompatApi21.AbstractC0909a
                /* renamed from: b */
                public void mo36826b(int i) {
                    VolumeProviderCompat.this.m36893c(i);
                }
            });
        }
        return this.f7285h;
    }
}
