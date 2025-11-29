package kotlin;

import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;

/* compiled from: UByte.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087@\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001iB\u0014\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\fø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0000H\u0097\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0000H\u0087\nø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0005J\u001b\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u000fJ\u001b\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0012J\u001b\u0010\u001b\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\u001b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b \u0010\u0018J\u001a\u0010!\u001a\u00020\"2\b\u0010\t\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\u00020\u0000H\u0087\nø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010\u0005J\u0016\u0010+\u001a\u00020\u0000H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b,\u0010\u0005J\u001b\u0010-\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b.\u0010\u000fJ\u001b\u0010-\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b/\u0010\u0012J\u001b\u0010-\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b0\u0010\u001fJ\u001b\u0010-\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b1\u0010\u0018J\u001b\u00102\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\fø\u0001\u0000¢\u0006\u0004\b3\u0010\u000bJ\u001b\u00104\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b5\u0010\u000fJ\u001b\u00104\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b6\u0010\u0012J\u001b\u00104\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b7\u0010\u001fJ\u001b\u00104\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\b8\u0010\u0018J\u001b\u00109\u001a\u00020:2\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b>\u0010\u000fJ\u001b\u0010=\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\b?\u0010\u0012J\u001b\u0010=\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\b@\u0010\u001fJ\u001b\u0010=\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\bA\u0010\u0018J\u001b\u0010B\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\bC\u0010\u000fJ\u001b\u0010B\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0010H\u0087\nø\u0001\u0000¢\u0006\u0004\bD\u0010\u0012J\u001b\u0010B\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013H\u0087\nø\u0001\u0000¢\u0006\u0004\bE\u0010\u001fJ\u001b\u0010B\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0016H\u0087\nø\u0001\u0000¢\u0006\u0004\bF\u0010\u0018J\u0010\u0010G\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\bH\u0010\u0005J\u0010\u0010I\u001a\u00020JH\u0087\b¢\u0006\u0004\bK\u0010LJ\u0010\u0010M\u001a\u00020NH\u0087\b¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\rH\u0087\b¢\u0006\u0004\bR\u0010(J\u0010\u0010S\u001a\u00020TH\u0087\b¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020XH\u0087\b¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u0016\u0010_\u001a\u00020\u0000H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b`\u0010\u0005J\u0016\u0010a\u001a\u00020\u0010H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bb\u0010(J\u0016\u0010c\u001a\u00020\u0013H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bd\u0010VJ\u0016\u0010e\u001a\u00020\u0016H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bf\u0010ZJ\u001b\u0010g\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\fø\u0001\u0000¢\u0006\u0004\bh\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006j"}, d2 = {"Lkotlin/UByte;", "", "data", "", "constructor-impl", "(B)B", "getData$annotations", "()V", "and", "other", "and-7apg3OU", "(BB)B", "compareTo", "", "compareTo-7apg3OU", "(BB)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(BI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(BJ)I", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(BS)I", "dec", "dec-w2LRezQ", TtmlNode.TAG_DIV, "div-7apg3OU", "div-WZ4Q5Ns", "div-VKZWuLQ", "(BJ)J", "div-xj2QHRw", "equals", "", "", "equals-impl", "(BLjava/lang/Object;)Z", TTDownloadField.TT_HASHCODE, "hashCode-impl", "(B)I", "inc", "inc-w2LRezQ", "inv", "inv-w2LRezQ", "minus", "minus-7apg3OU", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "minus-xj2QHRw", "or", "or-7apg3OU", "plus", "plus-7apg3OU", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "plus-xj2QHRw", "rangeTo", "Lkotlin/ranges/UIntRange;", "rangeTo-7apg3OU", "(BB)Lkotlin/ranges/UIntRange;", "rem", "rem-7apg3OU", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "rem-xj2QHRw", "times", "times-7apg3OU", "times-WZ4Q5Ns", "times-VKZWuLQ", "times-xj2QHRw", "toByte", "toByte-impl", "toDouble", "", "toDouble-impl", "(B)D", "toFloat", "", "toFloat-impl", "(B)F", "toInt", "toInt-impl", "toLong", "", "toLong-impl", "(B)J", "toShort", "", "toShort-impl", "(B)S", "toString", "", "toString-impl", "(B)Ljava/lang/String;", "toUByte", "toUByte-w2LRezQ", "toUInt", "toUInt-pVg5ArA", "toULong", "toULong-s-VKNKU", "toUShort", "toUShort-Mh2AYeg", "xor", "xor-7apg3OU", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes5.dex */
public final class UByte implements Comparable<UByte> {
    public static final Companion Companion = new Companion(null);
    public static final byte MAX_VALUE = -1;
    public static final byte MIN_VALUE = 0;
    public static final int SIZE_BITS = 8;
    public static final int SIZE_BYTES = 1;
    private final byte data;

    /* renamed from: box-impl */
    public static final /* synthetic */ UByte m2421boximpl(byte b2) {
        return new UByte(b2);
    }

