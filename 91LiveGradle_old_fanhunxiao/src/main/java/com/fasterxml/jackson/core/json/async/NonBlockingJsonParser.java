package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.async.ByteArrayFeeder;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.p059io.CharTypes;
import com.fasterxml.jackson.core.p059io.IOContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

public class NonBlockingJsonParser extends NonBlockingJsonParserBase implements ByteArrayFeeder {
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();
    private static final int[] _icUTF8 = CharTypes.getInputCodeUtf8();
    protected byte[] _inputBuffer = ParserMinimalBase.NO_BYTES;

    public NonBlockingJsonParser(IOContext iOContext, int i, ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
        super(iOContext, i, byteQuadsCanonicalizer);
    }

    /* access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.core.base.ParserBase
    public char _decodeEscaped() throws IOException {
        VersionUtil.throwInternal();
        throw null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonToken nextToken() throws IOException {
        int i = this._inputPtr;
        if (i >= this._inputEnd) {
            if (this._closed) {
                return null;
            }
            if (!this._endOfInput) {
                return JsonToken.NOT_AVAILABLE;
            }
            if (this._currToken == JsonToken.NOT_AVAILABLE) {
                return _finishTokenWithEOF();
            }
            return _eofAsNextToken();
        } else if (this._currToken == JsonToken.NOT_AVAILABLE) {
            return _finishToken();
        } else {
            this._numTypesValid = 0;
            this._tokenInputTotal = this._currInputProcessed + ((long) i);
            this._binaryValue = null;
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i + 1;
            int i2 = bArr[i] & 255;
            switch (this._majorState) {
                case 0:
                    return _startDocument(i2);
                case 1:
                    return _startValue(i2);
                case 2:
                    return _startFieldName(i2);
                case 3:
                    return _startFieldNameAfterComma(i2);
                case 4:
                    return _startValueExpectColon(i2);
                case 5:
                    return _startValue(i2);
                case 6:
                    return _startValueExpectComma(i2);
                default:
                    VersionUtil.throwInternal();
                    throw null;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final JsonToken _finishToken() throws IOException {
        int i = this._minorState;
        if (i == 1) {
            return _finishBOM(this._pending32);
        }
        if (i == 4) {
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            this._inputPtr = i2 + 1;
            return _startFieldName(bArr[i2] & 255);
        } else if (i != 5) {
            switch (i) {
                case 7:
                    return _parseEscapedName(this._quadLength, this._pending32, this._pendingBytes);
                case 8:
                    return _finishFieldWithEscape();
                case 9:
                    return _finishAposName(this._quadLength, this._pending32, this._pendingBytes);
                case 10:
                    return _finishUnquotedName(this._quadLength, this._pending32, this._pendingBytes);
                default:
                    switch (i) {
                        case 12:
                            byte[] bArr2 = this._inputBuffer;
                            int i3 = this._inputPtr;
                            this._inputPtr = i3 + 1;
                            return _startValue(bArr2[i3] & 255);
                        case 13:
                            byte[] bArr3 = this._inputBuffer;
                            int i4 = this._inputPtr;
                            this._inputPtr = i4 + 1;
                            return _startValueExpectComma(bArr3[i4] & 255);
                        case 14:
                            byte[] bArr4 = this._inputBuffer;
                            int i5 = this._inputPtr;
                            this._inputPtr = i5 + 1;
                            return _startValueExpectColon(bArr4[i5] & 255);
                        case 15:
                            byte[] bArr5 = this._inputBuffer;
                            int i6 = this._inputPtr;
                            this._inputPtr = i6 + 1;
                            return _startValueAfterComma(bArr5[i6] & 255);
                        case 16:
                            return _finishKeywordToken("null", this._pending32, JsonToken.VALUE_NULL);
                        case 17:
                            return _finishKeywordToken("true", this._pending32, JsonToken.VALUE_TRUE);
                        case 18:
                            return _finishKeywordToken("false", this._pending32, JsonToken.VALUE_FALSE);
                        case 19:
                            return _finishNonStdToken(this._nonStdTokenType, this._pending32);
                        default:
                            switch (i) {
                                case 23:
                                    byte[] bArr6 = this._inputBuffer;
                                    int i7 = this._inputPtr;
                                    this._inputPtr = i7 + 1;
                                    return _finishNumberMinus(bArr6[i7] & 255);
                                case 24:
                                    return _finishNumberLeadingZeroes();
                                case 25:
                                    return _finishNumberLeadingNegZeroes();
                                case 26:
                                    return _finishNumberIntegralPart(this._textBuffer.getBufferWithoutReset(), this._textBuffer.getCurrentSegmentSize());
                                default:
                                    switch (i) {
                                        case 30:
                                            return _finishFloatFraction();
                                        case 31:
                                            byte[] bArr7 = this._inputBuffer;
                                            int i8 = this._inputPtr;
                                            this._inputPtr = i8 + 1;
                                            return _finishFloatExponent(true, bArr7[i8] & 255);
                                        case 32:
                                            byte[] bArr8 = this._inputBuffer;
                                            int i9 = this._inputPtr;
                                            this._inputPtr = i9 + 1;
                                            return _finishFloatExponent(false, bArr8[i9] & 255);
                                        default:
                                            switch (i) {
                                                case 40:
                                                    return _finishRegularString();
                                                case 41:
                                                    int _decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
                                                    if (_decodeSplitEscaped < 0) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    this._textBuffer.append((char) _decodeSplitEscaped);
                                                    if (this._minorStateAfterSplit == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 42:
                                                    TextBuffer textBuffer = this._textBuffer;
                                                    int i10 = this._pending32;
                                                    byte[] bArr9 = this._inputBuffer;
                                                    int i11 = this._inputPtr;
                                                    this._inputPtr = i11 + 1;
                                                    textBuffer.append((char) _decodeUTF8_2(i10, bArr9[i11]));
                                                    if (this._minorStateAfterSplit == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 43:
                                                    int i12 = this._pending32;
                                                    int i13 = this._pendingBytes;
                                                    byte[] bArr10 = this._inputBuffer;
                                                    int i14 = this._inputPtr;
                                                    this._inputPtr = i14 + 1;
                                                    if (!_decodeSplitUTF8_3(i12, i13, bArr10[i14])) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    if (this._minorStateAfterSplit == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 44:
                                                    int i15 = this._pending32;
                                                    int i16 = this._pendingBytes;
                                                    byte[] bArr11 = this._inputBuffer;
                                                    int i17 = this._inputPtr;
                                                    this._inputPtr = i17 + 1;
                                                    if (!_decodeSplitUTF8_4(i15, i16, bArr11[i17])) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    if (this._minorStateAfterSplit == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 45:
                                                    return _finishAposString();
                                                default:
                                                    switch (i) {
                                                        case 50:
                                                            return _finishErrorToken();
                                                        case 51:
                                                            return _startSlashComment(this._pending32);
                                                        case 52:
                                                            return _finishCComment(this._pending32, true);
                                                        case 53:
                                                            return _finishCComment(this._pending32, false);
                                                        case 54:
                                                            return _finishCppComment(this._pending32);
                                                        case 55:
                                                            return _finishHashComment(this._pending32);
                                                        default:
                                                            VersionUtil.throwInternal();
                                                            throw null;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } else {
            byte[] bArr12 = this._inputBuffer;
            int i18 = this._inputPtr;
            this._inputPtr = i18 + 1;
            return _startFieldNameAfterComma(bArr12[i18] & 255);
        }
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* access modifiers changed from: protected */
    public final JsonToken _finishTokenWithEOF() throws IOException {
        int i = this._minorState;
        if (i == 3) {
            return _eofAsNextToken();
        }
        if (i == 12) {
            return _eofAsNextToken();
        }
        if (i != 50) {
            switch (i) {
                case 16:
                    int i2 = this._pending32;
                    JsonToken jsonToken = JsonToken.VALUE_NULL;
                    _finishKeywordTokenWithEOF("null", i2, jsonToken);
                    return jsonToken;
                case 17:
                    int i3 = this._pending32;
                    JsonToken jsonToken2 = JsonToken.VALUE_TRUE;
                    _finishKeywordTokenWithEOF("true", i3, jsonToken2);
                    return jsonToken2;
                case 18:
                    int i4 = this._pending32;
                    JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
                    _finishKeywordTokenWithEOF("false", i4, jsonToken3);
                    return jsonToken3;
                case 19:
                    return _finishNonStdTokenWithEOF(this._nonStdTokenType, this._pending32);
                default:
                    switch (i) {
                        case 24:
                        case 25:
                            return _valueCompleteInt(0, "0");
                        case 26:
                            int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                            if (this._numberNegative) {
                                currentSegmentSize--;
                            }
                            this._intLength = currentSegmentSize;
                            JsonToken jsonToken4 = JsonToken.VALUE_NUMBER_INT;
                            _valueComplete(jsonToken4);
                            return jsonToken4;
                        default:
                            switch (i) {
                                case 30:
                                    this._expLength = 0;
                                    break;
                                case 31:
                                    _reportInvalidEOF(": was expecting fraction after exponent marker", JsonToken.VALUE_NUMBER_FLOAT);
                                    throw null;
                                case 32:
                                    break;
                                default:
                                    switch (i) {
                                        case 52:
                                        case 53:
                                            _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                            throw null;
                                        case 54:
                                        case 55:
                                            return _eofAsNextToken();
                                        default:
                                            _reportInvalidEOF(": was expecting rest of token (internal state: " + this._minorState + ")", this._currToken);
                                            throw null;
                                    }
                            }
                            JsonToken jsonToken5 = JsonToken.VALUE_NUMBER_FLOAT;
                            _valueComplete(jsonToken5);
                            return jsonToken5;
                    }
            }
        } else {
            _finishErrorTokenWithEOF();
            throw null;
        }
    }

