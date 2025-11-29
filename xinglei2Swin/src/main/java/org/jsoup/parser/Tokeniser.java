package org.jsoup.parser;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.util.Arrays;
import kotlin.text.Typography;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.Token.TokenType;

final class Tokeniser {
    private static final char[] notCharRefCharsSorted = new char[]{'\t', '\n', '\r', '\f', ' ', Typography.less, Typography.amp};
    static final char replacementChar = '�';
    static final int[] win1252Extensions = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 8240, 352, 8249, 338, ErrorCode.NEEDDOWNLOAD_2, 381, ErrorCode.NEEDDOWNLOAD_4, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    static final int win1252ExtensionsStart = 128;
    Character charPending = new Character();
    private StringBuilder charsBuilder = new StringBuilder(1024);
    private String charsString = null;
    private final int[] codepointHolder = new int[1];
    Comment commentPending = new Comment();
    StringBuilder dataBuffer = new StringBuilder(1024);
    Doctype doctypePending = new Doctype();
    private Token emitPending;
    EndTag endPending = new EndTag();
    private final ParseErrorList errors;
    private boolean isEmitPending = false;
    private String lastStartTag;
    private final int[] multipointHolder = new int[2];
    private final CharacterReader reader;
    StartTag startPending = new StartTag();
    private TokeniserState state = TokeniserState.Data;
    Tag tagPending;

    boolean currentNodeInHtmlNS() {
        return true;
    }

    static {
        Arrays.sort(notCharRefCharsSorted);
    }

    Tokeniser(CharacterReader characterReader, ParseErrorList parseErrorList) {
        this.reader = characterReader;
        this.errors = parseErrorList;
    }

    Token read() {
        while (!this.isEmitPending) {
            this.state.read(this, this.reader);
        }
        StringBuilder stringBuilder = this.charsBuilder;
        if (stringBuilder.length() != 0) {
            String stringBuilder2 = stringBuilder.toString();
            stringBuilder.delete(0, stringBuilder.length());
            this.charsString = null;
            return this.charPending.data(stringBuilder2);
        }
        String str = this.charsString;
        if (str != null) {
            Token data = this.charPending.data(str);
            this.charsString = null;
            return data;
        }
        this.isEmitPending = false;
        return this.emitPending;
    }

    void emit(Token token) {
        Validate.isFalse(this.isEmitPending);
        this.emitPending = token;
        this.isEmitPending = true;
        TokenType tokenType = token.type;
        if (tokenType == TokenType.StartTag) {
            this.lastStartTag = ((StartTag) token).tagName;
        } else if (tokenType == TokenType.EndTag && ((EndTag) token).attributes != null) {
            error("Attributes incorrectly present on end tag");
        }
    }

    void emit(String str) {
        if (this.charsString == null) {
            this.charsString = str;
            return;
        }
        if (this.charsBuilder.length() == 0) {
            this.charsBuilder.append(this.charsString);
        }
        this.charsBuilder.append(str);
    }

    void emit(char[] cArr) {
        emit(String.valueOf(cArr));
    }

    void emit(int[] iArr) {
        emit(new String(iArr, 0, iArr.length));
    }

    void emit(char c) {
        emit(String.valueOf(c));
    }

    TokeniserState getState() {
        return this.state;
    }

    void transition(TokeniserState tokeniserState) {
        this.state = tokeniserState;
    }

    void advanceTransition(TokeniserState tokeniserState) {
        this.reader.advance();
        this.state = tokeniserState;
    }

