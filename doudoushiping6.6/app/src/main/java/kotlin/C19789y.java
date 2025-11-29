package kotlin;

import kotlin.internal.AbstractC19477f;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0005\n\u0002\u0010\n\n\u0002\b\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0087\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0004\u001a\u00020\u0001*\u00020\u0003H\u0087\b\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0087\b\u001a\r\u0010\u0005\u001a\u00020\u0001*\u00020\u0003H\u0087\b\u001a\u0014\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001H\u0007\u001a\r\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\r\u0010\t\u001a\u00020\u0003*\u00020\u0003H\u0087\b\u001a\r\u0010\n\u001a\u00020\u0002*\u00020\u0002H\u0087\b\u001a\r\u0010\n\u001a\u00020\u0003*\u00020\u0003H\u0087\b¨\u0006\u000b"}, m10020e = {"countLeadingZeroBits", "", "", "", "countOneBits", "countTrailingZeroBits", "rotateLeft", "bitCount", "rotateRight", "takeHighestOneBit", "takeLowestOneBit", "kotlin-stdlib"}, m10019f = "kotlin/NumbersKt", m10017h = 1)
/* renamed from: kotlin.y */
/* loaded from: classes.dex */
class C19789y extends C19788x {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    /* renamed from: a */
    public static final byte m9381a(byte b, int i) {
        int i2 = i & 7;
        return (byte) (((b & 255) >>> (8 - i2)) | (b << i2));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    /* renamed from: a */
    public static final short m9379a(short s, int i) {
        int i2 = i & 15;
        return (short) (((s & 65535) >>> (16 - i2)) | (s << i2));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    /* renamed from: b */
    public static final byte m9377b(byte b, int i) {
        int i2 = i & 7;
        return (byte) (((b & 255) >>> i2) | (b << (8 - i2)));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    /* renamed from: b */
    public static final short m9375b(short s, int i) {
        int i2 = i & 15;
        return (short) (((s & 65535) >>> i2) | (s << (16 - i2)));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: a */
    private static final int m9382a(byte b) {
        return Integer.bitCount(b & 255);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: b */
    private static final int m9378b(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: c */
    private static final int m9374c(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: d */
    private static final byte m9372d(byte b) {
        return (byte) Integer.highestOneBit(b & 255);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: e */
    private static final byte m9370e(byte b) {
        return (byte) Integer.lowestOneBit(b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: a */
    private static final int m9380a(short s) {
        return Integer.bitCount(s & 65535);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: b */
    private static final int m9376b(short s) {
        return Integer.numberOfLeadingZeros(s & 65535) - 16;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: c */
    private static final int m9373c(short s) {
        return Integer.numberOfTrailingZeros(s | 65536);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: d */
    private static final short m9371d(short s) {
        return (short) Integer.highestOneBit(s & 65535);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19424h
    @AbstractC19477f
    /* renamed from: e */
    private static final short m9369e(short s) {
        return (short) Integer.lowestOneBit(s);
    }
}
