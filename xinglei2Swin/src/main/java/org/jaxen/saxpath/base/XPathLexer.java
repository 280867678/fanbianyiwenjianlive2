package org.jaxen.saxpath.base;

import com.seven.movie.common.utils.IOUtils;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.text.Typography;

class XPathLexer {
    private int currentPosition;
    private int endPosition;
    private Token previousToken;
    private String xpath;

    XPathLexer(String str) {
        setXPath(str);
    }

    private void setXPath(String str) {
        this.xpath = str;
        this.currentPosition = 0;
        this.endPosition = str.length();
    }

    String getXPath() {
        return this.xpath;
    }

    Token nextToken() {
        Token token;
        do {
            token = null;
            char LA = LA(1);
            if (!(LA == '\t' || LA == '\n' || LA == '\r')) {
                if (LA == Typography.dollar) {
                    token = dollar();
                } else if (LA == '@') {
                    token = at();
                } else if (LA == '[') {
                    token = leftBracket();
                } else if (LA == ']') {
                    token = rightBracket();
                } else if (LA != '|') {
                    switch (LA) {
                        case ' ':
                            break;
                        case '!':
                            if (LA(2) == '=') {
                                token = notEquals();
                                break;
                            }
                            break;
                        case '\"':
                            token = literal();
                            break;
                        default:
                            switch (LA) {
                                case '\'':
                                    break;
                                case '(':
                                    token = leftParen();
                                    break;
                                case ')':
                                    token = rightParen();
                                    break;
                                case '*':
                                    token = star();
                                    break;
                                case '+':
                                    token = plus();
                                    break;
                                case ',':
                                    token = comma();
                                    break;
                                case '-':
                                    token = minus();
                                    break;
                                case '.':
                                    switch (LA(2)) {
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
                                            token = number();
                                            break;
                                        default:
                                            token = dots();
                                            break;
                                    }
                                case '/':
                                    token = slashes();
                                    break;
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
                                    token = number();
                                    break;
                                case ':':
                                    if (LA(2) != ':') {
                                        token = colon();
                                        break;
                                    }
                                    token = doubleColon();
                                    break;
                                default:
                                    switch (LA) {
                                        case '<':
                                        case '>':
                                            token = relationalOperator();
                                            break;
                                        case '=':
                                            token = equals();
                                            break;
                                        default:
                                            if (isIdentifierStartChar(LA(1))) {
                                                token = identifierOrOperatorName();
                                                break;
                                            }
                                            break;
                                    }
                            }
                            token = literal();
                            break;
                    }
                } else {
                    token = pipe();
                }
                if (token == null) {
                    if (hasMoreChars()) {
                        token = new Token(-1, getXPath(), currentPosition(), endPosition());
                    } else {
                        token = new Token(-3, getXPath(), currentPosition(), endPosition());
                    }
                }
            }
            token = whitespace();
            if (token == null) {
                if (hasMoreChars()) {
                    token = new Token(-3, getXPath(), currentPosition(), endPosition());
                } else {
                    token = new Token(-1, getXPath(), currentPosition(), endPosition());
                }
            }
        } while (token.getTokenType() == -2);
        setPreviousToken(token);
        return token;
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
        Object obj = 1;
        while (true) {
            switch (LA(1)) {
                case '.':
                    if (obj == null) {
                        break;
                    }
                    obj = null;
                    consume();
                    continue;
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
                    continue;
                default:
                    break;
            }
            return new Token(29, getXPath(), currentPosition, currentPosition());
        }
    }

    private Token whitespace() {
        consume();
        while (hasMoreChars()) {
            char LA = LA(1);
            if (LA != '\t' && LA != '\n' && LA != '\r' && LA != ' ') {
                break;
            }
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
        char LA = LA(1);
        Token token;
        if (LA == Typography.less) {
            if (LA(2) == '=') {
                token = new Token(4, getXPath(), currentPosition(), currentPosition() + 2);
                consume();
            } else {
                token = new Token(3, getXPath(), currentPosition(), currentPosition() + 1);
            }
            consume();
            return token;
        } else if (LA != Typography.greater) {
            return null;
        } else {
            if (LA(2) == '=') {
                token = new Token(6, getXPath(), currentPosition(), currentPosition() + 2);
                consume();
            } else {
                token = new Token(5, getXPath(), currentPosition(), currentPosition() + 1);
            }
            consume();
            return token;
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
        if (LA(2) != IOUtils.DIR_SEPARATOR_UNIX) {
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
        i--;
        if (this.currentPosition + i >= endPosition()) {
            return CharCompanionObject.MAX_VALUE;
        }
        return getXPath().charAt(currentPosition() + i);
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
