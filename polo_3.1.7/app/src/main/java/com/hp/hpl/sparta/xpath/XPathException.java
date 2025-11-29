package com.hp.hpl.sparta.xpath;

import com.slzhibo.library.utils.ConstantUtils;
import e.l.a.a.e.a;
import e.l.a.a.e.b;
import java.io.IOException;

/* loaded from: classes.dex */
public class XPathException extends Exception {
    public Throwable cause_;

    public XPathException(b bVar, String str) {
        super(bVar + ConstantUtils.PLACEHOLDER_STR_ONE + str);
        this.cause_ = null;
    }

    public static String toString(a aVar) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(tokenToString(aVar));
            if (aVar.f11450a == -1) {
                return stringBuffer.toString();
            }
            aVar.a();
            throw null;
        } catch (IOException e2) {
            return "(cannot get  info: " + e2 + ")";
        }
    }

    public static String tokenToString(a aVar) {
        int i2 = aVar.f11450a;
        if (i2 == -3) {
            return aVar.f11452c;
        }
        if (i2 == -2) {
            return aVar.f11451b + "";
        } else if (i2 == -1) {
            return "<end of expression>";
        } else {
            return ((char) aVar.f11450a) + "";
        }
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause_;
    }

    public XPathException(b bVar, String str, a aVar, String str2) {
        this(bVar, str + " got \"" + toString(aVar) + "\" instead of expected " + str2);
    }

    public XPathException(b bVar, Exception exc) {
        super(bVar + ConstantUtils.PLACEHOLDER_STR_ONE + exc);
        this.cause_ = null;
        this.cause_ = exc;
    }
}
