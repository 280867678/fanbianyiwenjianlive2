package com.p014hp.hpl.sparta.xpath;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import p067e.p250l.p251a.p252a.p253e.SimpleStreamTokenizer;
import p067e.p250l.p251a.p252a.p253e.XPath;

/* renamed from: com.hp.hpl.sparta.xpath.XPathException */
/* loaded from: classes.dex */
public class XPathException extends Exception {
    public Throwable cause_;

    public XPathException(XPath bVar, String str) {
        super(bVar + ConstantUtils.PLACEHOLDER_STR_ONE + str);
        this.cause_ = null;
    }

    public static String toString(SimpleStreamTokenizer aVar) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(tokenToString(aVar));
            if (aVar.f17146a == -1) {
                return stringBuffer.toString();
            }
            aVar.m4981a();
            throw null;
        } catch (IOException e) {
            return "(cannot get  info: " + e + ")";
        }
    }

    public static String tokenToString(SimpleStreamTokenizer aVar) {
        int i = aVar.f17146a;
        if (i == -3) {
            return aVar.f17148c;
        }
        if (i == -2) {
            return aVar.f17147b + "";
        } else if (i == -1) {
            return "<end of expression>";
        } else {
            return ((char) aVar.f17146a) + "";
        }
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause_;
    }

    public XPathException(XPath bVar, String str, SimpleStreamTokenizer aVar, String str2) {
        this(bVar, str + " got \"" + toString(aVar) + "\" instead of expected " + str2);
    }

    public XPathException(XPath bVar, Exception exc) {
        super(bVar + ConstantUtils.PLACEHOLDER_STR_ONE + exc);
        this.cause_ = null;
        this.cause_ = exc;
    }
}
