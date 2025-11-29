package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULong.kt */
@JvmInline
/* loaded from: classes.dex */
public final class ULong implements Comparable<ULong> {
    @NotNull

    /* renamed from: a */
    public static final Companion f40213a = new Companion(null);

    /* renamed from: b */
    public final long f40214b;

    /* compiled from: ULong.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @PublishedApi
    public /* synthetic */ ULong(long j) {
        this.f40214b = j;
    }

    @InlineOnly
    /* renamed from: a */
    public static int m4362a(long j, long j2) {
        return UnsignedUtils.m4320a(j, j2);
    }

    /* renamed from: a */
    public static final /* synthetic */ ULong m4363a(long j) {
        return new ULong(j);
    }

    /* renamed from: a */
    public static boolean m4361a(long j, Object obj) {
        return (obj instanceof ULong) && j == ((ULong) obj).m4364a();
    }

    @PublishedApi
    /* renamed from: c */
    public static long m4359c(long j) {
        return j;
    }

    /* renamed from: d */
    public static int m4358d(long j) {
        return (int) (j ^ (j >>> 32));
    }

    @NotNull
    /* renamed from: e */
    public static String m4357e(long j) {
        return UnsignedUtils.m4322a(j);
    }

    /* renamed from: a */
    public final /* synthetic */ long m4364a() {
        return this.f40214b;
    }

    @InlineOnly
    /* renamed from: b */
    public final int m4360b(long j) {
        return m4362a(this.f40214b, j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ULong uLong) {
        return m4360b(uLong.m4364a());
    }

    public boolean equals(Object obj) {
        return m4361a(this.f40214b, obj);
    }

    public int hashCode() {
        return m4358d(this.f40214b);
    }

    @NotNull
    public String toString() {
        return m4357e(this.f40214b);
    }
}
