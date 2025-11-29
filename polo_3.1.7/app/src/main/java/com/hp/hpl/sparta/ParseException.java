package com.hp.hpl.sparta;

import com.slzhibo.library.utils.ConstantUtils;
import e.l.a.a.b;
import e.l.a.a.c;

/* loaded from: classes.dex */
public class ParseException extends Exception {
    public Throwable cause_;
    public int lineNumber_;

    public ParseException(String str) {
        super(str);
        this.lineNumber_ = -1;
        this.cause_ = null;
    }

    public static String charRepr(int i2) {
        if (i2 == -1) {
            return "EOF";
        }
        return "" + ((char) i2);
    }

    public static String toMessage(String str, int i2, int i3, String str2, String str3) {
        return str + "(" + i2 + "): \n" + str2 + "\nLast character read was '" + charRepr(i3) + "'\n" + str3;
    }

    public static String toString(char[] cArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cArr[0]);
        for (int i2 = 1; i2 < cArr.length; i2++) {
            stringBuffer.append("or " + cArr[i2]);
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

    public ParseException(String str, int i2, int i3, String str2, String str3) {
        super(toMessage(str, i2, i3, str2, str3));
        this.lineNumber_ = -1;
        this.cause_ = null;
        this.lineNumber_ = i2;
    }

    public ParseException(c cVar, String str, int i2, int i3, String str2, String str3) {
        this(str, i2, i3, str2, str3);
        cVar.a(str3, str, i2);
    }

    public ParseException(b bVar, String str) {
        bVar.a();
        throw null;
    }

    public ParseException(b bVar, char c2, char c3) {
        this(bVar, "got '" + c2 + "' instead of expected '" + c3 + "'");
    }

    public ParseException(b bVar, char c2, char[] cArr) {
        this(bVar, "got '" + c2 + "' instead of " + toString(cArr));
    }

    public ParseException(b bVar, char c2, String str) {
        this(bVar, "got '" + c2 + "' instead of " + str + " as expected");
    }

    public ParseException(b bVar, String str, String str2) {
        this(bVar, "got \"" + str + "\" instead of \"" + str2 + "\" as expected");
    }

    public ParseException(b bVar, String str, char[] cArr) {
        this(bVar, str, new String(cArr));
    }
}
