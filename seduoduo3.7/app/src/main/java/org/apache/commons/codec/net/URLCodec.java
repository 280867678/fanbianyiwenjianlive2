package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.BitSet;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;

/* loaded from: classes3.dex */
public class URLCodec implements BinaryEncoder, BinaryDecoder, StringEncoder, StringDecoder {
    @Deprecated

    /* renamed from: a */
    public static final BitSet f42473a;

    /* renamed from: b */
    public static final BitSet f42474b = new BitSet(256);
    @Deprecated

    /* renamed from: c */
    public volatile String f42475c;

    static {
        for (int i = 97; i <= 122; i++) {
            f42474b.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            f42474b.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            f42474b.set(i3);
        }
        f42474b.set(45);
        f42474b.set(95);
        f42474b.set(46);
        f42474b.set(42);
        f42474b.set(32);
        f42473a = (BitSet) f42474b.clone();
    }

    public URLCodec() {
        this("UTF-8");
    }

    /* renamed from: a */
    public static final byte[] m2211a(BitSet bitSet, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = f42474b;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (bitSet.get(i2)) {
                if (i2 == 32) {
                    i2 = 43;
                }
                byteArrayOutputStream.write(i2);
            } else {
                byteArrayOutputStream.write(37);
                char a = Utils.m2209a(i2 >> 4);
                char a2 = Utils.m2209a(i2);
                byteArrayOutputStream.write(a);
                byteArrayOutputStream.write(a2);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public URLCodec(String str) {
        this.f42475c = str;
    }

    /* renamed from: a */
    public byte[] m2210a(byte[] bArr) {
        return m2211a(f42474b, bArr);
    }

    /* renamed from: a */
    public String m2212a(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return StringUtils.m2385a(m2210a(str.getBytes(str2)));
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        try {
            return m2212a(str, m2215a());
        } catch (UnsupportedEncodingException e) {
            throw new EncoderException(e.getMessage(), e);
        }
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return m2210a((byte[]) obj);
        }
        if (obj instanceof String) {
            return mo2213a((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be URL encoded");
    }

    /* renamed from: a */
    public String m2215a() {
        return this.f42475c;
    }
}
