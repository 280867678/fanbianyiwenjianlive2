package com.p014hp.hpl.sparta;

import com.slzhibo.library.utils.ConstantUtils;
import p067e.p250l.p251a.p252a.ParseCharStream;
import p067e.p250l.p251a.p252a.ParseLog;

/* renamed from: com.hp.hpl.sparta.ParseException */
/* loaded from: classes.dex */
public class ParseException extends Exception {
    public Throwable cause_;
    public int lineNumber_;

    public ParseException(String str) {
        super(str);
        this.lineNumber_ = -1;
        this.cause_ = null;
    }

    public static String charRepr(int i) {
        if (i == -1) {
            return "EOF";
        }
        return "" + ((char) i);
    }

    public static String toMessage(String str, int i, int i2, String str2, String str3) {
        return str + "(" + i + "): \n" + str2 + "\nLast character read was '" + charRepr(i2) + "'\n" + str3;
    }

    public static String toString(char[] cArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cArr[0]);
        for (int i = 1; i < cArr.length; i++) {
            stringBuffer.append("or " + cArr[i]);
        }
        return stringBuffer.toString();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause_;
    }

    public int getLineNumber() {
        return this.lineNumber_;
    }

    public ParseException(String str, Throwable th) {
        super(str + ConstantUtils.PLACEHOLDER_STR_ONE + th);
        this.lineNumber_ = -1;
        this.cause_ = null;
        this.cause_ = th;
    }

    public ParseException(String str, int i, int i2, String str2, String str3) {
        super(toMessage(str, i, i2, str2, str3));
        this.lineNumber_ = -1;
        this.cause_ = null;
        this.lineNumber_ = i;
    }

    public ParseException(ParseLog cVar, String str, int i, int i2, String str2, String str3) {
        this(str, i, i2, str2, str3);
        cVar.mo4982a(str3, str, i);
    }

    public ParseException(ParseCharStream bVar, String str) {
        bVar.m4987a();
        throw null;
    }

    public ParseException(ParseCharStream bVar, char c, char c2) {
        this(bVar, "got '" + c + "' instead of expected '" + c2 + "'");
    }

    public ParseException(ParseCharStream bVar, char c, char[] cArr) {
        this(bVar, "got '" + c + "' instead of " + toString(cArr));
    }

    public ParseException(ParseCharStream bVar, char c, String str) {
        this(bVar, "got '" + c + "' instead of " + str + " as expected");
    }

    public ParseException(ParseCharStream bVar, String str, String str2) {
        this(bVar, "got \"" + str + "\" instead of \"" + str2 + "\" as expected");
    }

    public ParseException(ParseCharStream bVar, String str, char[] cArr) {
        this(bVar, str, new String(cArr));
    }
}