    /* renamed from: compareTo-7apg3OU */
    private int m2422compareTo7apg3OU(byte b2) {
        return m2423compareTo7apg3OU(this.data, b2);
    }

    /* renamed from: constructor-impl */
    public static byte m2427constructorimpl(byte b2) {
        return b2;
    }

    /* renamed from: equals-impl */
    public static boolean m2433equalsimpl(byte b2, Object obj) {
        return (obj instanceof UByte) && b2 == ((UByte) obj).m2468unboximpl();
    }

    /* renamed from: equals-impl0 */
    public static final boolean m2434equalsimpl0(byte b2, byte b3) {
        return b2 == b3;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: hashCode-impl */
    public static int m2435hashCodeimpl(byte b2) {
        return b2;
    }

    /* renamed from: toByte-impl */
    private static final byte m2456toByteimpl(byte b2) {
        return b2;
    }

    /* renamed from: toDouble-impl */
    private static final double m2457toDoubleimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toFloat-impl */
    private static final float m2458toFloatimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toInt-impl */
    private static final int m2459toIntimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toLong-impl */
    private static final long m2460toLongimpl(byte b2) {
        return b2 & 255;
    }

    /* renamed from: toShort-impl */
    private static final short m2461toShortimpl(byte b2) {
        return (short) (b2 & 255);
    }

    /* renamed from: toUByte-w2LRezQ */
    private static final byte m2463toUBytew2LRezQ(byte b2) {
        return b2;
    }

    public boolean equals(Object obj) {
        return m2433equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m2435hashCodeimpl(this.data);
    }

    public String toString() {
        return m2462toStringimpl(this.data);
    }

    /* renamed from: unbox-impl */
    public final /* synthetic */ byte m2468unboximpl() {
        return this.data;
    }

    private /* synthetic */ UByte(byte b2) {
        this.data = b2;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return m2422compareTo7apg3OU(uByte.m2468unboximpl());
    }

    /* compiled from: UByte.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u0004X\u0086Tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u00020\u0004X\u0086Tø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\n"}, d2 = {"Lkotlin/UByte$Companion;", "", "()V", "MAX_VALUE", "Lkotlin/UByte;", "B", "MIN_VALUE", "SIZE_BITS", "", "SIZE_BYTES", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: compareTo-7apg3OU */
    private static int m2423compareTo7apg3OU(byte b2, byte b3) {
        return Intrinsics.compare(b2 & 255, b3 & 255);
    }

    /* renamed from: compareTo-xj2QHRw */
    private static final int m2426compareToxj2QHRw(byte b2, short s) {
        return Intrinsics.compare(b2 & 255, s & UShort.MAX_VALUE);
    }

    /* renamed from: compareTo-WZ4Q5Ns */
    private static final int m2425compareToWZ4Q5Ns(byte b2, int i) {
        return UnsignedKt.uintCompare(UInt.m2496constructorimpl(b2 & 255), i);
    }

    /* renamed from: compareTo-VKZWuLQ */
    private static final int m2424compareToVKZWuLQ(byte b2, long j) {
        return UnsignedKt.ulongCompare(ULong.m2567constructorimpl(b2 & 255), j);
    }

    /* renamed from: plus-7apg3OU */
    private static final int m2443plus7apg3OU(byte b2, byte b3) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) + UInt.m2496constructorimpl(b3 & 255));
    }

    /* renamed from: plus-xj2QHRw */
    private static final int m2446plusxj2QHRw(byte b2, short s) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) + UInt.m2496constructorimpl(s & UShort.MAX_VALUE));
    }

    /* renamed from: plus-WZ4Q5Ns */
    private static final int m2445plusWZ4Q5Ns(byte b2, int i) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) + i);
    }

    /* renamed from: plus-VKZWuLQ */
    private static final long m2444plusVKZWuLQ(byte b2, long j) {
        return ULong.m2567constructorimpl(ULong.m2567constructorimpl(b2 & 255) + j);
    }

    /* renamed from: minus-7apg3OU */
    private static final int m2438minus7apg3OU(byte b2, byte b3) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) - UInt.m2496constructorimpl(b3 & 255));
    }

    /* renamed from: minus-xj2QHRw */
    private static final int m2441minusxj2QHRw(byte b2, short s) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) - UInt.m2496constructorimpl(s & UShort.MAX_VALUE));
    }

    /* renamed from: minus-WZ4Q5Ns */
    private static final int m2440minusWZ4Q5Ns(byte b2, int i) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) - i);
    }

    /* renamed from: minus-VKZWuLQ */
    private static final long m2439minusVKZWuLQ(byte b2, long j) {
        return ULong.m2567constructorimpl(ULong.m2567constructorimpl(b2 & 255) - j);
    }

    /* renamed from: times-7apg3OU */
    private static final int m2452times7apg3OU(byte b2, byte b3) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) * UInt.m2496constructorimpl(b3 & 255));
    }

    /* renamed from: times-xj2QHRw */
    private static final int m2455timesxj2QHRw(byte b2, short s) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) * UInt.m2496constructorimpl(s & UShort.MAX_VALUE));
    }

    /* renamed from: times-WZ4Q5Ns */
    private static final int m2454timesWZ4Q5Ns(byte b2, int i) {
        return UInt.m2496constructorimpl(UInt.m2496constructorimpl(b2 & 255) * i);
    }

    /* renamed from: times-VKZWuLQ */
    private static final long m2453timesVKZWuLQ(byte b2, long j) {
        return ULong.m2567constructorimpl(ULong.m2567constructorimpl(b2 & 255) * j);
    }

    /* renamed from: div-7apg3OU */
    private static final int m2429div7apg3OU(byte b2, byte b3) {
        return UnsignedKt.m2728uintDivideJ1ME1BU(UInt.m2496constructorimpl(b2 & 255), UInt.m2496constructorimpl(b3 & 255));
    }

    /* renamed from: div-xj2QHRw */
    private static final int m2432divxj2QHRw(byte b2, short s) {
        return UnsignedKt.m2728uintDivideJ1ME1BU(UInt.m2496constructorimpl(b2 & 255), UInt.m2496constructorimpl(s & UShort.MAX_VALUE));
    }

    /* renamed from: div-WZ4Q5Ns */
    private static final int m2431divWZ4Q5Ns(byte b2, int i) {
        return UnsignedKt.m2728uintDivideJ1ME1BU(UInt.m2496constructorimpl(b2 & 255), i);
    }

    /* renamed from: div-VKZWuLQ */
    private static final long m2430divVKZWuLQ(byte b2, long j) {
        return UnsignedKt.m2730ulongDivideeb3DHEI(ULong.m2567constructorimpl(b2 & 255), j);
    }

    /* renamed from: rem-7apg3OU */
    private static final int m2448rem7apg3OU(byte b2, byte b3) {
        return UnsignedKt.m2729uintRemainderJ1ME1BU(UInt.m2496constructorimpl(b2 & 255), UInt.m2496constructorimpl(b3 & 255));
    }

    /* renamed from: rem-xj2QHRw */
    private static final int m2451remxj2QHRw(byte b2, short s) {
        return UnsignedKt.m2729uintRemainderJ1ME1BU(UInt.m2496constructorimpl(b2 & 255), UInt.m2496constructorimpl(s & UShort.MAX_VALUE));
    }

    /* renamed from: rem-WZ4Q5Ns */
    private static final int m2450remWZ4Q5Ns(byte b2, int i) {
        return UnsignedKt.m2729uintRemainderJ1ME1BU(UInt.m2496constructorimpl(b2 & 255), i);
    }

    /* renamed from: rem-VKZWuLQ */
    private static final long m2449remVKZWuLQ(byte b2, long j) {
        return UnsignedKt.m2731ulongRemaindereb3DHEI(ULong.m2567constructorimpl(b2 & 255), j);
    }

    /* renamed from: inc-w2LRezQ */
    private static final byte m2436incw2LRezQ(byte b2) {
        return m2427constructorimpl((byte) (b2 + 1));
    }

    /* renamed from: dec-w2LRezQ */
    private static final byte m2428decw2LRezQ(byte b2) {
        return m2427constructorimpl((byte) (b2 - 1));
    }

    /* renamed from: rangeTo-7apg3OU */
    private static final UIntRange m2447rangeTo7apg3OU(byte b2, byte b3) {
        return new UIntRange(UInt.m2496constructorimpl(b2 & 255), UInt.m2496constructorimpl(b3 & 255), null);
    }

    /* renamed from: and-7apg3OU */
    private static final byte m2420and7apg3OU(byte b2, byte b3) {
        return m2427constructorimpl((byte) (b2 & b3));
    }

    /* renamed from: or-7apg3OU */
    private static final byte m2442or7apg3OU(byte b2, byte b3) {
        return m2427constructorimpl((byte) (b2 | b3));
    }

    /* renamed from: xor-7apg3OU */
    private static final byte m2467xor7apg3OU(byte b2, byte b3) {
        return m2427constructorimpl((byte) (b2 ^ b3));
    }

    /* renamed from: inv-w2LRezQ */
    private static final byte m2437invw2LRezQ(byte b2) {
        return m2427constructorimpl((byte) (~b2));
    }

    /* renamed from: toUShort-Mh2AYeg */
    private static final short m2466toUShortMh2AYeg(byte b2) {
        return UShort.m2666constructorimpl((short) (b2 & 255));
    }

    /* renamed from: toUInt-pVg5ArA */
    private static final int m2464toUIntpVg5ArA(byte b2) {
        return UInt.m2496constructorimpl(b2 & 255);
    }

    /* renamed from: toULong-s-VKNKU */
    private static final long m2465toULongsVKNKU(byte b2) {
        return ULong.m2567constructorimpl(b2 & 255);
    }

    /* renamed from: toString-impl */
    public static String m2462toStringimpl(byte b2) {
        return String.valueOf(b2 & 255);
    }
}
