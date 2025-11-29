package kotlin;

import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19600v;
import kotlin.jvm.internal.C19603y;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\r\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0087\b\u001a\u0015\u0010\u0005\u001a\u00020\t*\u00020\n2\u0006\u0010\b\u001a\u00020\u0001H\u0087\b\u001a\r\u0010\u000b\u001a\u00020\f*\u00020\u0006H\u0087\b\u001a\r\u0010\u000b\u001a\u00020\f*\u00020\tH\u0087\b\u001a\r\u0010\r\u001a\u00020\f*\u00020\u0006H\u0087\b\u001a\r\u0010\r\u001a\u00020\f*\u00020\tH\u0087\b\u001a\r\u0010\u000e\u001a\u00020\f*\u00020\u0006H\u0087\b\u001a\r\u0010\u000e\u001a\u00020\f*\u00020\tH\u0087\b\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0087\b\u001a\u0015\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0001H\u0087\b\u001a\u0015\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0087\b\u001a\u0015\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0001H\u0087\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\r\u0010\u0012\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\u0001H\u0087\b\u001a\r\u0010\u0013\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\r\u0010\u0014\u001a\u00020\u0002*\u00020\u0006H\u0087\b\u001a\r\u0010\u0014\u001a\u00020\u0001*\u00020\tH\u0087\b\u001a\r\u0010\u0015\u001a\u00020\u0002*\u00020\u0006H\u0087\b\u001a\r\u0010\u0015\u001a\u00020\u0001*\u00020\tH\u0087\b¨\u0006\u0016"}, m10020e = {"countLeadingZeroBits", "", "", "countOneBits", "countTrailingZeroBits", "fromBits", "", "Lkotlin/Double$Companion;", "bits", "", "Lkotlin/Float$Companion;", "isFinite", "", "isInfinite", "isNaN", "rotateLeft", "bitCount", "rotateRight", "takeHighestOneBit", "takeLowestOneBit", "toBits", "toRawBits", "kotlin-stdlib"}, m10019f = "kotlin/NumbersKt", m10017h = 1)
/* renamed from: kotlin.x */
/* loaded from: classes.dex */
class C19788x extends C19787w {
    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m9408a(double d) {
        return Double.isNaN(d);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m9407a(float f) {
        return Float.isNaN(f);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final boolean m9400b(double d) {
        return Double.isInfinite(d);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final boolean m9399b(float f) {
        return Float.isInfinite(f);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final boolean m9394c(double d) {
        return !Double.isInfinite(d) && !Double.isNaN(d);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final boolean m9393c(float f) {
        return !Float.isInfinite(f) && !Float.isNaN(f);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: d */
    private static final long m9390d(double d) {
        return Double.doubleToLongBits(d);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: e */
    private static final long m9386e(double d) {
        return Double.doubleToRawLongBits(d);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final double m9402a(@AbstractC21186d C19600v vVar, long j) {
        return Double.longBitsToDouble(j);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: d */
    private static final int m9389d(float f) {
        return Float.floatToIntBits(f);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: e */
    private static final int m9385e(float f) {
        return Float.floatToRawIntBits(f);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final float m9401a(@AbstractC21186d C19603y yVar, int i) {
        return Float.intBitsToFloat(i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: a */
    private static final int m9406a(int i) {
        return Integer.bitCount(i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: b */
    private static final int m9398b(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: c */
    private static final int m9392c(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: d */
    private static final int m9388d(int i) {
        return Integer.highestOneBit(i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: e */
    private static final int m9384e(int i) {
        return Integer.lowestOneBit(i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: a */
    private static final int m9405a(int i, int i2) {
        return Integer.rotateLeft(i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: b */
    private static final int m9397b(int i, int i2) {
        return Integer.rotateRight(i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: a */
    private static final int m9404a(long j) {
        return Long.bitCount(j);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: b */
    private static final int m9396b(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: c */
    private static final int m9391c(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: d */
    private static final long m9387d(long j) {
        return Long.highestOneBit(j);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: e */
    private static final long m9383e(long j) {
        return Long.lowestOneBit(j);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: a */
    private static final long m9403a(long j, int i) {
        return Long.rotateLeft(j, i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: b */
    private static final long m9395b(long j, int i) {
        return Long.rotateRight(j, i);
    }
}
