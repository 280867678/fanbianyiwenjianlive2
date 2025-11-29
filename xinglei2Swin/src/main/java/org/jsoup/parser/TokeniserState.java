package org.jsoup.parser;

import com.seven.movie.common.utils.IOUtils;
import kotlin.text.Typography;
import org.apache.commons.cli.HelpFormatter;
import org.jsoup.nodes.DocumentType;
import org.seamless.xml.DOM;

enum TokeniserState {
    Data {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current == '\u0000') {
                tokeniser.error((TokeniserState) this);
                tokeniser.emit(characterReader.consume());
            } else if (current == Typography.amp) {
                tokeniser.advanceTransition(TokeniserState.CharacterReferenceInData);
            } else if (current == Typography.less) {
                tokeniser.advanceTransition(TokeniserState.TagOpen);
            } else if (current != '￿') {
                tokeniser.emit(characterReader.consumeData());
            } else {
                tokeniser.emit(new EOF());
            }
        }
    },
    CharacterReferenceInData {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readCharRef(tokeniser, TokeniserState.Data);
        }
    },
    Rcdata {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current == '\u0000') {
                tokeniser.error((TokeniserState) this);
                characterReader.advance();
                tokeniser.emit('�');
            } else if (current == Typography.amp) {
                tokeniser.advanceTransition(TokeniserState.CharacterReferenceInRcdata);
            } else if (current == Typography.less) {
                tokeniser.advanceTransition(TokeniserState.RcdataLessthanSign);
            } else if (current != '￿') {
                tokeniser.emit(characterReader.consumeData());
            } else {
                tokeniser.emit(new EOF());
            }
        }
    },
    CharacterReferenceInRcdata {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readCharRef(tokeniser, TokeniserState.Rcdata);
        }
    },
    Rawtext {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readRawData(tokeniser, characterReader, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readRawData(tokeniser, characterReader, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current == '\u0000') {
                tokeniser.error((TokeniserState) this);
                characterReader.advance();
                tokeniser.emit('�');
            } else if (current != '￿') {
                tokeniser.emit(characterReader.consumeTo('\u0000'));
            } else {
                tokeniser.emit(new EOF());
            }
        }
    },
    TagOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current == '!') {
                tokeniser.advanceTransition(TokeniserState.MarkupDeclarationOpen);
            } else if (current == IOUtils.DIR_SEPARATOR_UNIX) {
                tokeniser.advanceTransition(TokeniserState.EndTagOpen);
            } else if (current == '?') {
                tokeniser.createBogusCommentPending();
                tokeniser.advanceTransition(TokeniserState.BogusComment);
            } else if (characterReader.matchesLetter() != null) {
                tokeniser.createTagPending(true);
                tokeniser.transition(TokeniserState.TagName);
            } else {
                tokeniser.error((TokeniserState) this);
                tokeniser.emit((char) Typography.less);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    EndTagOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.emit("</");
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader.matchesLetter()) {
                tokeniser.createTagPending(null);
                tokeniser.transition(TokeniserState.TagName);
            } else if (characterReader.matches((char) Typography.greater) != null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.advanceTransition(TokeniserState.Data);
            } else {
                tokeniser.error((TokeniserState) this);
                tokeniser.createBogusCommentPending();
                tokeniser.advanceTransition(TokeniserState.BogusComment);
            }
        }
    },
    TagName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.tagPending.appendTagName(characterReader.consumeTagName());
            char consume = characterReader.consume();
            if (consume != '\u0000') {
                if (consume != ' ') {
                    if (consume != IOUtils.DIR_SEPARATOR_UNIX) {
                        if (consume == Typography.less) {
                            characterReader.unconsume();
                            tokeniser.error((TokeniserState) this);
                        } else if (consume != Typography.greater) {
                            if (consume == '￿') {
                                tokeniser.eofError(this);
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            } else if (!(consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r')) {
                                tokeniser.tagPending.appendTagName(consume);
                                return;
                            }
                        }
                        tokeniser.emitTagPending();
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    }
                    tokeniser.transition(TokeniserState.SelfClosingStartTag);
                    return;
                }
                tokeniser.transition(TokeniserState.BeforeAttributeName);
                return;
            }
            tokeniser.tagPending.appendTagName(TokeniserState.replacementStr);
        }
    },
    RcdataLessthanSign {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches((char) IOUtils.DIR_SEPARATOR_UNIX)) {
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (characterReader.matchesLetter() && tokeniser.appropriateEndTagName() != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("</");
                stringBuilder.append(tokeniser.appropriateEndTagName());
                if (!characterReader.containsIgnoreCase(stringBuilder.toString())) {
                    tokeniser.tagPending = tokeniser.createTagPending(false).name(tokeniser.appropriateEndTagName());
                    tokeniser.emitTagPending();
                    characterReader.unconsume();
                    tokeniser.transition(TokeniserState.Data);
                    return;
                }
            }
            tokeniser.emit("<");
            tokeniser.transition(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesLetter()) {
                tokeniser.createTagPending(false);
                tokeniser.tagPending.appendTagName(characterReader.current());
                tokeniser.dataBuffer.append(characterReader.current());
                tokeniser.advanceTransition(TokeniserState.RCDATAEndTagName);
                return;
            }
            tokeniser.emit("</");
            tokeniser.transition(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesLetter()) {
                String consumeLetterSequence = characterReader.consumeLetterSequence();
                tokeniser.tagPending.appendTagName(consumeLetterSequence);
                tokeniser.dataBuffer.append(consumeLetterSequence);
                return;
            }
            char consume = characterReader.consume();
            if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r' || consume == ' ') {
                if (tokeniser.isAppropriateEndTagToken()) {
                    tokeniser.transition(TokeniserState.BeforeAttributeName);
                } else {
                    anythingElse(tokeniser, characterReader);
                }
            } else if (consume != IOUtils.DIR_SEPARATOR_UNIX) {
                if (consume != Typography.greater) {
                    anythingElse(tokeniser, characterReader);
                } else if (tokeniser.isAppropriateEndTagToken()) {
                    tokeniser.emitTagPending();
                    tokeniser.transition(TokeniserState.Data);
                } else {
                    anythingElse(tokeniser, characterReader);
                }
            } else if (tokeniser.isAppropriateEndTagToken()) {
                tokeniser.transition(TokeniserState.SelfClosingStartTag);
            } else {
                anythingElse(tokeniser, characterReader);
            }
        }

        private void anythingElse(Tokeniser tokeniser, CharacterReader characterReader) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("</");
            stringBuilder.append(tokeniser.dataBuffer.toString());
            tokeniser.emit(stringBuilder.toString());
            characterReader.unconsume();
            tokeniser.transition(TokeniserState.Rcdata);
        }
    },
    RawtextLessthanSign {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches((char) IOUtils.DIR_SEPARATOR_UNIX) != null) {
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.RawtextEndTagOpen);
                return;
            }
            tokeniser.emit((char) Typography.less);
            tokeniser.transition(TokeniserState.Rawtext);
        }
    },
    RawtextEndTagOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readEndTag(tokeniser, characterReader, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == '!') {
                tokeniser.emit("<!");
                tokeniser.transition(TokeniserState.ScriptDataEscapeStart);
            } else if (consume != IOUtils.DIR_SEPARATOR_UNIX) {
                String str = "<";
                if (consume != '￿') {
                    tokeniser.emit(str);
                    characterReader.unconsume();
                    tokeniser.transition(TokeniserState.ScriptData);
                    return;
                }
                tokeniser.emit(str);
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            } else {
                tokeniser.createTempBuffer();
                tokeniser.transition(TokeniserState.ScriptDataEndTagOpen);
            }
        }
    },
    ScriptDataEndTagOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.readEndTag(tokeniser, characterReader, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches('-') != null) {
                tokeniser.emit('-');
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapeStartDash);
                return;
            }
            tokeniser.transition(TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStartDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches('-') != null) {
                tokeniser.emit('-');
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedDashDash);
                return;
            }
            tokeniser.transition(TokeniserState.ScriptData);
        }
    },
    ScriptDataEscaped {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            char current = characterReader.current();
            if (current == '\u0000') {
                tokeniser.error((TokeniserState) this);
                characterReader.advance();
                tokeniser.emit('�');
            } else if (current == '-') {
                tokeniser.emit('-');
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedDash);
            } else if (current != Typography.less) {
                tokeniser.emit(characterReader.consumeToAny('-', Typography.less, '\u0000'));
            } else {
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.emit('�');
                tokeniser.transition(TokeniserState.ScriptDataEscaped);
            } else if (consume == '-') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataEscapedDashDash);
            } else if (consume != '<') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataEscaped);
            } else {
                tokeniser.transition(TokeniserState.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDashDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.emit('�');
                tokeniser.transition(TokeniserState.ScriptDataEscaped);
            } else if (consume == '-') {
                tokeniser.emit(consume);
            } else if (consume == '<') {
                tokeniser.transition(TokeniserState.ScriptDataEscapedLessthanSign);
            } else if (consume != '>') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataEscaped);
            } else {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptData);
            }
        }
    },
    ScriptDataEscapedLessthanSign {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesLetter()) {
                tokeniser.createTempBuffer();
                tokeniser.dataBuffer.append(characterReader.current());
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("<");
                stringBuilder.append(characterReader.current());
                tokeniser.emit(stringBuilder.toString());
                tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapeStart);
            } else if (characterReader.matches((char) IOUtils.DIR_SEPARATOR_UNIX) != null) {
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                tokeniser.emit((char) Typography.less);
                tokeniser.transition(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesLetter()) {
                tokeniser.createTagPending(false);
                tokeniser.tagPending.appendTagName(characterReader.current());
                tokeniser.dataBuffer.append(characterReader.current());
                tokeniser.advanceTransition(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            tokeniser.emit("</");
            tokeniser.transition(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.handleDataEndTag(tokeniser, characterReader, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.handleDataDoubleEscapeTag(tokeniser, characterReader, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current == '\u0000') {
                tokeniser.error((TokeniserState) this);
                characterReader.advance();
                tokeniser.emit('�');
            } else if (current == '-') {
                tokeniser.emit(current);
                tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapedDash);
            } else if (current == Typography.less) {
                tokeniser.emit(current);
                tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (current != '￿') {
                tokeniser.emit(characterReader.consumeToAny('-', Typography.less, '\u0000'));
            } else {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.emit('�');
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
            } else if (consume == '-') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscapedDashDash);
            } else if (consume == '<') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (consume != '￿') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
            } else {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDashDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.emit('�');
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
            } else if (consume == '-') {
                tokeniser.emit(consume);
            } else if (consume == '<') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (consume == '>') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptData);
            } else if (consume != '￿') {
                tokeniser.emit(consume);
                tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
            } else {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedLessthanSign {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matches((char) IOUtils.DIR_SEPARATOR_UNIX) != null) {
                tokeniser.emit((char) IOUtils.DIR_SEPARATOR_UNIX);
                tokeniser.createTempBuffer();
                tokeniser.advanceTransition(TokeniserState.ScriptDataDoubleEscapeEnd);
                return;
            }
            tokeniser.transition(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapeEnd {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            TokeniserState.handleDataDoubleEscapeTag(tokeniser, characterReader, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName {
        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        void read(org.jsoup.parser.Tokeniser r3, org.jsoup.parser.CharacterReader r4) {
            /*
            r2 = this;
            r0 = r4.consume();
            if (r0 == 0) goto L_0x006d;
        L_0x0006:
            r1 = 32;
            if (r0 == r1) goto L_0x007d;
        L_0x000a:
            r1 = 34;
            if (r0 == r1) goto L_0x005a;
        L_0x000e:
            r1 = 39;
            if (r0 == r1) goto L_0x005a;
        L_0x0012:
            r1 = 47;
            if (r0 == r1) goto L_0x0054;
        L_0x0016:
            r1 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;
            if (r0 == r1) goto L_0x004b;
        L_0x001b:
            r1 = 9;
            if (r0 == r1) goto L_0x007d;
        L_0x001f:
            r1 = 10;
            if (r0 == r1) goto L_0x007d;
        L_0x0023:
            r1 = 12;
            if (r0 == r1) goto L_0x007d;
        L_0x0027:
            r1 = 13;
            if (r0 == r1) goto L_0x007d;
        L_0x002b:
            switch(r0) {
                case 60: goto L_0x003c;
                case 61: goto L_0x005a;
                case 62: goto L_0x0042;
                default: goto L_0x002e;
            };
        L_0x002e:
            r0 = r3.tagPending;
            r0.newAttribute();
            r4.unconsume();
            r4 = org.jsoup.parser.TokeniserState.AttributeName;
            r3.transition(r4);
            goto L_0x007d;
        L_0x003c:
            r4.unconsume();
            r3.error(r2);
        L_0x0042:
            r3.emitTagPending();
            r4 = org.jsoup.parser.TokeniserState.Data;
            r3.transition(r4);
            goto L_0x007d;
        L_0x004b:
            r3.eofError(r2);
            r4 = org.jsoup.parser.TokeniserState.Data;
            r3.transition(r4);
            goto L_0x007d;
        L_0x0054:
            r4 = org.jsoup.parser.TokeniserState.SelfClosingStartTag;
            r3.transition(r4);
            goto L_0x007d;
        L_0x005a:
            r3.error(r2);
            r4 = r3.tagPending;
            r4.newAttribute();
            r4 = r3.tagPending;
            r4.appendAttributeName(r0);
            r4 = org.jsoup.parser.TokeniserState.AttributeName;
            r3.transition(r4);
            goto L_0x007d;
        L_0x006d:
            r4.unconsume();
            r3.error(r2);
            r4 = r3.tagPending;
            r4.newAttribute();
            r4 = org.jsoup.parser.TokeniserState.AttributeName;
            r3.transition(r4);
        L_0x007d:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.TokeniserState.34.read(org.jsoup.parser.Tokeniser, org.jsoup.parser.CharacterReader):void");
        }
    },
    AttributeName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            tokeniser.tagPending.appendAttributeName(characterReader.consumeToAnySorted(TokeniserState.attributeNameCharsSorted));
            char consume = characterReader.consume();
            if (consume != null) {
                if (consume != ' ') {
                    if (!(consume == '\"' || consume == '\'')) {
                        if (consume == '/') {
                            tokeniser.transition(TokeniserState.SelfClosingStartTag);
                            return;
                        } else if (consume == '￿') {
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        } else if (!(consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r')) {
                            switch (consume) {
                                case '<':
                                    break;
                                case '=':
                                    tokeniser.transition(TokeniserState.BeforeAttributeValue);
                                    return;
                                case '>':
                                    tokeniser.emitTagPending();
                                    tokeniser.transition(TokeniserState.Data);
                                    return;
                                default:
                                    tokeniser.tagPending.appendAttributeName(consume);
                                    return;
                            }
                        }
                    }
                    tokeniser.error((TokeniserState) this);
                    tokeniser.tagPending.appendAttributeName(consume);
                    return;
                }
                tokeniser.transition(TokeniserState.AfterAttributeName);
                return;
            }
            tokeniser.error((TokeniserState) this);
            tokeniser.tagPending.appendAttributeName('�');
        }
    },
    AfterAttributeName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == '\u0000') {
                tokeniser.error((TokeniserState) this);
                tokeniser.tagPending.appendAttributeName('�');
                tokeniser.transition(TokeniserState.AttributeName);
            } else if (consume != ' ') {
                if (!(consume == Typography.quote || consume == '\'')) {
                    if (consume == IOUtils.DIR_SEPARATOR_UNIX) {
                        tokeniser.transition(TokeniserState.SelfClosingStartTag);
                        return;
                    } else if (consume == '￿') {
                        tokeniser.eofError(this);
                        tokeniser.transition(TokeniserState.Data);
                        return;
                    } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                        switch (consume) {
                            case '<':
                                break;
                            case '=':
                                tokeniser.transition(TokeniserState.BeforeAttributeValue);
                                return;
                            case '>':
                                tokeniser.emitTagPending();
                                tokeniser.transition(TokeniserState.Data);
                                return;
                            default:
                                tokeniser.tagPending.newAttribute();
                                characterReader.unconsume();
                                tokeniser.transition(TokeniserState.AttributeName);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                tokeniser.error((TokeniserState) this);
                tokeniser.tagPending.newAttribute();
                tokeniser.tagPending.appendAttributeName(consume);
                tokeniser.transition(TokeniserState.AttributeName);
            }
        }
    },
    BeforeAttributeValue {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == '\u0000') {
                tokeniser.error((TokeniserState) this);
                tokeniser.tagPending.appendAttributeValue('�');
                tokeniser.transition(TokeniserState.AttributeValue_unquoted);
            } else if (consume == ' ') {
            } else {
                if (consume != Typography.quote) {
                    if (consume != '`') {
                        if (consume == '￿') {
                            tokeniser.eofError(this);
                            tokeniser.emitTagPending();
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                            if (consume == Typography.amp) {
                                characterReader.unconsume();
                                tokeniser.transition(TokeniserState.AttributeValue_unquoted);
                                return;
                            } else if (consume != '\'') {
                                switch (consume) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        tokeniser.error((TokeniserState) this);
                                        tokeniser.emitTagPending();
                                        tokeniser.transition(TokeniserState.Data);
                                        return;
                                    default:
                                        characterReader.unconsume();
                                        tokeniser.transition(TokeniserState.AttributeValue_unquoted);
                                        return;
                                }
                            } else {
                                tokeniser.transition(TokeniserState.AttributeValue_singleQuoted);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    tokeniser.error((TokeniserState) this);
                    tokeniser.tagPending.appendAttributeValue(consume);
                    tokeniser.transition(TokeniserState.AttributeValue_unquoted);
                    return;
                }
                tokeniser.transition(TokeniserState.AttributeValue_doubleQuoted);
            }
        }
    },
    AttributeValue_doubleQuoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            String consumeToAnySorted = characterReader.consumeToAnySorted(TokeniserState.attributeDoubleValueCharsSorted);
            if (consumeToAnySorted.length() > 0) {
                tokeniser.tagPending.appendAttributeValue(consumeToAnySorted);
            } else {
                tokeniser.tagPending.setEmptyAttributeValue();
            }
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.tagPending.appendAttributeValue('�');
            } else if (consume == 34) {
                tokeniser.transition(TokeniserState.AfterAttributeValue_quoted);
            } else if (consume == 38) {
                int[] consumeCharacterReference = tokeniser.consumeCharacterReference(Character.valueOf(Typography.quote), true);
                if (consumeCharacterReference != null) {
                    tokeniser.tagPending.appendAttributeValue(consumeCharacterReference);
                } else {
                    tokeniser.tagPending.appendAttributeValue((char) Typography.amp);
                }
            } else if (consume != '￿') {
                tokeniser.tagPending.appendAttributeValue(consume);
            } else {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    AttributeValue_singleQuoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            String consumeToAnySorted = characterReader.consumeToAnySorted(TokeniserState.attributeSingleValueCharsSorted);
            if (consumeToAnySorted.length() > 0) {
                tokeniser.tagPending.appendAttributeValue(consumeToAnySorted);
            } else {
                tokeniser.tagPending.setEmptyAttributeValue();
            }
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.tagPending.appendAttributeValue('�');
            } else if (consume == '￿') {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            } else if (consume == 38) {
                int[] consumeCharacterReference = tokeniser.consumeCharacterReference(Character.valueOf('\''), true);
                if (consumeCharacterReference != null) {
                    tokeniser.tagPending.appendAttributeValue(consumeCharacterReference);
                } else {
                    tokeniser.tagPending.appendAttributeValue((char) Typography.amp);
                }
            } else if (consume != 39) {
                tokeniser.tagPending.appendAttributeValue(consume);
            } else {
                tokeniser.transition(TokeniserState.AfterAttributeValue_quoted);
            }
        }
    },
    AttributeValue_unquoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            String consumeToAnySorted = characterReader.consumeToAnySorted(TokeniserState.attributeValueUnquoted);
            if (consumeToAnySorted.length() > 0) {
                tokeniser.tagPending.appendAttributeValue(consumeToAnySorted);
            }
            char consume = characterReader.consume();
            if (consume != null) {
                if (consume != ' ') {
                    if (!(consume == '\"' || consume == '`')) {
                        if (consume == '￿') {
                            tokeniser.eofError(this);
                            tokeniser.transition(TokeniserState.Data);
                            return;
                        } else if (!(consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r')) {
                            if (consume == 38) {
                                int[] consumeCharacterReference = tokeniser.consumeCharacterReference(Character.valueOf(Typography.greater), true);
                                if (consumeCharacterReference != null) {
                                    tokeniser.tagPending.appendAttributeValue(consumeCharacterReference);
                                    return;
                                } else {
                                    tokeniser.tagPending.appendAttributeValue((char) Typography.amp);
                                    return;
                                }
                            } else if (consume != '\'') {
                                switch (consume) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        tokeniser.emitTagPending();
                                        tokeniser.transition(TokeniserState.Data);
                                        return;
                                    default:
                                        tokeniser.tagPending.appendAttributeValue(consume);
                                        return;
                                }
                            }
                        }
                    }
                    tokeniser.error((TokeniserState) this);
                    tokeniser.tagPending.appendAttributeValue(consume);
                    return;
                }
                tokeniser.transition(TokeniserState.BeforeAttributeName);
                return;
            }
            tokeniser.error((TokeniserState) this);
            tokeniser.tagPending.appendAttributeValue('�');
        }
    },
    AfterAttributeValue_quoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r' || consume == ' ') {
                tokeniser.transition(TokeniserState.BeforeAttributeName);
            } else if (consume == IOUtils.DIR_SEPARATOR_UNIX) {
                tokeniser.transition(TokeniserState.SelfClosingStartTag);
            } else if (consume == Typography.greater) {
                tokeniser.emitTagPending();
                tokeniser.transition(TokeniserState.Data);
            } else if (consume != '￿') {
                characterReader.unconsume();
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.BeforeAttributeName);
            } else {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    SelfClosingStartTag {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == Typography.greater) {
                tokeniser.tagPending.selfClosing = true;
                tokeniser.emitTagPending();
                tokeniser.transition(TokeniserState.Data);
            } else if (consume != '￿') {
                characterReader.unconsume();
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.BeforeAttributeName);
            } else {
                tokeniser.eofError(this);
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    BogusComment {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader.unconsume();
            tokeniser.commentPending.append(characterReader.consumeTo((char) Typography.greater));
            characterReader = characterReader.consume();
            if (characterReader == 62 || characterReader == 65535) {
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    MarkupDeclarationOpen {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchConsume(HelpFormatter.DEFAULT_LONG_OPT_PREFIX)) {
                tokeniser.createCommentPending();
                tokeniser.transition(TokeniserState.CommentStart);
            } else if (characterReader.matchConsumeIgnoreCase("DOCTYPE")) {
                tokeniser.transition(TokeniserState.Doctype);
            } else if (characterReader.matchConsume("[CDATA[") != null) {
                tokeniser.createTempBuffer();
                tokeniser.transition(TokeniserState.CdataSection);
            } else {
                tokeniser.error((TokeniserState) this);
                tokeniser.createBogusCommentPending();
                tokeniser.advanceTransition(TokeniserState.BogusComment);
            }
        }
    },
    CommentStart {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == '\u0000') {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append('�');
                tokeniser.transition(TokeniserState.Comment);
            } else if (consume == '-') {
                tokeniser.transition(TokeniserState.CommentStartDash);
            } else if (consume == Typography.greater) {
                tokeniser.error((TokeniserState) this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            } else if (consume != '￿') {
                characterReader.unconsume();
                tokeniser.transition(TokeniserState.Comment);
            } else {
                tokeniser.eofError(this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    CommentStartDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append('�');
                tokeniser.transition(TokeniserState.Comment);
            } else if (consume == '-') {
                tokeniser.transition(TokeniserState.CommentStartDash);
            } else if (consume == '>') {
                tokeniser.error((TokeniserState) this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            } else if (consume != '￿') {
                tokeniser.commentPending.append(consume);
                tokeniser.transition(TokeniserState.Comment);
            } else {
                tokeniser.eofError(this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    Comment {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char current = characterReader.current();
            if (current == '\u0000') {
                tokeniser.error((TokeniserState) this);
                characterReader.advance();
                tokeniser.commentPending.append('�');
            } else if (current == '-') {
                tokeniser.advanceTransition(TokeniserState.CommentEndDash);
            } else if (current != '￿') {
                tokeniser.commentPending.append(characterReader.consumeToAny('-', '\u0000'));
            } else {
                tokeniser.eofError(this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    CommentEndDash {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append('-').append('�');
                tokeniser.transition(TokeniserState.Comment);
            } else if (consume == 45) {
                tokeniser.transition(TokeniserState.CommentEnd);
            } else if (consume != '￿') {
                tokeniser.commentPending.append('-').append(consume);
                tokeniser.transition(TokeniserState.Comment);
            } else {
                tokeniser.eofError(this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    CommentEnd {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            String str = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append(str).append('�');
                tokeniser.transition(TokeniserState.Comment);
            } else if (consume == '!') {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.CommentEndBang);
            } else if (consume == 45) {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append('-');
            } else if (consume == '>') {
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            } else if (consume != '￿') {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append(str).append(consume);
                tokeniser.transition(TokeniserState.Comment);
            } else {
                tokeniser.eofError(this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    CommentEndBang {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            char consume = characterReader.consume();
            String str = "--!";
            if (consume == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.commentPending.append(str).append('�');
                tokeniser.transition(TokeniserState.Comment);
            } else if (consume == '-') {
                tokeniser.commentPending.append(str);
                tokeniser.transition(TokeniserState.CommentEndDash);
            } else if (consume == '>') {
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            } else if (consume != '￿') {
                tokeniser.commentPending.append(str).append(consume);
                tokeniser.transition(TokeniserState.Comment);
            } else {
                tokeniser.eofError(this);
                tokeniser.emitCommentPending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    Doctype {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13 || characterReader == 32) {
                tokeniser.transition(TokeniserState.BeforeDoctypeName);
                return;
            }
            if (characterReader != 62) {
                if (characterReader != 65535) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.transition(TokeniserState.BeforeDoctypeName);
                    return;
                }
                tokeniser.eofError(this);
            }
            tokeniser.error((TokeniserState) this);
            tokeniser.createDoctypePending();
            tokeniser.doctypePending.forceQuirks = true;
            tokeniser.emitDoctypePending();
            tokeniser.transition(TokeniserState.Data);
        }
    },
    BeforeDoctypeName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesLetter()) {
                tokeniser.createDoctypePending();
                tokeniser.transition(TokeniserState.DoctypeName);
                return;
            }
            characterReader = characterReader.consume();
            if (characterReader == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.createDoctypePending();
                tokeniser.doctypePending.name.append('�');
                tokeniser.transition(TokeniserState.DoctypeName);
            } else if (characterReader != 32) {
                if (characterReader == 65535) {
                    tokeniser.eofError(this);
                    tokeniser.createDoctypePending();
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                } else if (!(characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13)) {
                    tokeniser.createDoctypePending();
                    tokeniser.doctypePending.name.append(characterReader);
                    tokeniser.transition(TokeniserState.DoctypeName);
                }
            }
        }
    },
    DoctypeName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.matchesLetter()) {
                tokeniser.doctypePending.name.append(characterReader.consumeLetterSequence());
                return;
            }
            characterReader = characterReader.consume();
            if (characterReader != null) {
                if (characterReader != 32) {
                    if (characterReader == 62) {
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                    } else if (characterReader == 65535) {
                        tokeniser.eofError(this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.emitDoctypePending();
                        tokeniser.transition(TokeniserState.Data);
                    } else if (!(characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13)) {
                        tokeniser.doctypePending.name.append(characterReader);
                    }
                }
                tokeniser.transition(TokeniserState.AfterDoctypeName);
            } else {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.name.append('�');
            }
        }
    },
    AfterDoctypeName {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            if (characterReader.isEmpty()) {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
                return;
            }
            if (characterReader.matchesAny('\t', '\n', '\r', '\f', ' ')) {
                characterReader.advance();
            } else if (characterReader.matches((char) Typography.greater)) {
                tokeniser.emitDoctypePending();
                tokeniser.advanceTransition(TokeniserState.Data);
            } else {
                String str = DocumentType.PUBLIC_KEY;
                if (characterReader.matchConsumeIgnoreCase(str)) {
                    tokeniser.doctypePending.pubSysKey = str;
                    tokeniser.transition(TokeniserState.AfterDoctypePublicKeyword);
                } else {
                    str = DocumentType.SYSTEM_KEY;
                    if (characterReader.matchConsumeIgnoreCase(str) != null) {
                        tokeniser.doctypePending.pubSysKey = str;
                        tokeniser.transition(TokeniserState.AfterDoctypeSystemKeyword);
                    } else {
                        tokeniser.error((TokeniserState) this);
                        tokeniser.doctypePending.forceQuirks = true;
                        tokeniser.advanceTransition(TokeniserState.BogusDoctype);
                    }
                }
            }
        }
    },
    AfterDoctypePublicKeyword {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13 || characterReader == 32) {
                tokeniser.transition(TokeniserState.BeforeDoctypePublicIdentifier);
            } else if (characterReader == 34) {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
            } else if (characterReader == 39) {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.DoctypePublicIdentifier_singleQuoted);
            } else if (characterReader == 62) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.transition(TokeniserState.BogusDoctype);
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    BeforeDoctypePublicIdentifier {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader != 9 && characterReader != 10 && characterReader != 12 && characterReader != 13 && characterReader != 32) {
                if (characterReader == 34) {
                    tokeniser.transition(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                } else if (characterReader == 39) {
                    tokeniser.transition(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                } else if (characterReader == 62) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                } else if (characterReader != 65535) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.transition(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.eofError(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                }
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.publicIdentifier.append('�');
            } else if (characterReader == 34) {
                tokeniser.transition(TokeniserState.AfterDoctypePublicIdentifier);
            } else if (characterReader == 62) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.doctypePending.publicIdentifier.append(characterReader);
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    DoctypePublicIdentifier_singleQuoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.publicIdentifier.append('�');
            } else if (characterReader == 39) {
                tokeniser.transition(TokeniserState.AfterDoctypePublicIdentifier);
            } else if (characterReader == 62) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.doctypePending.publicIdentifier.append(characterReader);
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    AfterDoctypePublicIdentifier {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13 || characterReader == 32) {
                tokeniser.transition(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
            } else if (characterReader == 34) {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            } else if (characterReader == 39) {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
            } else if (characterReader == 62) {
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.transition(TokeniserState.BogusDoctype);
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader != 9 && characterReader != 10 && characterReader != 12 && characterReader != 13 && characterReader != 32) {
                if (characterReader == 34) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                } else if (characterReader == 39) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                } else if (characterReader == 62) {
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                } else if (characterReader != 65535) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.transition(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.eofError(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                }
            }
        }
    },
    AfterDoctypeSystemKeyword {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13 || characterReader == 32) {
                tokeniser.transition(TokeniserState.BeforeDoctypeSystemIdentifier);
            } else if (characterReader == 34) {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
            } else if (characterReader == 39) {
                tokeniser.error((TokeniserState) this);
                tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
            } else if (characterReader == 62) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    BeforeDoctypeSystemIdentifier {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader != 9 && characterReader != 10 && characterReader != 12 && characterReader != 13 && characterReader != 32) {
                if (characterReader == 34) {
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                } else if (characterReader == 39) {
                    tokeniser.transition(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                } else if (characterReader == 62) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                } else if (characterReader != 65535) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.transition(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.eofError(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                }
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.systemIdentifier.append('�');
            } else if (characterReader == 34) {
                tokeniser.transition(TokeniserState.AfterDoctypeSystemIdentifier);
            } else if (characterReader == 62) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.doctypePending.systemIdentifier.append(characterReader);
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    DoctypeSystemIdentifier_singleQuoted {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == null) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.systemIdentifier.append('�');
            } else if (characterReader == 39) {
                tokeniser.transition(TokeniserState.AfterDoctypeSystemIdentifier);
            } else if (characterReader == 62) {
                tokeniser.error((TokeniserState) this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader != 65535) {
                tokeniser.doctypePending.systemIdentifier.append(characterReader);
            } else {
                tokeniser.eofError(this);
                tokeniser.doctypePending.forceQuirks = true;
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    AfterDoctypeSystemIdentifier {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader != 9 && characterReader != 10 && characterReader != 12 && characterReader != 13 && characterReader != 32) {
                if (characterReader == 62) {
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                } else if (characterReader != 65535) {
                    tokeniser.error((TokeniserState) this);
                    tokeniser.transition(TokeniserState.BogusDoctype);
                } else {
                    tokeniser.eofError(this);
                    tokeniser.doctypePending.forceQuirks = true;
                    tokeniser.emitDoctypePending();
                    tokeniser.transition(TokeniserState.Data);
                }
            }
        }
    },
    BogusDoctype {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            characterReader = characterReader.consume();
            if (characterReader == 62) {
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            } else if (characterReader == 65535) {
                tokeniser.emitDoctypePending();
                tokeniser.transition(TokeniserState.Data);
            }
        }
    },
    CdataSection {
        void read(Tokeniser tokeniser, CharacterReader characterReader) {
            String str = DOM.CDATA_END;
            tokeniser.dataBuffer.append(characterReader.consumeTo(str));
            if (characterReader.matchConsume(str) || characterReader.isEmpty() != null) {
                tokeniser.emit(new CData(tokeniser.dataBuffer.toString()));
                tokeniser.transition(TokeniserState.Data);
            }
        }
    };
    
    static final char[] attributeDoubleValueCharsSorted = null;
    static final char[] attributeNameCharsSorted = null;
    static final char[] attributeSingleValueCharsSorted = null;
    static final char[] attributeValueUnquoted = null;
    private static final char eof = '￿';
    static final char nullChar = '\u0000';
    private static final char replacementChar = '�';
    private static final String replacementStr = null;

    abstract void read(Tokeniser tokeniser, CharacterReader characterReader);

    static {
        attributeSingleValueCharsSorted = new char[]{'\u0000', Typography.amp, '\''};
        attributeDoubleValueCharsSorted = new char[]{'\u0000', Typography.quote, Typography.amp};
        attributeNameCharsSorted = new char[]{'\u0000', '\t', '\n', '\f', '\r', ' ', Typography.quote, '\'', IOUtils.DIR_SEPARATOR_UNIX, Typography.less, '=', Typography.greater};
        attributeValueUnquoted = new char[]{'\u0000', '\t', '\n', '\f', '\r', ' ', Typography.quote, Typography.amp, '\'', Typography.less, '=', Typography.greater, '`'};
        replacementStr = String.valueOf('�');
    }

    private static void handleDataEndTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState) {
        if (characterReader.matchesLetter()) {
            String consumeLetterSequence = characterReader.consumeLetterSequence();
            tokeniser.tagPending.appendTagName(consumeLetterSequence);
            tokeniser.dataBuffer.append(consumeLetterSequence);
            return;
        }
        Object obj = 1;
        if (tokeniser.isAppropriateEndTagToken() && !characterReader.isEmpty()) {
            characterReader = characterReader.consume();
            if (characterReader == 9 || characterReader == 10 || characterReader == 12 || characterReader == 13 || characterReader == 32) {
                tokeniser.transition(BeforeAttributeName);
            } else if (characterReader == 47) {
                tokeniser.transition(SelfClosingStartTag);
            } else if (characterReader != 62) {
                tokeniser.dataBuffer.append(characterReader);
            } else {
                tokeniser.emitTagPending();
                tokeniser.transition(Data);
            }
            obj = null;
        }
        if (obj != null) {
            characterReader = new StringBuilder();
            characterReader.append("</");
            characterReader.append(tokeniser.dataBuffer.toString());
            tokeniser.emit(characterReader.toString());
            tokeniser.transition(tokeniserState);
        }
    }

    private static void readRawData(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char current = characterReader.current();
        if (current == '\u0000') {
            tokeniser.error(tokeniserState);
            characterReader.advance();
            tokeniser.emit('�');
        } else if (current == Typography.less) {
            tokeniser.advanceTransition(tokeniserState2);
        } else if (current != '￿') {
            tokeniser.emit(characterReader.consumeRawData());
        } else {
            tokeniser.emit(new EOF());
        }
    }

    private static void readCharRef(Tokeniser tokeniser, TokeniserState tokeniserState) {
        int[] consumeCharacterReference = tokeniser.consumeCharacterReference(null, false);
        if (consumeCharacterReference == null) {
            tokeniser.emit((char) Typography.amp);
        } else {
            tokeniser.emit(consumeCharacterReference);
        }
        tokeniser.transition(tokeniserState);
    }

    private static void readEndTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.matchesLetter() != null) {
            tokeniser.createTagPending(null);
            tokeniser.transition(tokeniserState);
            return;
        }
        tokeniser.emit("</");
        tokeniser.transition(tokeniserState2);
    }

    private static void handleDataDoubleEscapeTag(Tokeniser tokeniser, CharacterReader characterReader, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (characterReader.matchesLetter()) {
            String consumeLetterSequence = characterReader.consumeLetterSequence();
            tokeniser.dataBuffer.append(consumeLetterSequence);
            tokeniser.emit(consumeLetterSequence);
            return;
        }
        char consume = characterReader.consume();
        if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r' || consume == ' ' || consume == IOUtils.DIR_SEPARATOR_UNIX || consume == Typography.greater) {
            if (tokeniser.dataBuffer.toString().equals("script") != null) {
                tokeniser.transition(tokeniserState);
            } else {
                tokeniser.transition(tokeniserState2);
            }
            tokeniser.emit(consume);
        } else {
            characterReader.unconsume();
            tokeniser.transition(tokeniserState2);
        }
    }
}
