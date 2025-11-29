package org.jaxen.saxpath.base;

import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes12.dex */
class XPathLexer {
    private int currentPosition;
    private int endPosition;
    private Token previousToken;
    private String xpath;

    /* JADX INFO: Access modifiers changed from: package-private */
    public XPathLexer(String str) {
        setXPath(str);
    }

    private void setXPath(String str) {
        this.xpath = str;
        this.currentPosition = 0;
        this.endPosition = str.length();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getXPath() {
        return this.xpath;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.jaxen.saxpath.base.Token nextToken() {
        /*
            r5 = this;
        L_0x0000:
            r0 = 0
            r1 = 1
            char r2 = r5.LA(r1)
            r3 = 9
            if (r2 == r3) goto L_0x00c6
            r3 = 10
            if (r2 == r3) goto L_0x00c6
            r3 = 13
            if (r2 == r3) goto L_0x00c6
            r3 = 36
            if (r2 == r3) goto L_0x00c1
            r3 = 64
            if (r2 == r3) goto L_0x00bc
            r3 = 91
            if (r2 == r3) goto L_0x00b7
            r3 = 93
            if (r2 == r3) goto L_0x00b2
            r3 = 124(0x7c, float:1.74E-43)
            if (r2 == r3) goto L_0x00ad
            r3 = 2
            switch(r2) {
                case 32: goto L_0x00c6;
                case 33: goto L_0x00a0;
                case 34: goto L_0x009b;
                default: goto L_0x002a;
            }
        L_0x002a:
            switch(r2) {
                case 39: goto L_0x009b;
                case 40: goto L_0x0096;
                case 41: goto L_0x0091;
                case 42: goto L_0x008c;
                case 43: goto L_0x0087;
                case 44: goto L_0x0082;
                case 45: goto L_0x007d;
                case 46: goto L_0x006c;
                case 47: goto L_0x0066;
                case 48: goto L_0x0060;
                case 49: goto L_0x0060;
                case 50: goto L_0x0060;
                case 51: goto L_0x0060;
                case 52: goto L_0x0060;
                case 53: goto L_0x0060;
                case 54: goto L_0x0060;
                case 55: goto L_0x0060;
                case 56: goto L_0x0060;
                case 57: goto L_0x0060;
                case 58: goto L_0x004c;
                default: goto L_0x002d;
            }
        L_0x002d:
            switch(r2) {
                case 60: goto L_0x0046;
                case 61: goto L_0x0040;
                case 62: goto L_0x0046;
                default: goto L_0x0030;
            }
        L_0x0030:
            char r1 = r5.LA(r1)
            boolean r1 = r5.isIdentifierStartChar(r1)
            if (r1 == 0) goto L_0x00ca
            org.jaxen.saxpath.base.Token r0 = r5.identifierOrOperatorName()
            goto L_0x00ca
        L_0x0040:
            org.jaxen.saxpath.base.Token r0 = r5.equals()
            goto L_0x00ca
        L_0x0046:
            org.jaxen.saxpath.base.Token r0 = r5.relationalOperator()
            goto L_0x00ca
        L_0x004c:
            char r0 = r5.LA(r3)
            r1 = 58
            if (r0 != r1) goto L_0x005a
            org.jaxen.saxpath.base.Token r0 = r5.doubleColon()
            goto L_0x00ca
        L_0x005a:
            org.jaxen.saxpath.base.Token r0 = r5.colon()
            goto L_0x00ca
        L_0x0060:
            org.jaxen.saxpath.base.Token r0 = r5.number()
            goto L_0x00ca
        L_0x0066:
            org.jaxen.saxpath.base.Token r0 = r5.slashes()
            goto L_0x00ca
        L_0x006c:
            char r0 = r5.LA(r3)
            switch(r0) {
                case 48: goto L_0x0078;
                case 49: goto L_0x0078;
                case 50: goto L_0x0078;
                case 51: goto L_0x0078;
                case 52: goto L_0x0078;
                case 53: goto L_0x0078;
                case 54: goto L_0x0078;
                case 55: goto L_0x0078;
                case 56: goto L_0x0078;
                case 57: goto L_0x0078;
                default: goto L_0x0073;
            }
        L_0x0073:
            org.jaxen.saxpath.base.Token r0 = r5.dots()
            goto L_0x00ca
        L_0x0078:
            org.jaxen.saxpath.base.Token r0 = r5.number()
            goto L_0x00ca
        L_0x007d:
            org.jaxen.saxpath.base.Token r0 = r5.minus()
            goto L_0x00ca
        L_0x0082:
            org.jaxen.saxpath.base.Token r0 = r5.comma()
            goto L_0x00ca
        L_0x0087:
            org.jaxen.saxpath.base.Token r0 = r5.plus()
            goto L_0x00ca
        L_0x008c:
            org.jaxen.saxpath.base.Token r0 = r5.star()
            goto L_0x00ca
        L_0x0091:
            org.jaxen.saxpath.base.Token r0 = r5.rightParen()
            goto L_0x00ca
        L_0x0096:
            org.jaxen.saxpath.base.Token r0 = r5.leftParen()
            goto L_0x00ca
        L_0x009b:
            org.jaxen.saxpath.base.Token r0 = r5.literal()
            goto L_0x00ca
        L_0x00a0:
            char r1 = r5.LA(r3)
            r2 = 61
            if (r1 != r2) goto L_0x00ca
            org.jaxen.saxpath.base.Token r0 = r5.notEquals()
            goto L_0x00ca
        L_0x00ad:
            org.jaxen.saxpath.base.Token r0 = r5.pipe()
            goto L_0x00ca
        L_0x00b2:
            org.jaxen.saxpath.base.Token r0 = r5.rightBracket()
            goto L_0x00ca
        L_0x00b7:
            org.jaxen.saxpath.base.Token r0 = r5.leftBracket()
            goto L_0x00ca
        L_0x00bc:
            org.jaxen.saxpath.base.Token r0 = r5.at()
            goto L_0x00ca
        L_0x00c1:
            org.jaxen.saxpath.base.Token r0 = r5.dollar()
            goto L_0x00ca
        L_0x00c6:
            org.jaxen.saxpath.base.Token r0 = r5.whitespace()
        L_0x00ca:
            if (r0 != 0) goto L_0x00f7
            boolean r0 = r5.hasMoreChars()
            if (r0 != 0) goto L_0x00e5
            org.jaxen.saxpath.base.Token r0 = new org.jaxen.saxpath.base.Token
            r1 = -1
            java.lang.String r2 = r5.getXPath()
            int r3 = r5.currentPosition()
            int r4 = r5.endPosition()
            r0.<init>(r1, r2, r3, r4)
            goto L_0x00f7
        L_0x00e5:
            org.jaxen.saxpath.base.Token r0 = new org.jaxen.saxpath.base.Token
            r1 = -3
            java.lang.String r2 = r5.getXPath()
            int r3 = r5.currentPosition()
            int r4 = r5.endPosition()
            r0.<init>(r1, r2, r3, r4)
        L_0x00f7:
            int r1 = r0.getTokenType()
            r2 = -2
            if (r1 == r2) goto L_0x0000
            r5.setPreviousToken(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.saxpath.base.XPathLexer.nextToken():org.jaxen.saxpath.base.Token");
    }

    private Token identifierOrOperatorName() {
        Token token = this.previousToken;
        if (token == null) {
            return identifier();
        }
        switch (token.getTokenType()) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 25:
            case 27:
            case 28:
            case 30:
                return identifier();
            case 14:
            case 15:
            case 16:
            case 22:
            case 24:
            case 26:
            case 29:
            default:
                return operatorName();
        }
    }

    private Token identifier() {
        int currentPosition = currentPosition();
        while (hasMoreChars() && isIdentifierChar(LA(1))) {
            consume();
        }
        return new Token(16, getXPath(), currentPosition, currentPosition());
    }

    private Token operatorName() {
        char LA = LA(1);
        if (LA == 'a') {
            return and();
        }
        if (LA == 'd') {
            return div();
        }
        if (LA == 'm') {
            return mod();
        }
        if (LA != 'o') {
            return null;
        }
        return or();
    }

    private Token mod() {
        if (LA(1) != 'm' || LA(2) != 'o' || LA(3) != 'd') {
            return null;
        }
        Token token = new Token(10, getXPath(), currentPosition(), currentPosition() + 3);
        consume();
        consume();
        consume();
        return token;
    }

    private Token div() {
        if (LA(1) != 'd' || LA(2) != 'i' || LA(3) != 'v') {
            return null;
        }
        Token token = new Token(11, getXPath(), currentPosition(), currentPosition() + 3);
        consume();
        consume();
        consume();
        return token;
    }

    private Token and() {
        if (LA(1) != 'a' || LA(2) != 'n' || LA(3) != 'd') {
            return null;
        }
        Token token = new Token(27, getXPath(), currentPosition(), currentPosition() + 3);
        consume();
        consume();
        consume();
        return token;
    }

    private Token or() {
        if (LA(1) != 'o' || LA(2) != 'r') {
            return null;
        }
        Token token = new Token(28, getXPath(), currentPosition(), currentPosition() + 2);
        consume();
        consume();
        return token;
    }

    private Token number() {
        int currentPosition = currentPosition();
        boolean z = true;
        while (true) {
            switch (LA(1)) {
                case '.':
                    if (!z) {
                        break;
                    } else {
                        z = false;
                        consume();
                        break;
                    }
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    consume();
                    break;
            }
        }
        return new Token(29, getXPath(), currentPosition, currentPosition());
    }

    private Token whitespace() {
        char LA;
        consume();
        while (hasMoreChars() && ((LA = LA(1)) == '\t' || LA == '\n' || LA == '\r' || LA == ' ')) {
            consume();
        }
        return new Token(-2, getXPath(), 0, 0);
    }

    private Token comma() {
        Token token = new Token(30, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token equals() {
        Token token = new Token(1, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token minus() {
        Token token = new Token(8, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token plus() {
        Token token = new Token(7, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token dollar() {
        Token token = new Token(25, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token pipe() {
        Token token = new Token(18, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token at() {
        Token token = new Token(17, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token colon() {
        Token token = new Token(19, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token doubleColon() {
        Token token = new Token(20, getXPath(), currentPosition(), currentPosition() + 2);
        consume();
        consume();
        return token;
    }

    private Token notEquals() {
        Token token = new Token(2, getXPath(), currentPosition(), currentPosition() + 2);
        consume();
        consume();
        return token;
    }

    private Token relationalOperator() {
        Token token;
        Token token2;
        char LA = LA(1);
        if (LA == '<') {
            if (LA(2) == '=') {
                token = new Token(4, getXPath(), currentPosition(), currentPosition() + 2);
                consume();
            } else {
                token = new Token(3, getXPath(), currentPosition(), currentPosition() + 1);
            }
            consume();
            return token;
        } else if (LA != '>') {
            return null;
        } else {
            if (LA(2) == '=') {
                token2 = new Token(6, getXPath(), currentPosition(), currentPosition() + 2);
                consume();
            } else {
                token2 = new Token(5, getXPath(), currentPosition(), currentPosition() + 1);
            }
            consume();
            return token2;
        }
    }

    private Token star() {
        Token token = new Token(9, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token literal() {
        char LA = LA(1);
        consume();
        int currentPosition = currentPosition();
        Token token = null;
        while (token == null && hasMoreChars()) {
            if (LA(1) == LA) {
                token = new Token(26, getXPath(), currentPosition, currentPosition());
            }
            consume();
        }
        return token;
    }

    private Token dots() {
        if (LA(2) != '.') {
            Token token = new Token(14, getXPath(), currentPosition(), currentPosition() + 1);
            consume();
            return token;
        }
        Token token2 = new Token(15, getXPath(), currentPosition(), currentPosition() + 2);
        consume();
        consume();
        return token2;
    }

    private Token leftBracket() {
        Token token = new Token(21, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token rightBracket() {
        Token token = new Token(22, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token leftParen() {
        Token token = new Token(23, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token rightParen() {
        Token token = new Token(24, getXPath(), currentPosition(), currentPosition() + 1);
        consume();
        return token;
    }

    private Token slashes() {
        if (LA(2) != '/') {
            Token token = new Token(12, getXPath(), currentPosition(), currentPosition() + 1);
            consume();
            return token;
        }
        Token token2 = new Token(13, getXPath(), currentPosition(), currentPosition() + 2);
        consume();
        consume();
        return token2;
    }

    private char LA(int i) {
        int i2 = i - 1;
        return this.currentPosition + i2 >= endPosition() ? CharCompanionObject.MAX_VALUE : getXPath().charAt(currentPosition() + i2);
    }

    private void consume() {
        this.currentPosition++;
    }

    private int currentPosition() {
        return this.currentPosition;
    }

    private int endPosition() {
        return this.endPosition;
    }

    private void setPreviousToken(Token token) {
        this.previousToken = token;
    }

    private boolean hasMoreChars() {
        return currentPosition() < endPosition();
    }

    private boolean isIdentifierChar(char c) {
        return Verifier.isXMLNCNameCharacter(c);
    }

    private boolean isIdentifierStartChar(char c) {
        return Verifier.isXMLNCNameStartCharacter(c);
    }
}
