package org.jaxen.saxpath;

import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes14.dex */
public class XPathSyntaxException extends SAXPathException {
    private static final String lineSeparator = System.getProperty("line.separator");
    private static final long serialVersionUID = 3567675610742422397L;
    private int position;
    private String xpath;

    public XPathSyntaxException(String str, int i, String str2) {
        super(str2);
        this.position = i;
        this.xpath = str;
    }

    public int getPosition() {
        return this.position;
    }

    public String getXPath() {
        return this.xpath;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(XPathSyntaxException.class);
        stringBuffer.append(": ");
        stringBuffer.append(getXPath());
        stringBuffer.append(": ");
        stringBuffer.append(getPosition());
        stringBuffer.append(": ");
        stringBuffer.append(getMessage());
        return stringBuffer.toString();
    }

    private String getPositionMarker() {
        int position = getPosition();
        StringBuffer stringBuffer = new StringBuffer(position + 1);
        for (int i = 0; i < position; i++) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append("^");
        return stringBuffer.toString();
    }

    public String getMultilineMessage() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getMessage());
        stringBuffer.append(lineSeparator);
        stringBuffer.append(getXPath());
        stringBuffer.append(lineSeparator);
        stringBuffer.append(getPositionMarker());
        return stringBuffer.toString();
    }
}
