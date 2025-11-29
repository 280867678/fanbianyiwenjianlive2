package org.seamless.xml;

import com.xiaomi.mipush.sdk.C16737c;
import org.xml.sax.SAXParseException;

/* loaded from: classes.dex */
public class ParserException extends Exception {
    public ParserException() {
    }

    public ParserException(String str) {
        super(str);
    }

    public ParserException(String str, Throwable th) {
        super(str, th);
    }

    public ParserException(Throwable th) {
        super(th);
    }

    public ParserException(SAXParseException sAXParseException) {
        super("(Line/Column: " + sAXParseException.getLineNumber() + C16737c.f52579I + sAXParseException.getColumnNumber() + ") " + sAXParseException.getMessage());
    }
}
