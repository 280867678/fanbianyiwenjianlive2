package androidx.media;

import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.media.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class VolumeProviderCompat {
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f1471a;

    /* renamed from: b  reason: collision with root package name */
    private final int f1472b;

    /* renamed from: c  reason: collision with root package name */
    private int f1473c;

    /* renamed from: d  reason: collision with root package name */
    private b f1474d;
    private Object e;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface ControlType {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements m.b {
        a() {
        }

        @Override // androidx.media.m.b
        public void a(int i) {
            VolumeProviderCompat.this.b(i);
        }

        @Override // androidx.media.m.b
        public void b(int i) {
            VolumeProviderCompat.this.a(i);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract void onVolumeChanged(VolumeProviderCompat volumeProviderCompat);
    }

    public VolumeProviderCompat(int i, int i2, int i3) {
        this.f1471a = i;
        this.f1472b = i2;
        this.f1473c = i3;
    }

    public final int a() {
        return this.f1473c;
    }

    public void a(int i) {
    }

    public final int b() {
        return this.f1472b;
    }

    public void b(int i) {
    }

    public final int c() {
        return this.f1471a;
    }

    public Object d() {
        if (this.e == null && Build.VERSION.SDK_INT >= 21) {
            this.e = m.a(this.f1471a, this.f1472b, this.f1473c, new a());
        }
        return this.e;
    }

    public void a(b bVar) {
        this.f1474d = bVar;
    }

    public final void c(int i) {
        this.f1473c = i;
        Object d2 = d();
        if (d2 != null && Build.VERSION.SDK_INT >= 21) {
            m.a(d2, i);
        }
        b bVar = this.f1474d;
        if (bVar != null) {
            bVar.onVolumeChanged(this);
        }
    }
}
