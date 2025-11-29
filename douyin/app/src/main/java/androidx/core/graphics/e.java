package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* compiled from: Insets.java */
/* loaded from: classes.dex */
public final class e {
    @NonNull
    public static final e e = new e(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f902a;

    /* renamed from: b  reason: collision with root package name */
    public final int f903b;

    /* renamed from: c  reason: collision with root package name */
    public final int f904c;

    /* renamed from: d  reason: collision with root package name */
    public final int f905d;

    private e(int i, int i2, int i3, int i4) {
        this.f902a = i;
        this.f903b = i2;
        this.f904c = i3;
        this.f905d = i4;
    }

    @NonNull
    public static e a(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return e;
        }
        return new e(i, i2, i3, i4);
    }

    @NonNull
    @Deprecated
    @RequiresApi(api = 29)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static e b(@NonNull Insets insets) {
        return a(insets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f905d == eVar.f905d && this.f902a == eVar.f902a && this.f904c == eVar.f904c && this.f903b == eVar.f903b;
    }

    public int hashCode() {
        return (((((this.f902a * 31) + this.f903b) * 31) + this.f904c) * 31) + this.f905d;
    }

    public String toString() {
        return "Insets{left=" + this.f902a + ", top=" + this.f903b + ", right=" + this.f904c + ", bottom=" + this.f905d + '}';
    }

    @NonNull
    public static e a(@NonNull Rect rect) {
        return a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NonNull
    @RequiresApi(api = 29)
    public static e a(@NonNull Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    @RequiresApi(api = 29)
    public Insets a() {
        return Insets.of(this.f902a, this.f903b, this.f904c, this.f905d);
    }
}
