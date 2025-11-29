package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.Base64;

/* loaded from: classes3.dex */
public class BCodec extends RFC1522Codec implements StringEncoder, StringDecoder {

    /* renamed from: a */
    public final Charset f42466a;

    public BCodec() {
        this(Charsets.f42264f);
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* renamed from: a */
    public String mo2218a() {
        return "B";
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* renamed from: a */
    public byte[] mo2216a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.m2407f(bArr);
    }

    /* renamed from: b */
    public String m2230b(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        return m2217a(str, charset);
    }

    public BCodec(Charset charset) {
        this.f42466a = charset;
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        return m2230b(str, m2231b());
    }

    /* renamed from: b */
    public Charset m2231b() {
        return this.f42466a;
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
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be encoded using BCodec");
    }
}
