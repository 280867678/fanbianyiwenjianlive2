package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: UInt.kt */
@JvmInline
/* loaded from: classes.dex */
public final class UInt implements Comparable<UInt> {
    @NotNull

    /* renamed from: a */
    public static final Companion f40208a = new Companion(null);

    /* renamed from: b */
    public final int f40209b;

    /* compiled from: UInt.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @PublishedApi
    public /* synthetic */ UInt(int i) {
        this.f40209b = i;
    }

    @InlineOnly
    /* renamed from: a */
    public static int m4382a(int i, int i2) {
        return UnsignedUtils.m4323a(i, i2);
    }

    /* renamed from: a */
    public static final /* synthetic */ UInt m4383a(int i) {
        return new UInt(i);
    }

    /* renamed from: a */
    public static boolean m4381a(int i, Object obj) {
        return (obj instanceof UInt) && i == ((UInt) obj).m4384a();
    }

    @PublishedApi
    /* renamed from: c */
    public static int m4379c(int i) {
        return i;
    }

    /* renamed from: d */
    public static int m4378d(int i) {
        return i;
    }

    @NotNull
    /* renamed from: e */
    public static String m4377e(int i) {
        return String.valueOf(i & 4294967295L);
    }

    /* renamed from: a */
    public final /* synthetic */ int m4384a() {
        return this.f40209b;
    }

    @InlineOnly
    /* renamed from: b */
    public final int m4380b(int i) {
        return m4382a(this.f40209b, i);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UInt uInt) {
        return m4380b(uInt.m4384a());
    }

    public boolean equals(Object obj) {
        return m4381a(this.f40209b, obj);
    }

    public int hashCode() {
        int i = this.f40209b;
        m4378d(i);
        return i;
    }

    @NotNull
    public String toString() {
        return m4377e(this.f40209b);
    }
}
