package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;

/* loaded from: classes3.dex */
public abstract class RFC1522Codec {
    /* renamed from: a */
    public abstract String mo2218a();

    /* renamed from: a */
    public String m2217a(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        return "=?" + charset + '?' + mo2218a() + '?' + StringUtils.m2385a(mo2216a(str.getBytes(charset))) + "?=";
    }

    /* renamed from: a */
    public abstract byte[] mo2216a(byte[] bArr) throws EncoderException;
}
