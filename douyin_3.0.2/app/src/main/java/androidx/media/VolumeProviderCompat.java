package androidx.media;

import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.media.VolumeProviderCompatApi21;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class VolumeProviderCompat {

    /* renamed from: a */
    public static final int f5835a = 0;

    /* renamed from: b */
    public static final int f5836b = 1;

    /* renamed from: c */
    public static final int f5837c = 2;

    /* renamed from: d */
    private final int f5838d;

    /* renamed from: e */
    private final int f5839e;

    /* renamed from: f */
    private int f5840f;

    /* renamed from: g */
    private AbstractC0765a f5841g;

    /* renamed from: h */
    private Object f5842h;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface ControlType {
    }

    /* renamed from: androidx.media.VolumeProviderCompat$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0765a {
        public abstract void onVolumeChanged(VolumeProviderCompat volumeProviderCompat);
    }

    /* renamed from: b */
    public void m33197b(int i) {
    }

    /* renamed from: c */
    public void m33195c(int i) {
    }

    public VolumeProviderCompat(int i, int i2, int i3) {
        this.f5838d = i;
        this.f5839e = i2;
        this.f5840f = i3;
    }

    /* renamed from: a */
    public final int m33201a() {
        return this.f5840f;
    }

    /* renamed from: b */
    public final int m33198b() {
        return this.f5838d;
    }

    /* renamed from: c */
    public final int m33196c() {
        return this.f5839e;
    }

    /* renamed from: a */
    public final void m33200a(int i) {
        this.f5840f = i;
        Object d = m33194d();
        if (d != null && Build.VERSION.SDK_INT >= 21) {
            VolumeProviderCompatApi21.m33130a(d, i);
        }
        AbstractC0765a aVar = this.f5841g;
        if (aVar != null) {
            aVar.onVolumeChanged(this);
        }
    }

    /* renamed from: a */
    public void m33199a(AbstractC0765a aVar) {
        this.f5841g = aVar;
    }

    /* renamed from: d */
    public Object m33194d() {
        if (this.f5842h == null && Build.VERSION.SDK_INT >= 21) {
            this.f5842h = VolumeProviderCompatApi21.m33131a(this.f5838d, this.f5839e, this.f5840f, new VolumeProviderCompatApi21.AbstractC0783a() { // from class: androidx.media.VolumeProviderCompat.1
                @Override // androidx.media.VolumeProviderCompatApi21.AbstractC0783a
                /* renamed from: a */
                public void mo33129a(int i) {
                    VolumeProviderCompat.this.m33197b(i);
                }

                @Override // androidx.media.VolumeProviderCompatApi21.AbstractC0783a
                /* renamed from: b */
                public void mo33128b(int i) {
                    VolumeProviderCompat.this.m33195c(i);
                }
            });
        }
        return this.f5842h;
    }
}
