package kotlin;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UShort.kt */
@JvmInline
/* loaded from: classes.dex */
public final class UShort implements Comparable<UShort> {
    @NotNull

    /* renamed from: a */
    public static final Companion f40219a = new Companion(null);

    /* renamed from: b */
    public final short f40220b;

    /* compiled from: UShort.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @PublishedApi
    public /* synthetic */ UShort(short s) {
        this.f40220b = s;
    }

    @InlineOnly
    /* renamed from: a */
    public static int m4341a(short s, short s2) {
        return Intrinsics.m3936a(s & ISelectionInterface.HELD_NOTHING, s2 & ISelectionInterface.HELD_NOTHING);
    }

    /* renamed from: a */
    public static final /* synthetic */ UShort m4343a(short s) {
        return new UShort(s);
    }

    /* renamed from: a */
    public static boolean m4342a(short s, Object obj) {
        return (obj instanceof UShort) && s == ((UShort) obj).m4344a();
    }

    @PublishedApi
    /* renamed from: c */
    public static short m4339c(short s) {
        return s;
    }

    /* renamed from: d */
    public static int m4338d(short s) {
        return s;
    }

    @NotNull
    /* renamed from: e */
    public static String m4337e(short s) {
        return String.valueOf(s & ISelectionInterface.HELD_NOTHING);
    }

    /* renamed from: a */
    public final /* synthetic */ short m4344a() {
        return this.f40220b;
    }

    @InlineOnly
    /* renamed from: b */
    public final int m4340b(short s) {
        return m4341a(this.f40220b, s);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UShort uShort) {
        return m4340b(uShort.m4344a());
    }

    public boolean equals(Object obj) {
        return m4342a(this.f40220b, obj);
    }

    public int hashCode() {
        short s = this.f40220b;
        m4338d(s);
        return s;
    }

    @NotNull
    public String toString() {
        return m4337e(this.f40220b);
    }
}
