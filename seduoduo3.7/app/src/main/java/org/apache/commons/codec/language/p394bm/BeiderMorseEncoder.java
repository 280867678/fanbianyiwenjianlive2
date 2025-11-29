package org.apache.commons.codec.language.p394bm;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* renamed from: org.apache.commons.codec.language.bm.BeiderMorseEncoder */
/* loaded from: classes3.dex */
public class BeiderMorseEncoder implements StringEncoder {

    /* renamed from: a */
    public PhoneticEngine f42402a = new PhoneticEngine(NameType.GENERIC, RuleType.APPROX, true);

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo2213a((String) obj);
        }
        throw new EncoderException("BeiderMorseEncoder encode parameter is not of type String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        return this.f42402a.m2270a(str);
    }
}