    int[] consumeCharacterReference(java.lang.Character r9, boolean r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.reader;
        r0 = r0.isEmpty();
        r1 = 0;
        if (r0 == 0) goto L_0x000a;
    L_0x0009:
        return r1;
    L_0x000a:
        if (r9 == 0) goto L_0x0019;
    L_0x000c:
        r9 = r9.charValue();
        r0 = r8.reader;
        r0 = r0.current();
        if (r9 != r0) goto L_0x0019;
    L_0x0018:
        return r1;
    L_0x0019:
        r9 = r8.reader;
        r0 = notCharRefCharsSorted;
        r9 = r9.matchesAnySorted(r0);
        if (r9 == 0) goto L_0x0024;
    L_0x0023:
        return r1;
    L_0x0024:
        r9 = r8.codepointHolder;
        r0 = r8.reader;
        r0.mark();
        r0 = r8.reader;
        r2 = "#";
        r0 = r0.matchConsume(r2);
        r2 = "missing semicolon";
        r3 = ";";
        r4 = 0;
        if (r0 == 0) goto L_0x00b7;
    L_0x003a:
        r10 = r8.reader;
        r0 = "X";
        r10 = r10.matchConsumeIgnoreCase(r0);
        r0 = r8.reader;
        if (r10 == 0) goto L_0x004b;
    L_0x0046:
        r0 = r0.consumeHexSequence();
        goto L_0x004f;
    L_0x004b:
        r0 = r0.consumeDigitSequence();
    L_0x004f:
        r5 = r0.length();
        if (r5 != 0) goto L_0x0060;
    L_0x0055:
        r9 = "numeric reference with no numerals";
        r8.characterReferenceError(r9);
        r9 = r8.reader;
        r9.rewindToMark();
        return r1;
    L_0x0060:
        r1 = r8.reader;
        r1.unmark();
        r1 = r8.reader;
        r1 = r1.matchConsume(r3);
        if (r1 != 0) goto L_0x0070;
    L_0x006d:
        r8.characterReferenceError(r2);
    L_0x0070:
        if (r10 == 0) goto L_0x0075;
    L_0x0072:
        r10 = 16;
        goto L_0x0077;
    L_0x0075:
        r10 = 10;
    L_0x0077:
        r1 = -1;
        r10 = java.lang.Integer.valueOf(r0, r10);	 Catch:{ NumberFormatException -> 0x0081 }
        r10 = r10.intValue();	 Catch:{ NumberFormatException -> 0x0081 }
        goto L_0x0082;
    L_0x0081:
        r10 = -1;
    L_0x0082:
        if (r10 == r1) goto L_0x00ac;
    L_0x0084:
        r0 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        if (r10 < r0) goto L_0x008e;
    L_0x0089:
        r0 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;
        if (r10 <= r0) goto L_0x00ac;
    L_0x008e:
        r0 = 1114111; // 0x10ffff float:1.561202E-39 double:5.50444E-318;
        if (r10 <= r0) goto L_0x0094;
    L_0x0093:
        goto L_0x00ac;
    L_0x0094:
        r0 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        if (r10 < r0) goto L_0x00a9;
    L_0x0098:
        r1 = win1252Extensions;
        r1 = r1.length;
        r1 = r1 + r0;
        if (r10 >= r1) goto L_0x00a9;
    L_0x009e:
        r0 = "character is not a valid unicode code point";
        r8.characterReferenceError(r0);
        r0 = win1252Extensions;
        r10 = r10 + -128;
        r10 = r0[r10];
    L_0x00a9:
        r9[r4] = r10;
        return r9;
    L_0x00ac:
        r10 = "character outside of valid range";
        r8.characterReferenceError(r10);
        r10 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        r9[r4] = r10;
        return r9;
    L_0x00b7:
        r0 = r8.reader;
        r0 = r0.consumeLetterThenDigitSequence();
        r5 = r8.reader;
        r6 = 59;
        r5 = r5.matches(r6);
        r6 = org.jsoup.nodes.Entities.isBaseNamedEntity(r0);
        r7 = 1;
        if (r6 != 0) goto L_0x00d7;
    L_0x00cc:
        r6 = org.jsoup.nodes.Entities.isNamedEntity(r0);
        if (r6 == 0) goto L_0x00d5;
    L_0x00d2:
        if (r5 == 0) goto L_0x00d5;
    L_0x00d4:
        goto L_0x00d7;
    L_0x00d5:
        r6 = 0;
        goto L_0x00d8;
    L_0x00d7:
        r6 = 1;
    L_0x00d8:
        if (r6 != 0) goto L_0x00e7;
    L_0x00da:
        r9 = r8.reader;
        r9.rewindToMark();
        if (r5 == 0) goto L_0x00e6;
    L_0x00e1:
        r9 = "invalid named reference";
        r8.characterReferenceError(r9);
    L_0x00e6:
        return r1;
    L_0x00e7:
        if (r10 == 0) goto L_0x010d;
    L_0x00e9:
        r10 = r8.reader;
        r10 = r10.matchesLetter();
        if (r10 != 0) goto L_0x0107;
    L_0x00f1:
        r10 = r8.reader;
        r10 = r10.matchesDigit();
        if (r10 != 0) goto L_0x0107;
    L_0x00f9:
        r10 = r8.reader;
        r5 = 3;
        r5 = new char[r5];
        r5 = {61, 45, 95};
        r10 = r10.matchesAny(r5);
        if (r10 == 0) goto L_0x010d;
    L_0x0107:
        r9 = r8.reader;
        r9.rewindToMark();
        return r1;
    L_0x010d:
        r10 = r8.reader;
        r10.unmark();
        r10 = r8.reader;
        r10 = r10.matchConsume(r3);
        if (r10 != 0) goto L_0x011d;
    L_0x011a:
        r8.characterReferenceError(r2);
    L_0x011d:
        r10 = r8.multipointHolder;
        r10 = org.jsoup.nodes.Entities.codepointsForName(r0, r10);
        if (r10 != r7) goto L_0x012c;
    L_0x0125:
        r10 = r8.multipointHolder;
        r10 = r10[r4];
        r9[r4] = r10;
        return r9;
    L_0x012c:
        r9 = 2;
        if (r10 != r9) goto L_0x0132;
    L_0x012f:
        r9 = r8.multipointHolder;
        return r9;
    L_0x0132:
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r10 = "Unexpected characters returned for ";
        r9.append(r10);
        r9.append(r0);
        r9 = r9.toString();
        org.jsoup.helper.Validate.fail(r9);
        r9 = r8.multipointHolder;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.Tokeniser.consumeCharacterReference(java.lang.Character, boolean):int[]");
    }