    private final JsonToken _startDocument(int i) throws IOException {
        int i2 = i & 255;
        if (i2 == 239 && this._minorState != 1) {
            return _finishBOM(1);
        }
        while (i2 <= 32) {
            if (i2 != 32) {
                if (i2 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i2 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i2 != 9) {
                    _throwInvalidSpace(i2);
                    throw null;
                }
            }
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._minorState = 3;
                if (this._closed) {
                    return null;
                }
                if (this._endOfInput) {
                    return _eofAsNextToken();
                }
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i3 + 1;
            i2 = bArr[i3] & 255;
        }
        return _startValue(i2);
    }

    private final JsonToken _finishBOM(int i) throws IOException {
        while (true) {
            int i2 = this._inputPtr;
            if (i2 < this._inputEnd) {
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i2 + 1;
                int i3 = bArr[i2] & 255;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            this._currInputProcessed -= 3;
                            return _startDocument(i3);
                        }
                    } else if (i3 != 191) {
                        _reportError("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(i3));
                        throw null;
                    }
                } else if (i3 != 187) {
                    _reportError("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(i3));
                    throw null;
                }
                i++;
            } else {
                this._pending32 = i;
                this._minorState = 1;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
        }
    }

    private final JsonToken _startFieldName(int i) throws IOException {
        String _fastParseName;
        if (i > 32 || (i = _skipWS(i)) > 0) {
            _updateTokenLocation();
            if (i != 34) {
                if (i == 125) {
                    return _closeObjectScope();
                }
                return _handleOddName(i);
            } else if (this._inputPtr + 13 > this._inputEnd || (_fastParseName = _fastParseName()) == null) {
                return _parseEscapedName(0, 0, 0);
            } else {
                return _fieldComplete(_fastParseName);
            }
        } else {
            this._minorState = 4;
            return this._currToken;
        }
    }

    private final JsonToken _startFieldNameAfterComma(int i) throws IOException {
        String _fastParseName;
        if (i <= 32 && (i = _skipWS(i)) <= 0) {
            this._minorState = 5;
            return this._currToken;
        } else if (i == 44) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 4;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b = this._inputBuffer[i2];
            this._inputPtr = i2 + 1;
            byte b2 = b;
            if (b <= 32) {
                int _skipWS = _skipWS(b);
                b2 = _skipWS;
                if (_skipWS <= 0) {
                    this._minorState = 4;
                    return this._currToken;
                }
            }
            _updateTokenLocation();
            if (b2 != 34) {
                if (b2 != 125 || !JsonParser.Feature.ALLOW_TRAILING_COMMA.enabledIn(this._features)) {
                    return _handleOddName(b2 == 1 ? 1 : 0);
                }
                return _closeObjectScope();
            } else if (this._inputPtr + 13 > this._inputEnd || (_fastParseName = _fastParseName()) == null) {
                return _parseEscapedName(0, 0, 0);
            } else {
                return _fieldComplete(_fastParseName);
            }
        } else if (i == 125) {
            return _closeObjectScope();
        } else {
            if (i == 35) {
                return _finishHashComment(5);
            }
            if (i == 47) {
                return _startSlashComment(5);
            }
            _reportUnexpectedChar(i, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            throw null;
        }
    }

    private final JsonToken _startValue(int i) throws IOException {
        if (i > 32 || (i = _skipWS(i)) > 0) {
            _updateTokenLocation();
            if (i == 34) {
                return _startString();
            }
            if (i == 35) {
                return _finishHashComment(12);
            }
            if (i == 45) {
                return _startNegativeNumber();
            }
            if (i == 91) {
                return _startArrayScope();
            }
            if (i == 93) {
                return _closeArrayScope();
            }
            if (i == 102) {
                return _startFalseToken();
            }
            if (i == 110) {
                return _startNullToken();
            }
            if (i == 116) {
                return _startTrueToken();
            }
            if (i == 123) {
                return _startObjectScope();
            }
            if (i == 125) {
                return _closeObjectScope();
            }
            switch (i) {
                case 47:
                    return _startSlashComment(12);
                case 48:
                    return _startNumberLeadingZero();
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    return _startPositiveNumber(i);
                default:
                    return _startUnexpectedValue(false, i);
            }
        } else {
            this._minorState = 12;
            return this._currToken;
        }
    }

