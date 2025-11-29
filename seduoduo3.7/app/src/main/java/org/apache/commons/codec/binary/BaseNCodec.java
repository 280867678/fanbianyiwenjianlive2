package org.apache.commons.codec.binary;

import java.util.Arrays;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;

/* loaded from: classes3.dex */
public abstract class BaseNCodec implements BinaryEncoder, BinaryDecoder {
    @Deprecated

    /* renamed from: a */
    public final byte f42285a;

    /* renamed from: b */
    public final byte f42286b;

    /* renamed from: c */
    public final int f42287c;

    /* renamed from: d */
    public final int f42288d;

    /* renamed from: e */
    public final int f42289e;

    /* renamed from: f */
    public final int f42290f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class Context {

        /* renamed from: a */
        public int f42291a;

        /* renamed from: b */
        public long f42292b;

        /* renamed from: c */
        public byte[] f42293c;

        /* renamed from: d */
        public int f42294d;

        /* renamed from: e */
        public int f42295e;

        /* renamed from: f */
        public boolean f42296f;

        /* renamed from: g */
        public int f42297g;

        /* renamed from: h */
        public int f42298h;

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", Context.class.getSimpleName(), Arrays.toString(this.f42293c), Integer.valueOf(this.f42297g), Boolean.valueOf(this.f42296f), Integer.valueOf(this.f42291a), Long.valueOf(this.f42292b), Integer.valueOf(this.f42298h), Integer.valueOf(this.f42294d), Integer.valueOf(this.f42295e));
        }
    }

    public BaseNCodec(int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4, (byte) 61);
    }

    /* renamed from: b */
    public static boolean m2399b(byte b) {
        return b == 9 || b == 10 || b == 13 || b == 32;
    }

    /* renamed from: a */
    public int m2406a() {
        return 8192;
    }

    /* renamed from: a */
    public int m2403a(Context context) {
        if (context.f42293c != null) {
            return context.f42294d - context.f42295e;
        }
        return 0;
    }

    /* renamed from: a */
    public abstract void mo2400a(byte[] bArr, int i, int i2, Context context);

    /* renamed from: a */
    public abstract boolean mo2405a(byte b);

    /* renamed from: b */
    public abstract void mo2396b(byte[] bArr, int i, int i2, Context context);

    /* renamed from: b */
    public boolean m2398b(Context context) {
        return context.f42293c != null;
    }

    /* renamed from: c */
    public final byte[] m2395c(Context context) {
        byte[] bArr = context.f42293c;
        if (bArr == null) {
            context.f42293c = new byte[m2406a()];
            context.f42294d = 0;
            context.f42295e = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            context.f42293c = bArr2;
        }
        return context.f42293c;
    }

    /* renamed from: d */
    public long m2392d(byte[] bArr) {
        int length = bArr.length;
        int i = this.f42287c;
        long j = (((length + i) - 1) / i) * this.f42288d;
        int i2 = this.f42289e;
        return i2 > 0 ? j + ((((i2 + j) - 1) / i2) * this.f42290f) : j;
    }

    public BaseNCodec(int i, int i2, int i3, int i4, byte b) {
        this.f42285a = (byte) 61;
        this.f42287c = i;
        this.f42288d = i2;
        this.f42289e = i3 > 0 && i4 > 0 ? (i3 / i2) * i2 : 0;
        this.f42290f = i4;
        this.f42286b = b;
    }

    /* renamed from: a */
    public byte[] m2404a(int i, Context context) {
        byte[] bArr = context.f42293c;
        return (bArr == null || bArr.length < context.f42294d + i) ? m2395c(context) : bArr;
    }

    /* renamed from: b */
    public byte[] m2397b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        mo2400a(bArr, 0, bArr.length, context);
        mo2400a(bArr, 0, -1, context);
        byte[] bArr2 = new byte[context.f42294d];
        m2393c(bArr2, 0, bArr2.length, context);
        return bArr2;
    }

    /* renamed from: a */
    public byte[] m2401a(byte[] bArr, int i, int i2) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        mo2396b(bArr, i, i2, context);
        mo2396b(bArr, i, -1, context);
        byte[] bArr2 = new byte[context.f42294d - context.f42295e];
        m2393c(bArr2, 0, bArr2.length, context);
        return bArr2;
    }

    /* renamed from: c */
    public int m2393c(byte[] bArr, int i, int i2, Context context) {
        if (context.f42293c == null) {
            return context.f42296f ? -1 : 0;
        }
        int min = Math.min(m2403a(context), i2);
        System.arraycopy(context.f42293c, context.f42295e, bArr, i, min);
        context.f42295e += min;
        if (context.f42295e >= context.f42294d) {
            context.f42293c = null;
        }
        return min;
    }

    /* renamed from: a */
    public boolean m2402a(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b : bArr) {
            if (this.f42286b == b || mo2405a(b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public byte[] m2394c(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : m2401a(bArr, 0, bArr.length);
    }
}
