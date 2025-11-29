package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

@Deprecated
/* loaded from: classes3.dex */
public class Caverphone implements StringEncoder {

    /* renamed from: a */
    public final Caverphone2 f42342a = new Caverphone2();

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m2377b((String) obj);
        }
        throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
    }

    /* renamed from: b */
    public String m2377b(String str) {
        return this.f42342a.mo2213a(str);
    }
}
