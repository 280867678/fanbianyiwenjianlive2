package kotlin.p494a;

import com.one.cucumber.constants.C8899c;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19195bk;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\"\u0010\u0000\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0000\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\"\u0010\u0000\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0000\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\"\u0010\u0000\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0000\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\"\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0005\u001a+\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\b\u001a\"\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000b\u001a+\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\r\u001a\"\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0010\u001a+\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0012\u001a\"\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0015\u001a+\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b \u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, m10020e = {"maxOf", "Lkotlin/UByte;", "a", "b", "maxOf-Kr8caGY", "(BB)B", C8899c.C8901b.f28958c, "maxOf-b33U2AM", "(BBB)B", "Lkotlin/UInt;", "maxOf-J1ME1BU", "(II)I", "maxOf-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "maxOf-eb3DHEI", "(JJ)J", "maxOf-sambcqE", "(JJJ)J", "Lkotlin/UShort;", "maxOf-5PvTz6A", "(SS)S", "maxOf-VKSA0NQ", "(SSS)S", "minOf", "minOf-Kr8caGY", "minOf-b33U2AM", "minOf-J1ME1BU", "minOf-WZ9TVnA", "minOf-eb3DHEI", "minOf-sambcqE", "minOf-5PvTz6A", "minOf-VKSA0NQ", "kotlin-stdlib"}, m10019f = "kotlin/comparisons/UComparisonsKt", m10017h = 1)
/* renamed from: kotlin.a.i */
/* loaded from: classes.dex */
public class C19140i {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m14526a(int i, int i2) {
        return C19195bk.m14084a(i, i2) >= 0 ? i : i2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final long m14524a(long j, long j2) {
        return C19195bk.m14081a(j, j2) >= 0 ? j : j2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final byte m14528a(byte b, byte b2) {
        return C19563ae.m10767a(b & 255, b2 & 255) >= 0 ? b : b2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final short m14522a(short s, short s2) {
        return C19563ae.m10767a(s & 65535, 65535 & s2) >= 0 ? s : s2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final int m14525a(int i, int i2, int i3) {
        return C19139h.m14526a(i, C19139h.m14526a(i2, i3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final long m14523a(long j, long j2, long j3) {
        return C19139h.m14524a(j, C19139h.m14524a(j2, j3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final byte m14527a(byte b, byte b2, byte b3) {
        return C19139h.m14528a(b, C19139h.m14528a(b2, b3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final short m14521a(short s, short s2, short s3) {
        return C19139h.m14522a(s, C19139h.m14522a(s2, s3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: b */
    public static final int m14518b(int i, int i2) {
        return C19195bk.m14084a(i, i2) <= 0 ? i : i2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: b */
    public static final long m14516b(long j, long j2) {
        return C19195bk.m14081a(j, j2) <= 0 ? j : j2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: b */
    public static final byte m14520b(byte b, byte b2) {
        return C19563ae.m10767a(b & 255, b2 & 255) <= 0 ? b : b2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: b */
    public static final short m14514b(short s, short s2) {
        return C19563ae.m10767a(s & 65535, 65535 & s2) <= 0 ? s : s2;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: b */
    private static final int m14517b(int i, int i2, int i3) {
        return C19139h.m14518b(i, C19139h.m14518b(i2, i3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: b */
    private static final long m14515b(long j, long j2, long j3) {
        return C19139h.m14516b(j, C19139h.m14516b(j2, j3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: b */
    private static final byte m14519b(byte b, byte b2, byte b3) {
        return C19139h.m14520b(b, C19139h.m14520b(b2, b3));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: b */
    private static final short m14513b(short s, short s2, short s3) {
        return C19139h.m14514b(s, C19139h.m14514b(s2, s3));
    }
}
