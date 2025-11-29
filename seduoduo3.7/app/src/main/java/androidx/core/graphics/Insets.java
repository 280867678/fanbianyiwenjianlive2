package androidx.core.graphics;

import android.graphics.Rect;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class Insets {
    @NonNull

    /* renamed from: a */
    public static final Insets f3262a = new Insets(0, 0, 0, 0);

    /* renamed from: b */
    public final int f3263b;

    /* renamed from: c */
    public final int f3264c;

    /* renamed from: d */
    public final int f3265d;

    /* renamed from: e */
    public final int f3266e;

    public Insets(int i, int i2, int i3, int i4) {
        this.f3263b = i;
        this.f3264c = i2;
        this.f3265d = i3;
        this.f3266e = i4;
    }

    @NonNull
    /* renamed from: a */
    public static Insets m40044a(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return f3262a;
        }
        return new Insets(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Insets.class != obj.getClass()) {
            return false;
        }
        Insets insets = (Insets) obj;
        return this.f3266e == insets.f3266e && this.f3263b == insets.f3263b && this.f3265d == insets.f3265d && this.f3264c == insets.f3264c;
    }

    public int hashCode() {
        return (((((this.f3263b * 31) + this.f3264c) * 31) + this.f3265d) * 31) + this.f3266e;
    }

    public String toString() {
        return "Insets{left=" + this.f3263b + ", top=" + this.f3264c + ", right=" + this.f3265d + ", bottom=" + this.f3266e + '}';
    }

    @NonNull
    /* renamed from: a */
    public static Insets m40042a(@NonNull Rect rect) {
        return m40044a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NonNull
    /* renamed from: a */
    public static Insets m40041a(@NonNull Insets insets, @NonNull Insets insets2) {
        return m40044a(Math.max(insets.f3263b, insets2.f3263b), Math.max(insets.f3264c, insets2.f3264c), Math.max(insets.f3265d, insets2.f3265d), Math.max(insets.f3266e, insets2.f3266e));
    }

    @NonNull
    /* renamed from: a */
    public static Insets m40043a(@NonNull android.graphics.Insets insets) {
        return m40044a(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    /* renamed from: a */
    public android.graphics.Insets m40045a() {
        return android.graphics.Insets.of(this.f3263b, this.f3264c, this.f3265d, this.f3266e);
    }
}
