package androidx.core.graphics;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.graphics.e */
/* loaded from: classes.dex */
public final class Insets {
    @NonNull

    /* renamed from: a */
    public static final Insets f4806a = new Insets(0, 0, 0, 0);

    /* renamed from: b */
    public final int f4807b;

    /* renamed from: c */
    public final int f4808c;

    /* renamed from: d */
    public final int f4809d;

    /* renamed from: e */
    public final int f4810e;

    private Insets(int i, int i2, int i3, int i4) {
        this.f4807b = i;
        this.f4808c = i2;
        this.f4809d = i3;
        this.f4810e = i4;
    }

    @NonNull
    /* renamed from: a */
    public static Insets m39440a(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return f4806a;
        }
        return new Insets(i, i2, i3, i4);
    }

    @NonNull
    /* renamed from: a */
    public static Insets m39438a(@NonNull Rect rect) {
        return m39440a(rect.left, rect.top, rect.right, rect.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Insets eVar = (Insets) obj;
        return this.f4810e == eVar.f4810e && this.f4807b == eVar.f4807b && this.f4809d == eVar.f4809d && this.f4808c == eVar.f4808c;
    }

    public int hashCode() {
        return (((((this.f4807b * 31) + this.f4808c) * 31) + this.f4809d) * 31) + this.f4810e;
    }

    public String toString() {
        return "Insets{left=" + this.f4807b + ", top=" + this.f4808c + ", right=" + this.f4809d + ", bottom=" + this.f4810e + '}';
    }

    @NonNull
    @Deprecated
    @RequiresApi(api = 29)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Insets m39439a(@NonNull android.graphics.Insets insets) {
        return m39437b(insets);
    }

    @NonNull
    @RequiresApi(api = 29)
    /* renamed from: b */
    public static Insets m39437b(@NonNull android.graphics.Insets insets) {
        return m39440a(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    @RequiresApi(api = 29)
    /* renamed from: a */
    public android.graphics.Insets m39441a() {
        return android.graphics.Insets.of(this.f4807b, this.f4808c, this.f4809d, this.f4810e);
    }
}