    Tag createTagPending(boolean z) {
        this.tagPending = z ? this.startPending.reset() : this.endPending.reset();
        return this.tagPending;
    }

    void emitTagPending() {
        this.tagPending.finaliseTag();
        emit(this.tagPending);
    }

    void createCommentPending() {
        this.commentPending.reset();
    }

    void emitCommentPending() {
        emit(this.commentPending);
    }

    void createBogusCommentPending() {
        this.commentPending.reset();
        this.commentPending.bogus = true;
    }

    void createDoctypePending() {
        this.doctypePending.reset();
    }

    void emitDoctypePending() {
        emit(this.doctypePending);
    }

    void createTempBuffer() {
        Token.reset(this.dataBuffer);
    }

    boolean isAppropriateEndTagToken() {
        return this.lastStartTag != null && this.tagPending.name().equalsIgnoreCase(this.lastStartTag);
    }

    String appropriateEndTagName() {
        return this.lastStartTag;
    }

    void error(TokeniserState tokeniserState) {
        if (this.errors.canAddError()) {
            this.errors.add(new ParseError(this.reader.pos(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.reader.current()), tokeniserState));
        }
    }

    void eofError(TokeniserState tokeniserState) {
        if (this.errors.canAddError()) {
            this.errors.add(new ParseError(this.reader.pos(), "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    private void characterReferenceError(String str) {
        if (this.errors.canAddError()) {
            this.errors.add(new ParseError(this.reader.pos(), "Invalid character reference: %s", str));
        }
    }

    void error(String str) {
        if (this.errors.canAddError()) {
            this.errors.add(new ParseError(this.reader.pos(), str));
        }
    }

    String unescapeEntities(boolean z) {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (!this.reader.isEmpty()) {
            borrowBuilder.append(this.reader.consumeTo((char) Typography.amp));
            if (this.reader.matches((char) Typography.amp)) {
                this.reader.consume();
                int[] consumeCharacterReference = consumeCharacterReference(null, z);
                if (consumeCharacterReference != null) {
                    if (consumeCharacterReference.length != 0) {
                        borrowBuilder.appendCodePoint(consumeCharacterReference[0]);
                        if (consumeCharacterReference.length == 2) {
                            borrowBuilder.appendCodePoint(consumeCharacterReference[1]);
                        }
                    }
                }
                borrowBuilder.append(Typography.amp);
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }
}
