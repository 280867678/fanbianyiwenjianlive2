package kotlin;

import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KotlinVersion.kt */
/* loaded from: classes.dex */
public final class KotlinVersion implements Comparable<KotlinVersion> {

    /* renamed from: c */
    public final int f40174c;

    /* renamed from: d */
    public final int f40175d;

    /* renamed from: e */
    public final int f40176e;

    /* renamed from: f */
    public final int f40177f;
    @NotNull

    /* renamed from: b */
    public static final Companion f40173b = new Companion(null);
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public static final KotlinVersion f40172a = KotlinVersionCurrentValue.m4425a();

    /* compiled from: KotlinVersion.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public KotlinVersion(int i, int i2, int i3) {
        this.f40175d = i;
        this.f40176e = i2;
        this.f40177f = i3;
        this.f40174c = m4427a(this.f40175d, this.f40176e, this.f40177f);
    }

    /* renamed from: a */
    public final int m4427a(int i, int i2, int i3) {
        if (i >= 0 && 255 >= i && i2 >= 0 && 255 >= i2 && i3 >= 0 && 255 >= i3) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KotlinVersion)) {
            obj = null;
        }
        KotlinVersion kotlinVersion = (KotlinVersion) obj;
        return kotlinVersion != null && this.f40174c == kotlinVersion.f40174c;
    }

    public int hashCode() {
        return this.f40174c;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f40175d);
        sb.append('.');
        sb.append(this.f40176e);
        sb.append('.');
        sb.append(this.f40177f);
        return sb.toString();
    }

    /* renamed from: a */
    public int compareTo(@NotNull KotlinVersion other) {
        Intrinsics.m3923c(other, "other");
        return this.f40174c - other.f40174c;
    }
}
