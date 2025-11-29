package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import java.util.BitSet;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class QCodec extends RFC1522Codec implements StringEncoder, StringDecoder {

    /* renamed from: a */
    public static final BitSet f42467a = new BitSet(256);

    /* renamed from: b */
    public final Charset f42468b;

    /* renamed from: c */
    public boolean f42469c;

    static {
        f42467a.set(32);
        f42467a.set(33);
        f42467a.set(34);
        f42467a.set(35);
        f42467a.set(36);
        f42467a.set(37);
        f42467a.set(38);
        f42467a.set(39);
        f42467a.set(40);
        f42467a.set(41);
        f42467a.set(42);
        f42467a.set(43);
        f42467a.set(44);
        f42467a.set(45);
        f42467a.set(46);
        f42467a.set(47);
        for (int i = 48; i <= 57; i++) {
            f42467a.set(i);
        }
        f42467a.set(58);
        f42467a.set(59);
        f42467a.set(60);
        f42467a.set(62);
        f42467a.set(64);
        for (int i2 = 65; i2 <= 90; i2++) {
            f42467a.set(i2);
        }
        f42467a.set(91);
        f42467a.set(92);
        f42467a.set(93);
        f42467a.set(94);
        f42467a.set(96);
        for (int i3 = 97; i3 <= 122; i3++) {
            f42467a.set(i3);
        }
        f42467a.set(123);
        f42467a.set(124);
        f42467a.set(125);
        f42467a.set(126);
    }

    public QCodec() {
        this(Charsets.f42264f);
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* renamed from: a */
    public String mo2218a() {
        return "Q";
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* renamed from: a */
    public byte[] mo2216a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] a = QuotedPrintableCodec.m2221a(f42467a, bArr);
        if (this.f42469c) {
            for (int i = 0; i < a.length; i++) {
                if (a[i] == 32) {
                    a[i] = 95;
                }
            }
        }
        return a;
    }

    /* renamed from: b */
    public String m2228b(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        return m2217a(str, charset);
    }

    public QCodec(Charset charset) {
        this.f42469c = false;
        this.f42468b = charset;
    }

    /* renamed from: b */
    public Charset m2229b() {
        return this.f42468b;
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        return m2228b(str, m2229b());
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return mo2213a((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be encoded using Q codec");
    }
}