    private final JsonToken _startValueExpectComma(int i) throws IOException {
        if (i <= 32 && (i = _skipWS(i)) <= 0) {
            this._minorState = 13;
            return this._currToken;
        } else if (i == 44) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 15;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b = this._inputBuffer[i2];
            this._inputPtr = i2 + 1;
            byte b2 = b;
            if (b <= 32) {
                int _skipWS = _skipWS(b);
                b2 = _skipWS;
                if (_skipWS <= 0) {
                    this._minorState = 15;
                    return this._currToken;
                }
            }
            _updateTokenLocation();
            if (b2 == 34) {
                return _startString();
            }
            if (b2 == 35) {
                return _finishHashComment(15);
            }
            if (b2 == 45) {
                return _startNegativeNumber();
            }
            if (b2 == 91) {
                return _startArrayScope();
            }
            if (b2 != 93) {
                if (b2 == 102) {
                    return _startFalseToken();
                }
                if (b2 == 110) {
                    return _startNullToken();
                }
                if (b2 == 116) {
                    return _startTrueToken();
                }
                if (b2 == 123) {
                    return _startObjectScope();
                }
                if (b2 != 125) {
                    switch (b2) {
                        case 47:
                            return _startSlashComment(15);
                        case 48:
                            return _startNumberLeadingZero();
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                            return _startPositiveNumber(b2);
                    }
                } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                    return _closeObjectScope();
                }
            } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                return _closeArrayScope();
            }
            return _startUnexpectedValue(true, b2 == 1 ? 1 : 0);
        } else if (i == 93) {
            return _closeArrayScope();
        } else {
            if (i == 125) {
                return _closeObjectScope();
            }
            if (i == 47) {
                return _startSlashComment(13);
            }
            if (i == 35) {
                return _finishHashComment(13);
            }
            _reportUnexpectedChar(i, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            throw null;
        }
    }

    private final JsonToken _startValueExpectColon(int i) throws IOException {
        if (i <= 32 && (i = _skipWS(i)) <= 0) {
            this._minorState = 14;
            return this._currToken;
        } else if (i == 58) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 12;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b = this._inputBuffer[i2];
            this._inputPtr = i2 + 1;
            byte b2 = b;
            if (b <= 32) {
                int _skipWS = _skipWS(b);
                b2 = _skipWS;
                if (_skipWS <= 0) {
                    this._minorState = 12;
                    return this._currToken;
                }
            }
            _updateTokenLocation();
            if (b2 == 34) {
                return _startString();
            }
            if (b2 == 35) {
                return _finishHashComment(12);
            }
            if (b2 == 45) {
                return _startNegativeNumber();
            }
            if (b2 == 91) {
                return _startArrayScope();
            }
            if (b2 == 102) {
                return _startFalseToken();
            }
            if (b2 == 110) {
                return _startNullToken();
            }
            if (b2 == 116) {
                return _startTrueToken();
            }
            if (b2 == 123) {
                return _startObjectScope();
            }
            switch (b2) {
                case 47:
                    return _startSlashComment(12);
                case 48:
                    return _startNumberLeadingZero();
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    return _startPositiveNumber(b2 == 1 ? 1 : 0);
                default:
                    return _startUnexpectedValue(false, b2);
            }
        } else if (i == 47) {
            return _startSlashComment(14);
        } else {
            if (i == 35) {
                return _finishHashComment(14);
            }
            _reportUnexpectedChar(i, "was expecting a colon to separate field name and value");
            throw null;
        }
    }

    private final JsonToken _startValueAfterComma(int i) throws IOException {
        if (i > 32 || (i = _skipWS(i)) > 0) {
            _updateTokenLocation();
            if (i == 34) {
                return _startString();
            }
            if (i == 35) {
                return _finishHashComment(15);
            }
            if (i == 45) {
                return _startNegativeNumber();
            }
            if (i == 91) {
                return _startArrayScope();
            }
            if (i != 93) {
                if (i == 102) {
                    return _startFalseToken();
                }
                if (i == 110) {
                    return _startNullToken();
                }
                if (i == 116) {
                    return _startTrueToken();
                }
                if (i == 123) {
                    return _startObjectScope();
                }
                if (i != 125) {
                    switch (i) {
                        case 47:
                            return _startSlashComment(15);
                        case 48:
                            return _startNumberLeadingZero();
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                            return _startPositiveNumber(i);
                    }
                } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                    return _closeObjectScope();
                }
            } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                return _closeArrayScope();
            }
            return _startUnexpectedValue(true, i);
        }
        this._minorState = 15;
        return this._currToken;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        if (r3 == 44) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r1._parsingContext.inArray() != false) goto L_0x002c;
     */
    public JsonToken _startUnexpectedValue(boolean z, int i) throws IOException {
        if (i != 39) {
            if (i == 73) {
                return _finishNonStdToken(1, 1);
            }
            if (i == 78) {
                return _finishNonStdToken(0, 1);
            }
            if (i != 93) {
                if (i != 125) {
                    if (i == 43) {
                        return _finishNonStdToken(2, 1);
                    }
                }
            }
            if (isEnabled(JsonParser.Feature.ALLOW_MISSING_VALUES)) {
                this._inputPtr--;
                JsonToken jsonToken = JsonToken.VALUE_NULL;
                _valueComplete(jsonToken);
                return jsonToken;
            }
        } else if (isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return _startAposString();
        }
        _reportUnexpectedChar(i, "expected a valid value (number, String, array, object, 'true', 'false' or 'null')");
        throw null;
    }

    private final int _skipWS(int i) throws IOException {
        do {
            if (i != 32) {
                if (i == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i != 9) {
                    _throwInvalidSpace(i);
                    throw null;
                }
            }
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._currToken = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            i = bArr[i2] & 255;
        } while (i <= 32);
        return i;
    }

    private final JsonToken _startSlashComment(int i) throws IOException {
        if (JsonParser.Feature.ALLOW_COMMENTS.enabledIn(this._features)) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._pending32 = i;
                this._minorState = 51;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            byte b = bArr[i2];
            if (b == 42) {
                return _finishCComment(i, false);
            }
            if (b == 47) {
                return _finishCppComment(i);
            }
            _reportUnexpectedChar(b & 255, "was expecting either '*' or '/' for a comment");
            throw null;
        }
        _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        throw null;
    }

    private final JsonToken _finishHashComment(int i) throws IOException {
        if (JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this._features)) {
            while (true) {
                int i2 = this._inputPtr;
                if (i2 >= this._inputEnd) {
                    this._minorState = 55;
                    this._pending32 = i;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken;
                    return jsonToken;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i2 + 1;
                int i3 = bArr[i2] & 255;
                if (i3 < 32) {
                    if (i3 == 10) {
                        this._currInputRow++;
                        this._currInputRowStart = this._inputPtr;
                        break;
                    } else if (i3 == 13) {
                        this._currInputRowAlt++;
                        this._currInputRowStart = this._inputPtr;
                        break;
                    } else if (i3 != 9) {
                        _throwInvalidSpace(i3);
                        throw null;
                    }
                }
            }
            return _startAfterComment(i);
        }
        _reportUnexpectedChar(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        throw null;
    }

    private final JsonToken _finishCppComment(int i) throws IOException {
        while (true) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 54;
                this._pending32 = i;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 < 32) {
                if (i3 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                    break;
                } else if (i3 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                    break;
                } else if (i3 != 9) {
                    _throwInvalidSpace(i3);
                    throw null;
                }
            }
        }
        return _startAfterComment(i);
    }

    private final JsonToken _finishCComment(int i, boolean z) throws IOException {
        while (true) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = z ? 52 : 53;
                this._pending32 = i;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 < 32) {
                if (i3 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i3 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i3 != 9) {
                    _throwInvalidSpace(i3);
                    throw null;
                }
            } else if (i3 == 42) {
                z = true;
            } else if (i3 == 47 && z) {
                return _startAfterComment(i);
            }
            z = false;
        }
    }

    private final JsonToken _startAfterComment(int i) throws IOException {
        int i2 = this._inputPtr;
        if (i2 >= this._inputEnd) {
            this._minorState = i;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i2 + 1;
        int i3 = bArr[i2] & 255;
        if (i == 4) {
            return _startFieldName(i3);
        }
        if (i == 5) {
            return _startFieldNameAfterComma(i3);
        }
        switch (i) {
            case 12:
                return _startValue(i3);
            case 13:
                return _startValueExpectComma(i3);
            case 14:
                return _startValueExpectColon(i3);
            case 15:
                return _startValueAfterComma(i3);
            default:
                VersionUtil.throwInternal();
                throw null;
        }
    }

    /* access modifiers changed from: protected */
    public JsonToken _startFalseToken() throws IOException {
        int i;
        int i2 = this._inputPtr;
        if (i2 + 4 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            if (bArr[i2] == 97) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 115) {
                        int i6 = i5 + 1;
                        if (bArr[i5] == 101 && ((i = bArr[i6] & 255) < 48 || i == 93 || i == 125)) {
                            this._inputPtr = i6;
                            JsonToken jsonToken = JsonToken.VALUE_FALSE;
                            _valueComplete(jsonToken);
                            return jsonToken;
                        }
                    }
                }
            }
        }
        this._minorState = 18;
        return _finishKeywordToken("false", 1, JsonToken.VALUE_FALSE);
    }

    /* access modifiers changed from: protected */
    public JsonToken _startTrueToken() throws IOException {
        int i;
        int i2 = this._inputPtr;
        if (i2 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            if (bArr[i2] == 114) {
                int i4 = i3 + 1;
                if (bArr[i3] == 117) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 101 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this._inputPtr = i5;
                        JsonToken jsonToken = JsonToken.VALUE_TRUE;
                        _valueComplete(jsonToken);
                        return jsonToken;
                    }
                }
            }
        }
        this._minorState = 17;
        return _finishKeywordToken("true", 1, JsonToken.VALUE_TRUE);
    }

    /* access modifiers changed from: protected */
    public JsonToken _startNullToken() throws IOException {
        int i;
        int i2 = this._inputPtr;
        if (i2 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            if (bArr[i2] == 117) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 108 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this._inputPtr = i5;
                        JsonToken jsonToken = JsonToken.VALUE_NULL;
                        _valueComplete(jsonToken);
                        return jsonToken;
                    }
                }
            }
        }
        this._minorState = 16;
        return _finishKeywordToken("null", 1, JsonToken.VALUE_NULL);
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishKeywordToken(String str, int i, JsonToken jsonToken) throws IOException {
        int length = str.length();
        while (true) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._pending32 = i;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte b = this._inputBuffer[i2];
            if (i == length) {
                if (b < 48 || b == 93 || b == 125) {
                    _valueComplete(jsonToken);
                    return jsonToken;
                }
            } else if (b != str.charAt(i)) {
                break;
            } else {
                i++;
                this._inputPtr++;
            }
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(str, 0, i);
        return _finishErrorToken();
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishKeywordTokenWithEOF(String str, int i, JsonToken jsonToken) throws IOException {
        if (i == str.length()) {
            this._currToken = jsonToken;
            return jsonToken;
        }
        this._textBuffer.resetWithCopy(str, 0, i);
        _finishErrorTokenWithEOF();
        throw null;
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishNonStdToken(int i, int i2) throws IOException {
        String _nonStdToken = _nonStdToken(i);
        int length = _nonStdToken.length();
        while (true) {
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._nonStdTokenType = i;
                this._pending32 = i2;
                this._minorState = 19;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b = this._inputBuffer[i3];
            if (i2 == length) {
                if (b < 48 || b == 93 || b == 125) {
                    return _valueNonStdNumberComplete(i);
                }
            } else if (b != _nonStdToken.charAt(i2)) {
                break;
            } else {
                i2++;
                this._inputPtr++;
            }
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(_nonStdToken, 0, i2);
        return _finishErrorToken();
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishNonStdTokenWithEOF(int i, int i2) throws IOException {
        String _nonStdToken = _nonStdToken(i);
        if (i2 == _nonStdToken.length()) {
            return _valueNonStdNumberComplete(i);
        }
        this._textBuffer.resetWithCopy(_nonStdToken, 0, i2);
        _finishErrorTokenWithEOF();
        throw null;
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishErrorToken() throws IOException {
        do {
            int i = this._inputPtr;
            if (i < this._inputEnd) {
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i + 1;
                char c = (char) bArr[i];
                if (!Character.isJavaIdentifierPart(c)) {
                    break;
                }
                this._textBuffer.append(c);
            } else {
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
        } while (this._textBuffer.size() < 256);
        _reportErrorToken(this._textBuffer.contentsAsString());
        throw null;
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishErrorTokenWithEOF() throws IOException {
        _reportErrorToken(this._textBuffer.contentsAsString());
        throw null;
    }

    /* access modifiers changed from: protected */
    public JsonToken _reportErrorToken(String str) throws IOException {
        _reportError("Unrecognized token '%s': was expecting %s", this._textBuffer.contentsAsString(), "'null', 'true' or 'false'");
        throw null;
    }

    /* access modifiers changed from: protected */
    public JsonToken _startPositiveNumber(int i) throws IOException {
        this._numberNegative = false;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment[0] = (char) i;
        int i2 = this._inputPtr;
        if (i2 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i3 = this._inputBuffer[i2] & 255;
        int i4 = 1;
        while (true) {
            if (i3 < 48) {
                if (i3 == 46) {
                    this._intLength = i4;
                    this._inputPtr++;
                    return _startFloat(emptyAndGetCurrentSegment, i4, i3);
                }
            } else if (i3 <= 57) {
                if (i4 >= emptyAndGetCurrentSegment.length) {
                    emptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                }
                int i5 = i4 + 1;
                emptyAndGetCurrentSegment[i4] = (char) i3;
                int i6 = this._inputPtr + 1;
                this._inputPtr = i6;
                if (i6 >= this._inputEnd) {
                    this._minorState = 26;
                    this._textBuffer.setCurrentLength(i5);
                    JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken2;
                    return jsonToken2;
                }
                i3 = this._inputBuffer[this._inputPtr] & 255;
                i4 = i5;
            } else if (i3 == 101 || i3 == 69) {
                this._intLength = i4;
                this._inputPtr++;
                return _startFloat(emptyAndGetCurrentSegment, i4, i3);
            }
        }
        this._intLength = i4;
        this._textBuffer.setCurrentLength(i4);
        JsonToken jsonToken3 = JsonToken.VALUE_NUMBER_INT;
        _valueComplete(jsonToken3);
        return jsonToken3;
    }

    /* access modifiers changed from: protected */
    public JsonToken _startNegativeNumber() throws IOException {
        this._numberNegative = true;
        int i = this._inputPtr;
        if (i >= this._inputEnd) {
            this._minorState = 23;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i + 1;
        int i2 = bArr[i] & 255;
        if (i2 > 48) {
            int i3 = 2;
            if (i2 <= 57) {
                char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment[0] = '-';
                emptyAndGetCurrentSegment[1] = (char) i2;
                int i4 = this._inputPtr;
                if (i4 >= this._inputEnd) {
                    this._minorState = 26;
                    this._textBuffer.setCurrentLength(2);
                    this._intLength = 1;
                    JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken2;
                    return jsonToken2;
                }
                byte b = this._inputBuffer[i4];
                while (true) {
                    if (b < 48) {
                        if (b == 46) {
                            this._intLength = i3 - 1;
                            this._inputPtr++;
                            return _startFloat(emptyAndGetCurrentSegment, i3, b == 1 ? 1 : 0);
                        }
                    } else if (b <= 57) {
                        if (i3 >= emptyAndGetCurrentSegment.length) {
                            emptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                        }
                        int i5 = i3 + 1;
                        emptyAndGetCurrentSegment[i3] = (char) b;
                        int i6 = this._inputPtr + 1;
                        this._inputPtr = i6;
                        if (i6 >= this._inputEnd) {
                            this._minorState = 26;
                            this._textBuffer.setCurrentLength(i5);
                            JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                            this._currToken = jsonToken3;
                            return jsonToken3;
                        }
                        i3 = i5;
                        b = this._inputBuffer[this._inputPtr] & 255;
                    } else if (b == 101 || b == 69) {
                        this._intLength = i3 - 1;
                        this._inputPtr++;
                        return _startFloat(emptyAndGetCurrentSegment, i3, b);
                    }
                }
                this._intLength = i3 - 1;
                this._textBuffer.setCurrentLength(i3);
                JsonToken jsonToken4 = JsonToken.VALUE_NUMBER_INT;
                _valueComplete(jsonToken4);
                return jsonToken4;
            } else if (i2 == 73) {
                return _finishNonStdToken(3, 2);
            } else {
                reportUnexpectedNumberChar(i2, "expected digit (0-9) to follow minus sign, for valid numeric value");
                throw null;
            }
        } else if (i2 == 48) {
            return _finishNumberLeadingNegZeroes();
        } else {
            reportUnexpectedNumberChar(i2, "expected digit (0-9) to follow minus sign, for valid numeric value");
            throw null;
        }
    }

    /* access modifiers changed from: protected */
    public JsonToken _startNumberLeadingZero() throws IOException {
        int i = this._inputPtr;
        if (i >= this._inputEnd) {
            this._minorState = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i2 = i + 1;
        int i3 = this._inputBuffer[i] & 255;
        if (i3 < 48) {
            if (i3 == 46) {
                this._inputPtr = i2;
                this._intLength = 1;
                char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment[0] = '0';
                return _startFloat(emptyAndGetCurrentSegment, 1, i3);
            }
        } else if (i3 <= 57) {
            return _finishNumberLeadingZeroes();
        } else {
            if (i3 == 101 || i3 == 69) {
                this._inputPtr = i2;
                this._intLength = 1;
                char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment2[0] = '0';
                return _startFloat(emptyAndGetCurrentSegment2, 1, i3);
            } else if (!(i3 == 93 || i3 == 125)) {
                reportUnexpectedNumberChar(i3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                throw null;
            }
        }
        return _valueCompleteInt(0, "0");
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishNumberMinus(int i) throws IOException {
        if (i <= 48) {
            if (i == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            reportUnexpectedNumberChar(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
            throw null;
        } else if (i <= 57) {
            char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
            emptyAndGetCurrentSegment[0] = '-';
            emptyAndGetCurrentSegment[1] = (char) i;
            this._intLength = 1;
            return _finishNumberIntegralPart(emptyAndGetCurrentSegment, 2);
        } else if (i == 73) {
            return _finishNonStdToken(3, 2);
        } else {
            reportUnexpectedNumberChar(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
            throw null;
        }
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishNumberLeadingZeroes() throws IOException {
        int i;
        do {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 24;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            i = bArr[i2] & 255;
            if (i < 48) {
                if (i == 46) {
                    char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment[0] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment, 1, i);
                }
            } else if (i > 57) {
                if (i == 101 || i == 69) {
                    char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment2[0] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment2, 1, i);
                } else if (!(i == 93 || i == 125)) {
                    reportUnexpectedNumberChar(i, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                    throw null;
                }
            } else if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                reportInvalidNumber("Leading zeroes not allowed");
                throw null;
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (i == 48);
        char[] emptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment3[0] = (char) i;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment3, 1);
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishNumberLeadingNegZeroes() throws IOException {
        int i;
        do {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 25;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            i = bArr[i2] & 255;
            if (i < 48) {
                if (i == 46) {
                    char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment[0] = '-';
                    emptyAndGetCurrentSegment[1] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment, 2, i);
                }
            } else if (i > 57) {
                if (i == 101 || i == 69) {
                    char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment2[0] = '-';
                    emptyAndGetCurrentSegment2[1] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment2, 2, i);
                } else if (!(i == 93 || i == 125)) {
                    reportUnexpectedNumberChar(i, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                    throw null;
                }
            } else if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                reportInvalidNumber("Leading zeroes not allowed");
                throw null;
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (i == 48);
        char[] emptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment3[0] = '-';
        emptyAndGetCurrentSegment3[1] = (char) i;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment3, 2);
    }

    /* access modifiers changed from: protected */
    public JsonToken _finishNumberIntegralPart(char[] cArr, int i) throws IOException {
        int i2 = this._numberNegative ? -1 : 0;
        while (true) {
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(i);
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i4 = this._inputBuffer[i3] & 255;
            if (i4 < 48) {
                if (i4 == 46) {
                    this._intLength = i2 + i;
                    this._inputPtr = i3 + 1;
                    return _startFloat(cArr, i, i4);
                }
            } else if (i4 <= 57) {
                this._inputPtr = i3 + 1;
                if (i >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                cArr[i] = (char) i4;
                i++;
            } else if (i4 == 101 || i4 == 69) {
                this._intLength = i2 + i;
                this._inputPtr++;
                return _startFloat(cArr, i, i4);
            }
        }
        this._intLength = i2 + i;
        this._textBuffer.setCurrentLength(i);
        JsonToken jsonToken2 = JsonToken.VALUE_NUMBER_INT;
        _valueComplete(jsonToken2);
        return jsonToken2;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0118  */
    public JsonToken _startFloat(char[] cArr, int i, int i2) throws IOException {
        char[] cArr2;
        int i3;
        int i4;
        byte b;
        int i5 = 0;
        if (i2 == 46) {
            if (i >= cArr.length) {
                cArr = this._textBuffer.expandCurrentSegment();
            }
            cArr[i] = '.';
            int i6 = i + 1;
            char[] cArr3 = cArr;
            i3 = 0;
            while (true) {
                int i7 = this._inputPtr;
                if (i7 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i6);
                    this._minorState = 30;
                    this._fractLength = i3;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken;
                    return jsonToken;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i7 + 1;
                b = bArr[i7];
                if (b < 48 || b > 57) {
                    int i8 = b & 255;
                } else {
                    if (i6 >= cArr3.length) {
                        cArr3 = this._textBuffer.expandCurrentSegment();
                    }
                    cArr3[i6] = (char) b;
                    i3++;
                    i6++;
                }
            }
            int i82 = b & 255;
            if (i3 != 0) {
                i4 = i6;
                cArr2 = cArr3;
                i2 = i82;
            } else {
                reportUnexpectedNumberChar(i82, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            i4 = i;
            cArr2 = cArr;
            i3 = 0;
        }
        this._fractLength = i3;
        if (i2 == 101 || i2 == 69) {
            if (i4 >= cArr2.length) {
                cArr2 = this._textBuffer.expandCurrentSegment();
            }
            int i9 = i4 + 1;
            cArr2[i4] = (char) i2;
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i9);
                this._minorState = 31;
                this._expLength = 0;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i10 + 1;
            byte b2 = bArr2[i10];
            if (b2 == 45 || b2 == 43) {
                if (i9 >= cArr2.length) {
                    cArr2 = this._textBuffer.expandCurrentSegment();
                }
                i4 = i9 + 1;
                cArr2[i9] = (char) b2;
                int i11 = this._inputPtr;
                if (i11 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i4);
                    this._minorState = 32;
                    this._expLength = 0;
                    JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken3;
                    return jsonToken3;
                }
                byte[] bArr3 = this._inputBuffer;
                this._inputPtr = i11 + 1;
                b2 = bArr3[i11];
                if (b2 >= 48 || b2 > 57) {
                    int i12 = b2 & 255;
                    if (i5 == 0) {
                        reportUnexpectedNumberChar(i12, "Exponent indicator not followed by a digit");
                        throw null;
                    }
                } else {
                    i5++;
                    if (i4 >= cArr2.length) {
                        cArr2 = this._textBuffer.expandCurrentSegment();
                    }
                    i9 = i4 + 1;
                    cArr2[i4] = (char) b2;
                    int i13 = this._inputPtr;
                    if (i13 >= this._inputEnd) {
                        this._textBuffer.setCurrentLength(i9);
                        this._minorState = 32;
                        this._expLength = i5;
                        JsonToken jsonToken4 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken4;
                    } else {
                        byte[] bArr4 = this._inputBuffer;
                        this._inputPtr = i13 + 1;
                        b2 = bArr4[i13];
                    }
                    this._textBuffer.setCurrentLength(i9);
                    this._minorState = 32;
                    this._expLength = i5;
                    JsonToken jsonToken42 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken42;
                    return jsonToken42;
                }
            }
            i4 = i9;
            if (b2 >= 48) {
            }
            int i122 = b2 & 255;
            if (i5 == 0) {
            }
        }
        this._inputPtr--;
        this._textBuffer.setCurrentLength(i4);
        this._expLength = i5;
        JsonToken jsonToken5 = JsonToken.VALUE_NUMBER_FLOAT;
        _valueComplete(jsonToken5);
        return jsonToken5;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0090  */
    public JsonToken _finishFloatFraction() throws IOException {
        int i = this._fractLength;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            this._inputPtr = i2 + 1;
            byte b = bArr[i2];
            if (b >= 48 && b <= 57) {
                i++;
                if (currentSegmentSize >= bufferWithoutReset.length) {
                    bufferWithoutReset = this._textBuffer.expandCurrentSegment();
                }
                int i3 = currentSegmentSize + 1;
                bufferWithoutReset[currentSegmentSize] = (char) b;
                if (this._inputPtr >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i3);
                    this._fractLength = i;
                    return JsonToken.NOT_AVAILABLE;
                }
                currentSegmentSize = i3;
            } else if (i == 0) {
                this._fractLength = i;
                this._textBuffer.setCurrentLength(currentSegmentSize);
                if (b == 101 || b == 69) {
                    this._textBuffer.append((char) b);
                    this._expLength = 0;
                    int i4 = this._inputPtr;
                    if (i4 >= this._inputEnd) {
                        this._minorState = 31;
                        return JsonToken.NOT_AVAILABLE;
                    }
                    this._minorState = 32;
                    byte[] bArr2 = this._inputBuffer;
                    this._inputPtr = i4 + 1;
                    return _finishFloatExponent(true, bArr2[i4] & 255);
                }
                this._inputPtr--;
                this._textBuffer.setCurrentLength(currentSegmentSize);
                this._expLength = 0;
                JsonToken jsonToken = JsonToken.VALUE_NUMBER_FLOAT;
                _valueComplete(jsonToken);
                return jsonToken;
            } else {
                reportUnexpectedNumberChar(b, "Decimal point not followed by a digit");
                throw null;
            }
        }
        if (i == 0) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r6v0 ??, r6v1 ??, r6v9 ??, r6v2 ??, r6v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    protected com.fasterxml.jackson.core.JsonToken _finishFloatExponent(boolean r5, 
/*
[137] Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishFloatExponent(boolean, int):com.fasterxml.jackson.core.JsonToken, file: classes2.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:190)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:145)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:337)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:295)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:264)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    
*/

    private final String _fastParseName() throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i = this._inputPtr;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        if (iArr[i3] == 0) {
            int i4 = i2 + 1;
            int i5 = bArr[i2] & 255;
            if (iArr[i5] == 0) {
                int i6 = (i3 << 8) | i5;
                int i7 = i4 + 1;
                int i8 = bArr[i4] & 255;
                if (iArr[i8] == 0) {
                    int i9 = (i6 << 8) | i8;
                    int i10 = i7 + 1;
                    int i11 = bArr[i7] & 255;
                    if (iArr[i11] == 0) {
                        int i12 = (i9 << 8) | i11;
                        int i13 = i10 + 1;
                        int i14 = bArr[i10] & 255;
                        if (iArr[i14] == 0) {
                            this._quad1 = i12;
                            return _parseMediumName(i13, i14);
                        } else if (i14 != 34) {
                            return null;
                        } else {
                            this._inputPtr = i13;
                            return _findName(i12, 4);
                        }
                    } else if (i11 != 34) {
                        return null;
                    } else {
                        this._inputPtr = i10;
                        return _findName(i9, 3);
                    }
                } else if (i8 != 34) {
                    return null;
                } else {
                    this._inputPtr = i7;
                    return _findName(i6, 2);
                }
            } else if (i5 != 34) {
                return null;
            } else {
                this._inputPtr = i4;
                return _findName(i3, 1);
            }
        } else if (i3 != 34) {
            return null;
        } else {
            this._inputPtr = i2;
            return "";
        }
    }

    private final String _parseMediumName(int i, int i2) throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i3 = i + 1;
        int i4 = bArr[i] & 255;
        if (iArr[i4] == 0) {
            int i5 = i4 | (i2 << 8);
            int i6 = i3 + 1;
            int i7 = bArr[i3] & 255;
            if (iArr[i7] == 0) {
                int i8 = (i5 << 8) | i7;
                int i9 = i6 + 1;
                int i10 = bArr[i6] & 255;
                if (iArr[i10] == 0) {
                    int i11 = (i8 << 8) | i10;
                    int i12 = i9 + 1;
                    int i13 = bArr[i9] & 255;
                    if (iArr[i13] == 0) {
                        return _parseMediumName2(i12, i13, i11);
                    }
                    if (i13 != 34) {
                        return null;
                    }
                    this._inputPtr = i12;
                    return _findName(this._quad1, i11, 4);
                } else if (i10 != 34) {
                    return null;
                } else {
                    this._inputPtr = i9;
                    return _findName(this._quad1, i8, 3);
                }
            } else if (i7 != 34) {
                return null;
            } else {
                this._inputPtr = i6;
                return _findName(this._quad1, i5, 2);
            }
        } else if (i4 != 34) {
            return null;
        } else {
            this._inputPtr = i3;
            return _findName(this._quad1, i2, 1);
        }
    }

    private final String _parseMediumName2(int i, int i2, int i3) throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i4 = i + 1;
        int i5 = bArr[i] & 255;
        if (iArr[i5] == 0) {
            int i6 = i5 | (i2 << 8);
            int i7 = i4 + 1;
            int i8 = bArr[i4] & 255;
            if (iArr[i8] == 0) {
                int i9 = (i6 << 8) | i8;
                int i10 = i7 + 1;
                int i11 = bArr[i7] & 255;
                if (iArr[i11] == 0) {
                    int i12 = (i9 << 8) | i11;
                    int i13 = i10 + 1;
                    if ((bArr[i10] & 255) != 34) {
                        return null;
                    }
                    this._inputPtr = i13;
                    return _findName(this._quad1, i3, i12, 4);
                } else if (i11 != 34) {
                    return null;
                } else {
                    this._inputPtr = i10;
                    return _findName(this._quad1, i3, i9, 3);
                }
            } else if (i8 != 34) {
                return null;
            } else {
                this._inputPtr = i7;
                return _findName(this._quad1, i3, i6, 2);
            }
        } else if (i5 != 34) {
            return null;
        } else {
            this._inputPtr = i4;
            return _findName(this._quad1, i3, i2, 1);
        }
    }

    private final JsonToken _parseEscapedName(int i, int i2, int i3) throws IOException {
        int i4;
        int[] iArr = this._quadBuffer;
        int[] iArr2 = _icLatin1;
        while (true) {
            int i5 = this._inputPtr;
            if (i5 >= this._inputEnd) {
                this._quadLength = i;
                this._pending32 = i2;
                this._pendingBytes = i3;
                this._minorState = 7;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i5 + 1;
            int i6 = bArr[i5] & 255;
            if (iArr2[i6] == 0) {
                if (i3 >= 4) {
                    if (i >= iArr.length) {
                        int[] growArrayBy = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = growArrayBy;
                        iArr = growArrayBy;
                    }
                    i4 = i + 1;
                    iArr[i] = i2;
                    i = i4;
                    i2 = i6;
                    i3 = 1;
                }
            } else if (i6 == 34) {
                if (i3 > 0) {
                    if (i >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i] = NonBlockingJsonParserBase._padLastQuad(i2, i3);
                    i++;
                } else if (i == 0) {
                    return _fieldComplete("");
                }
                String findName = this._symbols.findName(iArr, i);
                if (findName == null) {
                    findName = _addName(iArr, i, i3);
                }
                return _fieldComplete(findName);
            } else {
                if (i6 != 92) {
                    _throwUnquotedSpace(i6, "name");
                } else {
                    i6 = _decodeCharEscape();
                    if (i6 < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 7;
                        this._quadLength = i;
                        this._pending32 = i2;
                        this._pendingBytes = i3;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                if (i6 > 127) {
                    if (i3 >= 4) {
                        iArr[i] = i2;
                        i++;
                        i2 = 0;
                        i3 = 0;
                    }
                    if (i6 < 2048) {
                        i2 = (i2 << 8) | (i6 >> 6) | 192;
                        i3++;
                    } else {
                        int i7 = (i2 << 8) | (i6 >> 12) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE;
                        int i8 = i3 + 1;
                        if (i8 >= 4) {
                            iArr[i] = i7;
                            i++;
                            i7 = 0;
                            i8 = 0;
                        }
                        i2 = (i7 << 8) | ((i6 >> 6) & 63) | 128;
                        i3 = i8 + 1;
                    }
                    i6 = (i6 & 63) | 128;
                }
                if (i3 >= 4) {
                    i4 = i + 1;
                    iArr[i] = i2;
                    i = i4;
                    i2 = i6;
                    i3 = 1;
                }
            }
            i3++;
            i2 = (i2 << 8) | i6;
        }
    }

    private JsonToken _handleOddName(int i) throws IOException {
        if (i != 35) {
            if (i != 39) {
                if (i == 47) {
                    return _startSlashComment(4);
                }
                if (i == 93) {
                    return _closeArrayScope();
                }
            } else if (isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
                return _finishAposName(0, 0, 0);
            }
        } else if (JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this._features)) {
            return _finishHashComment(4);
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar((char) i, "was expecting double-quote to start field name");
            throw null;
        } else if (CharTypes.getInputCodeUtf8JsNames()[i] == 0) {
            return _finishUnquotedName(0, i, 1);
        } else {
            _reportUnexpectedChar(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
            throw null;
        }
    }

    private JsonToken _finishUnquotedName(int i, int i2, int i3) throws IOException {
        int[] iArr = this._quadBuffer;
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        while (true) {
            int i4 = this._inputPtr;
            if (i4 >= this._inputEnd) {
                this._quadLength = i;
                this._pending32 = i2;
                this._pendingBytes = i3;
                this._minorState = 10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i5 = this._inputBuffer[i4] & 255;
            if (inputCodeUtf8JsNames[i5] != 0) {
                if (i3 > 0) {
                    if (i >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i] = i2;
                    i++;
                }
                String findName = this._symbols.findName(iArr, i);
                if (findName == null) {
                    findName = _addName(iArr, i, i3);
                }
                return _fieldComplete(findName);
            }
            this._inputPtr = i4 + 1;
            if (i3 < 4) {
                i3++;
                i2 = (i2 << 8) | i5;
            } else {
                if (i >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i] = i2;
                i++;
                i2 = i5;
                i3 = 1;
            }
        }
    }

    private JsonToken _finishAposName(int i, int i2, int i3) throws IOException {
        int[] iArr = this._quadBuffer;
        int[] iArr2 = _icLatin1;
        while (true) {
            int i4 = this._inputPtr;
            if (i4 >= this._inputEnd) {
                this._quadLength = i;
                this._pending32 = i2;
                this._pendingBytes = i3;
                this._minorState = 9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i4 + 1;
            int i5 = bArr[i4] & 255;
            if (i5 == 39) {
                if (i3 > 0) {
                    if (i >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i] = NonBlockingJsonParserBase._padLastQuad(i2, i3);
                    i++;
                } else if (i == 0) {
                    return _fieldComplete("");
                }
                String findName = this._symbols.findName(iArr, i);
                if (findName == null) {
                    findName = _addName(iArr, i, i3);
                }
                return _fieldComplete(findName);
            }
            if (!(i5 == 34 || iArr2[i5] == 0)) {
                if (i5 != 92) {
                    _throwUnquotedSpace(i5, "name");
                } else {
                    i5 = _decodeCharEscape();
                    if (i5 < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 9;
                        this._quadLength = i;
                        this._pending32 = i2;
                        this._pendingBytes = i3;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i5 > 127) {
                    if (i3 >= 4) {
                        if (i >= iArr.length) {
                            iArr = ParserBase.growArrayBy(iArr, iArr.length);
                            this._quadBuffer = iArr;
                        }
                        iArr[i] = i2;
                        i++;
                        i2 = 0;
                        i3 = 0;
                    }
                    if (i5 < 2048) {
                        i2 = (i2 << 8) | (i5 >> 6) | 192;
                        i3++;
                    } else {
                        int i6 = (i2 << 8) | (i5 >> 12) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE;
                        int i7 = i3 + 1;
                        if (i7 >= 4) {
                            if (i >= iArr.length) {
                                int[] growArrayBy = ParserBase.growArrayBy(iArr, iArr.length);
                                this._quadBuffer = growArrayBy;
                                iArr = growArrayBy;
                            }
                            iArr[i] = i6;
                            i++;
                            i6 = 0;
                            i7 = 0;
                        }
                        i2 = (i6 << 8) | ((i5 >> 6) & 63) | 128;
                        i3 = i7 + 1;
                    }
                    i5 = (i5 & 63) | 128;
                }
            }
            if (i3 < 4) {
                i3++;
                i2 = (i2 << 8) | i5;
            } else {
                if (i >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i] = i2;
                i++;
                i2 = i5;
                i3 = 1;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final JsonToken _finishFieldWithEscape() throws IOException {
        int i;
        int i2;
        int _decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
        if (_decodeSplitEscaped < 0) {
            this._minorState = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        int i3 = this._quadLength;
        int[] iArr = this._quadBuffer;
        if (i3 >= iArr.length) {
            this._quadBuffer = ParserBase.growArrayBy(iArr, 32);
        }
        int i4 = this._pending32;
        int i5 = this._pendingBytes;
        int i6 = 1;
        if (_decodeSplitEscaped > 127) {
            if (i5 >= 4) {
                int[] iArr2 = this._quadBuffer;
                int i7 = this._quadLength;
                this._quadLength = i7 + 1;
                iArr2[i7] = i4;
                i4 = 0;
                i5 = 0;
            }
            if (_decodeSplitEscaped < 2048) {
                i = i4 << 8;
                i2 = (_decodeSplitEscaped >> 6) | 192;
            } else {
                int i8 = (i4 << 8) | (_decodeSplitEscaped >> 12) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE;
                i5++;
                if (i5 >= 4) {
                    int[] iArr3 = this._quadBuffer;
                    int i9 = this._quadLength;
                    this._quadLength = i9 + 1;
                    iArr3[i9] = i8;
                    i8 = 0;
                    i5 = 0;
                }
                i = i8 << 8;
                i2 = ((_decodeSplitEscaped >> 6) & 63) | 128;
            }
            i4 = i | i2;
            i5++;
            _decodeSplitEscaped = (_decodeSplitEscaped & 63) | 128;
        }
        if (i5 < 4) {
            i6 = 1 + i5;
            _decodeSplitEscaped |= i4 << 8;
        } else {
            int[] iArr4 = this._quadBuffer;
            int i10 = this._quadLength;
            this._quadLength = i10 + 1;
            iArr4[i10] = i4;
        }
        if (this._minorStateAfterSplit == 9) {
            return _finishAposName(this._quadLength, _decodeSplitEscaped, i6);
        }
        return _parseEscapedName(this._quadLength, _decodeSplitEscaped, i6);
    }

    private int _decodeSplitEscaped(int i, int i2) throws IOException {
        int i3 = this._inputPtr;
        int i4 = this._inputEnd;
        if (i3 >= i4) {
            this._quoted32 = i;
            this._quotedDigits = i2;
            return -1;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i3 + 1;
        byte b = bArr[i3];
        if (i2 == -1) {
            if (b == 34 || b == 47 || b == 92) {
                return b;
            }
            if (b == 98) {
                return 8;
            }
            if (b == 102) {
                return 12;
            }
            if (b == 110) {
                return 10;
            }
            if (b == 114) {
                return 13;
            }
            if (b == 116) {
                return 9;
            }
            if (b != 117) {
                char c = (char) b;
                _handleUnrecognizedCharacterEscape(c);
                return c;
            }
            int i5 = this._inputPtr;
            if (i5 >= i4) {
                this._quotedDigits = 0;
                this._quoted32 = 0;
                return -1;
            }
            this._inputPtr = i5 + 1;
            b = bArr[i5];
            i2 = 0;
        }
        while (true) {
            int i6 = b & 255;
            int charToHex = CharTypes.charToHex(i6);
            if (charToHex >= 0) {
                i = (i << 4) | charToHex;
                i2++;
                if (i2 == 4) {
                    return i;
                }
                int i7 = this._inputPtr;
                if (i7 >= this._inputEnd) {
                    this._quotedDigits = i2;
                    this._quoted32 = i;
                    return -1;
                }
                byte[] bArr2 = this._inputBuffer;
                this._inputPtr = i7 + 1;
                b = bArr2[i7];
            } else {
                _reportUnexpectedChar(i6, "expected a hex-digit for character escape sequence");
                throw null;
            }
        }
    }

    /* access modifiers changed from: protected */
    public JsonToken _startString() throws IOException {
        int i = this._inputPtr;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int min = Math.min(this._inputEnd, emptyAndGetCurrentSegment.length + i);
        byte[] bArr = this._inputBuffer;
        int i2 = 0;
        while (true) {
            if (i >= min) {
                break;
            }
            int i3 = bArr[i] & 255;
            if (iArr[i3] == 0) {
                i++;
                emptyAndGetCurrentSegment[i2] = (char) i3;
                i2++;
            } else if (i3 == 34) {
                this._inputPtr = i + 1;
                this._textBuffer.setCurrentLength(i2);
                JsonToken jsonToken = JsonToken.VALUE_STRING;
                _valueComplete(jsonToken);
                return jsonToken;
            }
        }
        this._textBuffer.setCurrentLength(i2);
        this._inputPtr = i;
        return _finishRegularString();
    }

    private final JsonToken _finishRegularString() throws IOException {
        int i;
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i2 = this._inputPtr;
        int i3 = this._inputEnd - 5;
        while (i2 < this._inputEnd) {
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int min = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i2);
            while (true) {
                if (i2 >= min) {
                    break;
                }
                int i4 = i2 + 1;
                int i5 = bArr[i2] & 255;
                if (iArr[i5] == 0) {
                    bufferWithoutReset[currentSegmentSize] = (char) i5;
                    i2 = i4;
                    currentSegmentSize++;
                } else if (i5 == 34) {
                    this._inputPtr = i4;
                    this._textBuffer.setCurrentLength(currentSegmentSize);
                    JsonToken jsonToken = JsonToken.VALUE_STRING;
                    _valueComplete(jsonToken);
                    return jsonToken;
                } else {
                    boolean z = true;
                    if (i4 >= i3) {
                        this._inputPtr = i4;
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        int i6 = iArr[i5];
                        if (i4 >= this._inputEnd) {
                            z = false;
                        }
                        if (!_decodeSplitMultiByte(i5, i6, z)) {
                            this._minorStateAfterSplit = 40;
                            JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                            this._currToken = jsonToken2;
                            return jsonToken2;
                        }
                        bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                        currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        i2 = this._inputPtr;
                    } else {
                        int i7 = iArr[i5];
                        if (i7 == 1) {
                            this._inputPtr = i4;
                            i5 = _decodeFastCharEscape();
                            i = this._inputPtr;
                        } else if (i7 == 2) {
                            i5 = _decodeUTF8_2(i5, this._inputBuffer[i4]);
                            i = i4 + 1;
                        } else if (i7 == 3) {
                            byte[] bArr2 = this._inputBuffer;
                            int i8 = i4 + 1;
                            i5 = _decodeUTF8_3(i5, bArr2[i4], bArr2[i8]);
                            i = i8 + 1;
                        } else if (i7 == 4) {
                            byte[] bArr3 = this._inputBuffer;
                            int i9 = i4 + 1;
                            int i10 = i9 + 1;
                            int i11 = i10 + 1;
                            int _decodeUTF8_4 = _decodeUTF8_4(i5, bArr3[i4], bArr3[i9], bArr3[i10]);
                            int i12 = currentSegmentSize + 1;
                            bufferWithoutReset[currentSegmentSize] = (char) (55296 | (_decodeUTF8_4 >> 10));
                            if (i12 >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                i12 = 0;
                            }
                            i5 = (_decodeUTF8_4 & 1023) | 56320;
                            currentSegmentSize = i12;
                            i = i11;
                        } else if (i5 < 32) {
                            _throwUnquotedSpace(i5, "string value");
                            i = i4;
                        } else {
                            _reportInvalidChar(i5);
                            throw null;
                        }
                        if (currentSegmentSize >= bufferWithoutReset.length) {
                            bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                            currentSegmentSize = 0;
                        }
                        bufferWithoutReset[currentSegmentSize] = (char) i5;
                        i2 = i;
                        currentSegmentSize++;
                    }
                }
            }
        }
        this._inputPtr = i2;
        this._minorState = 40;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken3;
        return jsonToken3;
    }

    /* access modifiers changed from: protected */
    public JsonToken _startAposString() throws IOException {
        int i = this._inputPtr;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int min = Math.min(this._inputEnd, emptyAndGetCurrentSegment.length + i);
        byte[] bArr = this._inputBuffer;
        int i2 = 0;
        while (i < min) {
            int i3 = bArr[i] & 255;
            if (i3 == 39) {
                this._inputPtr = i + 1;
                this._textBuffer.setCurrentLength(i2);
                JsonToken jsonToken = JsonToken.VALUE_STRING;
                _valueComplete(jsonToken);
                return jsonToken;
            } else if (iArr[i3] != 0) {
                break;
            } else {
                i++;
                emptyAndGetCurrentSegment[i2] = (char) i3;
                i2++;
            }
        }
        this._textBuffer.setCurrentLength(i2);
        this._inputPtr = i;
        return _finishAposString();
    }

    private final JsonToken _finishAposString() throws IOException {
        int i;
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i2 = this._inputPtr;
        int i3 = this._inputEnd - 5;
        while (i2 < this._inputEnd) {
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int min = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i2);
            while (true) {
                if (i2 >= min) {
                    break;
                }
                int i4 = i2 + 1;
                int i5 = bArr[i2] & 255;
                if (iArr[i5] != 0 && i5 != 34) {
                    boolean z = true;
                    if (i4 >= i3) {
                        this._inputPtr = i4;
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        int i6 = iArr[i5];
                        if (i4 >= this._inputEnd) {
                            z = false;
                        }
                        if (!_decodeSplitMultiByte(i5, i6, z)) {
                            this._minorStateAfterSplit = 45;
                            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                            this._currToken = jsonToken;
                            return jsonToken;
                        }
                        bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                        currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        i2 = this._inputPtr;
                    } else {
                        int i7 = iArr[i5];
                        if (i7 == 1) {
                            this._inputPtr = i4;
                            i5 = _decodeFastCharEscape();
                            i = this._inputPtr;
                        } else if (i7 == 2) {
                            i5 = _decodeUTF8_2(i5, this._inputBuffer[i4]);
                            i = i4 + 1;
                        } else if (i7 == 3) {
                            byte[] bArr2 = this._inputBuffer;
                            int i8 = i4 + 1;
                            i5 = _decodeUTF8_3(i5, bArr2[i4], bArr2[i8]);
                            i = i8 + 1;
                        } else if (i7 == 4) {
                            byte[] bArr3 = this._inputBuffer;
                            int i9 = i4 + 1;
                            int i10 = i9 + 1;
                            int i11 = i10 + 1;
                            int _decodeUTF8_4 = _decodeUTF8_4(i5, bArr3[i4], bArr3[i9], bArr3[i10]);
                            int i12 = currentSegmentSize + 1;
                            bufferWithoutReset[currentSegmentSize] = (char) (55296 | (_decodeUTF8_4 >> 10));
                            if (i12 >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                i12 = 0;
                            }
                            i5 = (_decodeUTF8_4 & 1023) | 56320;
                            currentSegmentSize = i12;
                            i = i11;
                        } else if (i5 < 32) {
                            _throwUnquotedSpace(i5, "string value");
                            i = i4;
                        } else {
                            _reportInvalidChar(i5);
                            throw null;
                        }
                        if (currentSegmentSize >= bufferWithoutReset.length) {
                            bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                            currentSegmentSize = 0;
                        }
                        bufferWithoutReset[currentSegmentSize] = (char) i5;
                        i2 = i;
                        currentSegmentSize++;
                    }
                } else if (i5 == 39) {
                    this._inputPtr = i4;
                    this._textBuffer.setCurrentLength(currentSegmentSize);
                    JsonToken jsonToken2 = JsonToken.VALUE_STRING;
                    _valueComplete(jsonToken2);
                    return jsonToken2;
                } else {
                    bufferWithoutReset[currentSegmentSize] = (char) i5;
                    i2 = i4;
                    currentSegmentSize++;
                }
            }
        }
        this._inputPtr = i2;
        this._minorState = 45;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken3;
        return jsonToken3;
    }

    private final boolean _decodeSplitMultiByte(int i, int i2, boolean z) throws IOException {
        if (i2 == 1) {
            int _decodeSplitEscaped = _decodeSplitEscaped(0, -1);
            if (_decodeSplitEscaped < 0) {
                this._minorState = 41;
                return false;
            }
            this._textBuffer.append((char) _decodeSplitEscaped);
            return true;
        } else if (i2 != 2) {
            if (i2 == 3) {
                int i3 = i & 15;
                if (z) {
                    byte[] bArr = this._inputBuffer;
                    int i4 = this._inputPtr;
                    this._inputPtr = i4 + 1;
                    return _decodeSplitUTF8_3(i3, 1, bArr[i4]);
                }
                this._minorState = 43;
                this._pending32 = i3;
                this._pendingBytes = 1;
                return false;
            } else if (i2 == 4) {
                int i5 = i & 7;
                if (z) {
                    byte[] bArr2 = this._inputBuffer;
                    int i6 = this._inputPtr;
                    this._inputPtr = i6 + 1;
                    return _decodeSplitUTF8_4(i5, 1, bArr2[i6]);
                }
                this._pending32 = i5;
                this._pendingBytes = 1;
                this._minorState = 44;
                return false;
            } else if (i < 32) {
                _throwUnquotedSpace(i, "string value");
                this._textBuffer.append((char) i);
                return true;
            } else {
                _reportInvalidChar(i);
                throw null;
            }
        } else if (z) {
            byte[] bArr3 = this._inputBuffer;
            int i7 = this._inputPtr;
            this._inputPtr = i7 + 1;
            this._textBuffer.append((char) _decodeUTF8_2(i, bArr3[i7]));
            return true;
        } else {
            this._minorState = 42;
            this._pending32 = i;
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r7v0 ??, r7v1 ??, r7v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private final boolean _decodeSplitUTF8_3(int r5, int r6, 
/*
[73] Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._decodeSplitUTF8_3(int, int, int):boolean, file: classes2.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:190)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:145)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:337)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:295)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:264)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    
*/

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r10v0 ??, r10v1 ??, r10v11 ??, r10v2 ??, r10v8 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private final boolean _decodeSplitUTF8_4(int r8, int r9, 
/*
[137] Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._decodeSplitUTF8_4(int, int, int):boolean, file: classes2.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:190)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:145)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:337)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:295)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:264)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    
*/

    private final int _decodeCharEscape() throws IOException {
        if (this._inputEnd - this._inputPtr < 5) {
            return _decodeSplitEscaped(0, -1);
        }
        return _decodeFastCharEscape();
    }

    private final int _decodeFastCharEscape() throws IOException {
        byte[] bArr = this._inputBuffer;
        int i = this._inputPtr;
        this._inputPtr = i + 1;
        byte b = bArr[i];
        if (b == 34 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return 8;
        }
        if (b == 102) {
            return 12;
        }
        if (b == 110) {
            return 10;
        }
        if (b == 114) {
            return 13;
        }
        if (b == 116) {
            return 9;
        }
        if (b != 117) {
            char c = (char) b;
            _handleUnrecognizedCharacterEscape(c);
            return c;
        }
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        byte b2 = bArr[i2];
        int charToHex = CharTypes.charToHex(b2);
        if (charToHex >= 0) {
            byte[] bArr2 = this._inputBuffer;
            int i3 = this._inputPtr;
            this._inputPtr = i3 + 1;
            b2 = bArr2[i3];
            int charToHex2 = CharTypes.charToHex(b2);
            if (charToHex2 >= 0) {
                int i4 = (charToHex << 4) | charToHex2;
                byte[] bArr3 = this._inputBuffer;
                int i5 = this._inputPtr;
                this._inputPtr = i5 + 1;
                byte b3 = bArr3[i5];
                int charToHex3 = CharTypes.charToHex(b3);
                if (charToHex3 >= 0) {
                    int i6 = (i4 << 4) | charToHex3;
                    byte[] bArr4 = this._inputBuffer;
                    int i7 = this._inputPtr;
                    this._inputPtr = i7 + 1;
                    b3 = bArr4[i7];
                    int charToHex4 = CharTypes.charToHex(b3);
                    if (charToHex4 >= 0) {
                        return (i6 << 4) | charToHex4;
                    }
                }
                b2 = b3;
            }
        }
        _reportUnexpectedChar(b2 & 255, "expected a hex-digit for character escape sequence");
        throw null;
    }

    private final int _decodeUTF8_2(int i, int i2) throws IOException {
        if ((i2 & 192) == 128) {
            return ((i & 31) << 6) | (i2 & 63);
        }
        _reportInvalidOther(i2 & 255, this._inputPtr);
        throw null;
    }

    private final int _decodeUTF8_3(int i, int i2, int i3) throws IOException {
        int i4 = i & 15;
        if ((i2 & 192) == 128) {
            int i5 = (i4 << 6) | (i2 & 63);
            if ((i3 & 192) == 128) {
                return (i5 << 6) | (i3 & 63);
            }
            _reportInvalidOther(i3 & 255, this._inputPtr);
            throw null;
        }
        _reportInvalidOther(i2 & 255, this._inputPtr);
        throw null;
    }

    private final int _decodeUTF8_4(int i, int i2, int i3, int i4) throws IOException {
        if ((i2 & 192) == 128) {
            int i5 = ((i & 7) << 6) | (i2 & 63);
            if ((i3 & 192) == 128) {
                int i6 = (i5 << 6) | (i3 & 63);
                if ((i4 & 192) == 128) {
                    return ((i6 << 6) | (i4 & 63)) - 65536;
                }
                _reportInvalidOther(i4 & 255, this._inputPtr);
                throw null;
            }
            _reportInvalidOther(i3 & 255, this._inputPtr);
            throw null;
        }
        _reportInvalidOther(i2 & 255, this._inputPtr);
        throw null;
    }
}
