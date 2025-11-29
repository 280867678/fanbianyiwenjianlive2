package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UByte.kt */
@JvmInline
/* loaded from: classes.dex */
public final class UByte implements Comparable<UByte> {
    @NotNull

    /* renamed from: a */
    public static final Companion f40203a = new Companion(null);

    /* renamed from: b */
    public final byte f40204b;

    /* compiled from: UByte.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @PublishedApi
    public /* synthetic */ UByte(byte b) {
        this.f40204b = b;
    }

    @InlineOnly
    /* renamed from: a */
    public static int m4402a(byte b, byte b2) {
        return Intrinsics.m3936a(b & 255, b2 & 255);
    }

    /* renamed from: a */
    public static final /* synthetic */ UByte m4403a(byte b) {
        return new UByte(b);
    }

    /* renamed from: a */
    public static boolean m4401a(byte b, Object obj) {
        return (obj instanceof UByte) && b == ((UByte) obj).m4404a();
    }

    @PublishedApi
    /* renamed from: c */
    public static byte m4399c(byte b) {
        return b;
    }

    /* renamed from: d */
    public static int m4398d(byte b) {
        return b;
    }

    @NotNull
    /* renamed from: e */
    public static String m4397e(byte b) {
        return String.valueOf(b & 255);
    }

    /* renamed from: a */
    public final /* synthetic */ byte m4404a() {
        return this.f40204b;
    }

    @InlineOnly
    /* renamed from: b */
    public final int m4400b(byte b) {
        return m4402a(this.f40204b, b);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return m4400b(uByte.m4404a());
    }

    public boolean equals(Object obj) {
        return m4401a(this.f40204b, obj);
    }

    public int hashCode() {
        byte b = this.f40204b;
        m4398d(b);
        return b;
    }

    @NotNull
    public String toString() {
        return m4397e(this.f40204b);
    }
}
