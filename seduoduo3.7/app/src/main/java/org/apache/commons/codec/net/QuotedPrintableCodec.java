package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.BitSet;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;

/* loaded from: classes3.dex */
public class QuotedPrintableCodec implements BinaryEncoder, BinaryDecoder, StringEncoder, StringDecoder {

    /* renamed from: a */
    public static final BitSet f42470a = new BitSet(256);

    /* renamed from: b */
    public final Charset f42471b;

    /* renamed from: c */
    public final boolean f42472c;

    static {
        for (int i = 33; i <= 60; i++) {
            f42470a.set(i);
        }
        for (int i2 = 62; i2 <= 126; i2++) {
            f42470a.set(i2);
        }
        f42470a.set(9);
        f42470a.set(32);
    }

    public QuotedPrintableCodec() {
        this(Charsets.f42264f, false);
    }

    /* renamed from: a */
    public static final int m2225a(int i, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write(61);
        char a = Utils.m2209a(i >> 4);
        char a2 = Utils.m2209a(i);
        byteArrayOutputStream.write(a);
        byteArrayOutputStream.write(a2);
        return 3;
    }

    /* renamed from: a */
    public static boolean m2226a(int i) {
        return i == 32 || i == 9;
    }

    public QuotedPrintableCodec(Charset charset, boolean z) {
        this.f42471b = charset;
        this.f42472c = z;
    }

    /* renamed from: a */
    public static int m2223a(int i, byte[] bArr) {
        byte b = bArr[i];
        return b < 0 ? b + 256 : b;
    }

    /* renamed from: a */
    public static int m2224a(int i, boolean z, ByteArrayOutputStream byteArrayOutputStream) {
        if (z) {
            return m2225a(i, byteArrayOutputStream);
        }
        byteArrayOutputStream.write(i);
        return 1;
    }

    /* renamed from: a */
    public static final byte[] m2221a(BitSet bitSet, byte[] bArr) {
        return m2220a(bitSet, bArr, false);
    }

    /* renamed from: a */
    public static final byte[] m2220a(BitSet bitSet, byte[] bArr, boolean z) {
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = f42470a;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z) {
            int i = 1;
            for (int i2 = 0; i2 < bArr.length - 3; i2++) {
                int a = m2223a(i2, bArr);
                if (i < 73) {
                    i += m2224a(a, !bitSet.get(a), byteArrayOutputStream);
                } else {
                    m2224a(a, !bitSet.get(a) || m2226a(a), byteArrayOutputStream);
                    byteArrayOutputStream.write(61);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    i = 1;
                }
            }
            int a2 = m2223a(bArr.length - 3, bArr);
            if (i + m2224a(a2, !bitSet.get(a2) || (m2226a(a2) && i > 68), byteArrayOutputStream) > 71) {
                byteArrayOutputStream.write(61);
                byteArrayOutputStream.write(13);
                byteArrayOutputStream.write(10);
            }
            int length = bArr.length - 2;
            while (length < bArr.length) {
                int a3 = m2223a(length, bArr);
                m2224a(a3, !bitSet.get(a3) || (length > bArr.length + (-2) && m2226a(a3)), byteArrayOutputStream);
                length++;
            }
        } else {
            int length2 = bArr.length;
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = bArr[i3];
                if (i4 < 0) {
                    i4 += 256;
                }
                if (bitSet.get(i4)) {
                    byteArrayOutputStream.write(i4);
                } else {
                    m2225a(i4, byteArrayOutputStream);
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public byte[] m2219a(byte[] bArr) {
        return m2220a(f42470a, bArr, this.f42472c);
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) throws EncoderException {
        return m2222a(str, m2227a());
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return m2219a((byte[]) obj);
        }
        if (obj instanceof String) {
            return mo2213a((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be quoted-printable encoded");
    }

    /* renamed from: a */
    public Charset m2227a() {
        return this.f42471b;
    }

    /* renamed from: a */
    public String m2222a(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return StringUtils.m2385a(m2219a(str.getBytes(charset)));
    }
}
