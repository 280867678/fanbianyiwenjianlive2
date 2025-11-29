package org.jaxen.saxpath.base;

/* loaded from: classes14.dex */
class Token {
    private String parseText;
    private int tokenBegin;
    private int tokenEnd;
    private int tokenType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Token(int i, String str, int i2, int i3) {
        setTokenType(i);
        setParseText(str);
        setTokenBegin(i2);
        setTokenEnd(i3);
    }

    private void setTokenType(int i) {
        this.tokenType = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTokenType() {
        return this.tokenType;
    }

    private void setParseText(String str) {
        this.parseText = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getTokenText() {
        return this.parseText.substring(getTokenBegin(), getTokenEnd());
    }

    private void setTokenBegin(int i) {
        this.tokenBegin = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTokenBegin() {
        return this.tokenBegin;
    }

    private void setTokenEnd(int i) {
        this.tokenEnd = i;
    }

    int getTokenEnd() {
        return this.tokenEnd;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[ (");
        stringBuffer.append(this.tokenType);
        stringBuffer.append(") (");
        stringBuffer.append(getTokenText());
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
