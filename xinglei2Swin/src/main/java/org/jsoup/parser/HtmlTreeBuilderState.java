package org.jsoup.parser;

import com.alipay.sdk.cons.c;
import com.coremedia.iso.boxes.MetaBox;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonservice.api.ApiConstant.PHONE;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.slzhibo.library.utils.LogConstants;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import org.bouncycastle.i18n.ErrorBundle;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.QuirksMode;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.parser.Token.TokenType;

enum HtmlTreeBuilderState {
    Initial {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                return true;
            }
            if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (token.isDoctype()) {
                token = token.asDoctype();
                Node documentType = new DocumentType(htmlTreeBuilder.settings.normalizeTag(token.getName()), token.getPublicIdentifier(), token.getSystemIdentifier());
                documentType.setPubSysKey(token.getPubSysKey());
                htmlTreeBuilder.getDocument().appendChild(documentType);
                if (token.isForceQuirks() != null) {
                    htmlTreeBuilder.getDocument().quirksMode(QuirksMode.quirks);
                }
                htmlTreeBuilder.transition(HtmlTreeBuilderState.BeforeHtml);
            } else {
                htmlTreeBuilder.transition(HtmlTreeBuilderState.BeforeHtml);
                return htmlTreeBuilder.process(token);
            }
            return true;
        }
    },
    BeforeHtml {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
                return false;
            }
            if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isStartTag() && token.asStartTag().normalName().equals(PayResultp.HTML)) {
                htmlTreeBuilder.insert(token.asStartTag());
                htmlTreeBuilder.transition(HtmlTreeBuilderState.BeforeHead);
            } else if (token.isEndTag() && StringUtil.inSorted(token.asEndTag().normalName(), Constants.BeforeHtmlToHead)) {
                return anythingElse(token, htmlTreeBuilder);
            } else {
                if (!token.isEndTag()) {
                    return anythingElse(token, htmlTreeBuilder);
                }
                htmlTreeBuilder.error(this);
                return false;
            }
            return true;
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.insertStartTag(PayResultp.HTML);
            htmlTreeBuilder.transition(HtmlTreeBuilderState.BeforeHead);
            return htmlTreeBuilder.process(token);
        }
    },
    BeforeHead {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
                return false;
            } else if (token.isStartTag() && token.asStartTag().normalName().equals(PayResultp.HTML)) {
                return HtmlTreeBuilderState.InBody.process(token, htmlTreeBuilder);
            } else {
                boolean isStartTag = token.isStartTag();
                String str = TtmlNode.TAG_HEAD;
                if (isStartTag && token.asStartTag().normalName().equals(str)) {
                    htmlTreeBuilder.setHeadElement(htmlTreeBuilder.insert(token.asStartTag()));
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InHead);
                } else if (token.isEndTag() && StringUtil.inSorted(token.asEndTag().normalName(), Constants.BeforeHtmlToHead)) {
                    htmlTreeBuilder.processStartTag(str);
                    return htmlTreeBuilder.process(token);
                } else if (token.isEndTag()) {
                    htmlTreeBuilder.error(this);
                    return false;
                } else {
                    htmlTreeBuilder.processStartTag(str);
                    return htmlTreeBuilder.process(token);
                }
            }
            return true;
        }
    },
    InHead {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
                return true;
            }
            int i = AnonymousClass24.$SwitchMap$org$jsoup$parser$Token$TokenType[token.type.ordinal()];
            if (i == 1) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (i != 2) {
                String str = TtmlNode.TAG_HEAD;
                if (i == 3) {
                    StartTag asStartTag = token.asStartTag();
                    String normalName = asStartTag.normalName();
                    if (normalName.equals(PayResultp.HTML)) {
                        return HtmlTreeBuilderState.InBody.process(token, htmlTreeBuilder);
                    }
                    if (StringUtil.inSorted(normalName, Constants.InHeadEmpty)) {
                        token = htmlTreeBuilder.insertEmpty(asStartTag);
                        if (normalName.equals("base") && token.hasAttr("href")) {
                            htmlTreeBuilder.maybeSetBaseUri(token);
                        }
                    } else if (normalName.equals(MetaBox.TYPE)) {
                        htmlTreeBuilder.insertEmpty(asStartTag);
                    } else if (normalName.equals("title")) {
                        HtmlTreeBuilderState.handleRcData(asStartTag, htmlTreeBuilder);
                    } else if (StringUtil.inSorted(normalName, Constants.InHeadRaw)) {
                        HtmlTreeBuilderState.handleRawtext(asStartTag, htmlTreeBuilder);
                    } else if (normalName.equals("noscript")) {
                        htmlTreeBuilder.insert(asStartTag);
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.InHeadNoscript);
                    } else if (normalName.equals("script")) {
                        htmlTreeBuilder.tokeniser.transition(TokeniserState.ScriptData);
                        htmlTreeBuilder.markInsertionMode();
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.Text);
                        htmlTreeBuilder.insert(asStartTag);
                    } else if (!normalName.equals(str)) {
                        return anythingElse(token, htmlTreeBuilder);
                    } else {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                } else if (i != 4) {
                    return anythingElse(token, htmlTreeBuilder);
                } else {
                    String normalName2 = token.asEndTag().normalName();
                    if (normalName2.equals(str)) {
                        htmlTreeBuilder.pop();
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.AfterHead);
                    } else if (StringUtil.inSorted(normalName2, Constants.InHeadEnd)) {
                        return anythingElse(token, htmlTreeBuilder);
                    } else {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                }
            } else {
                htmlTreeBuilder.error(this);
                return false;
            }
            return true;
        }

        private boolean anythingElse(Token token, TreeBuilder treeBuilder) {
            treeBuilder.processEndTag(TtmlNode.TAG_HEAD);
            return treeBuilder.process(token);
        }
    },
    InHeadNoscript {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
            } else if (token.isStartTag() && token.asStartTag().normalName().equals(PayResultp.HTML)) {
                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.isEndTag() && token.asEndTag().normalName().equals("noscript")) {
                    htmlTreeBuilder.pop();
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InHead);
                } else {
                    if (!(HtmlTreeBuilderState.isWhitespace(token) || token.isComment())) {
                        if (!token.isStartTag() || !StringUtil.inSorted(token.asStartTag().normalName(), Constants.InHeadNoScriptHead)) {
                            if (token.isEndTag() && token.asEndTag().normalName().equals(TtmlNode.TAG_BR)) {
                                return anythingElse(token, htmlTreeBuilder);
                            }
                            if ((!token.isStartTag() || !StringUtil.inSorted(token.asStartTag().normalName(), Constants.InHeadNoscriptIgnore)) && !token.isEndTag()) {
                                return anythingElse(token, htmlTreeBuilder);
                            }
                            htmlTreeBuilder.error(this);
                            return null;
                        }
                    }
                    return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InHead);
                }
            }
            return true;
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.error(this);
            htmlTreeBuilder.insert(new Character().data(token.toString()));
            return true;
        }
    },
    AfterHead {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
            } else if (token.isStartTag()) {
                StartTag asStartTag = token.asStartTag();
                String normalName = asStartTag.normalName();
                if (normalName.equals(PayResultp.HTML)) {
                    return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
                }
                if (normalName.equals(TtmlNode.TAG_BODY)) {
                    htmlTreeBuilder.insert(asStartTag);
                    htmlTreeBuilder.framesetOk(false);
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InBody);
                } else if (normalName.equals("frameset")) {
                    htmlTreeBuilder.insert(asStartTag);
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InFrameset);
                } else if (StringUtil.inSorted(normalName, Constants.InBodyStartToHead)) {
                    htmlTreeBuilder.error(this);
                    Element headElement = htmlTreeBuilder.getHeadElement();
                    htmlTreeBuilder.push(headElement);
                    htmlTreeBuilder.process(token, HtmlTreeBuilderState.InHead);
                    htmlTreeBuilder.removeFromStack(headElement);
                } else if (normalName.equals(TtmlNode.TAG_HEAD)) {
                    htmlTreeBuilder.error(this);
                    return false;
                } else {
                    anythingElse(token, htmlTreeBuilder);
                }
            } else if (!token.isEndTag()) {
                anythingElse(token, htmlTreeBuilder);
            } else if (StringUtil.inSorted(token.asEndTag().normalName(), Constants.AfterHeadBody)) {
                anythingElse(token, htmlTreeBuilder);
            } else {
                htmlTreeBuilder.error(this);
                return false;
            }
            return true;
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.processStartTag(TtmlNode.TAG_BODY);
            htmlTreeBuilder.framesetOk(true);
            return htmlTreeBuilder.process(token);
        }
    },
    InBody {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            int i = AnonymousClass24.$SwitchMap$org$jsoup$parser$Token$TokenType[token.type.ordinal()];
            if (i == 1) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (i == 2) {
                htmlTreeBuilder.error(this);
                return false;
            } else if (i == 3) {
                return inBodyStartTag(token, htmlTreeBuilder);
            } else {
                if (i == 4) {
                    return inBodyEndTag(token, htmlTreeBuilder);
                }
                if (i == 5) {
                    Character asCharacter = token.asCharacter();
                    if (asCharacter.getData().equals(HtmlTreeBuilderState.nullString)) {
                        htmlTreeBuilder.error(this);
                        return false;
                    } else if (htmlTreeBuilder.framesetOk() && HtmlTreeBuilderState.isWhitespace((Token) asCharacter)) {
                        htmlTreeBuilder.reconstructFormattingElements();
                        htmlTreeBuilder.insert(asCharacter);
                    } else {
                        htmlTreeBuilder.reconstructFormattingElements();
                        htmlTreeBuilder.insert(asCharacter);
                        htmlTreeBuilder.framesetOk(false);
                    }
                }
            }
            return true;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean inBodyStartTag(org.jsoup.parser.Token r17, org.jsoup.parser.HtmlTreeBuilder r18) {
            /*
            r16 = this;
            r0 = r16;
            r1 = r18;
            r2 = r17.asStartTag();
            r3 = r2.normalName();
            r4 = r3.hashCode();
            r6 = "nobr";
            r7 = "form";
            r8 = "body";
            r9 = "li";
            r10 = "hr";
            r11 = "option";
            r12 = "button";
            r13 = "a";
            r14 = 1;
            r15 = 0;
            switch(r4) {
                case -1644953643: goto L_0x01ae;
                case -1377687758: goto L_0x01a5;
                case -1191214428: goto L_0x019a;
                case -1010136971: goto L_0x0191;
                case -1003243718: goto L_0x0186;
                case -906021636: goto L_0x017b;
                case -80773204: goto L_0x0170;
                case 97: goto L_0x0168;
                case 3200: goto L_0x015d;
                case 3216: goto L_0x0152;
                case 3338: goto L_0x0148;
                case 3453: goto L_0x013f;
                case 3646: goto L_0x0133;
                case 3650: goto L_0x0127;
                case 111267: goto L_0x011b;
                case 114276: goto L_0x010f;
                case 118811: goto L_0x0103;
                case 3029410: goto L_0x00fa;
                case 3148996: goto L_0x00f1;
                case 3213227: goto L_0x00e6;
                case 3344136: goto L_0x00da;
                case 3386833: goto L_0x00d0;
                case 3536714: goto L_0x00c5;
                case 100313435: goto L_0x00b9;
                case 100358090: goto L_0x00ad;
                case 110115790: goto L_0x00a1;
                case 181975684: goto L_0x0095;
                case 1973234167: goto L_0x008a;
                case 2091304424: goto L_0x007e;
                case 2115613112: goto L_0x0072;
                default: goto L_0x0025;
            };
        L_0x0025:
            switch(r4) {
                case 3273: goto L_0x0066;
                case 3274: goto L_0x005a;
                case 3275: goto L_0x004e;
                case 3276: goto L_0x0042;
                case 3277: goto L_0x0036;
                case 3278: goto L_0x002a;
                default: goto L_0x0028;
            };
        L_0x0028:
            goto L_0x01b8;
        L_0x002a:
            r4 = "h6";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0032:
            r4 = 27;
            goto L_0x01b9;
        L_0x0036:
            r4 = "h5";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x003e:
            r4 = 26;
            goto L_0x01b9;
        L_0x0042:
            r4 = "h4";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x004a:
            r4 = 25;
            goto L_0x01b9;
        L_0x004e:
            r4 = "h3";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0056:
            r4 = 24;
            goto L_0x01b9;
        L_0x005a:
            r4 = "h2";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0062:
            r4 = 23;
            goto L_0x01b9;
        L_0x0066:
            r4 = "h1";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x006e:
            r4 = 22;
            goto L_0x01b9;
        L_0x0072:
            r4 = "noembed";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x007a:
            r4 = 18;
            goto L_0x01b9;
        L_0x007e:
            r4 = "isindex";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0086:
            r4 = 14;
            goto L_0x01b9;
        L_0x008a:
            r4 = "plaintext";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0092:
            r4 = 7;
            goto L_0x01b9;
        L_0x0095:
            r4 = "listing";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x009d:
            r4 = 29;
            goto L_0x01b9;
        L_0x00a1:
            r4 = "table";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x00a9:
            r4 = 10;
            goto L_0x01b9;
        L_0x00ad:
            r4 = "input";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x00b5:
            r4 = 11;
            goto L_0x01b9;
        L_0x00b9:
            r4 = "image";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x00c1:
            r4 = 13;
            goto L_0x01b9;
        L_0x00c5:
            r4 = "span";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x00cd:
            r4 = 1;
            goto L_0x01b9;
        L_0x00d0:
            r4 = r3.equals(r6);
            if (r4 == 0) goto L_0x01b8;
        L_0x00d6:
            r4 = 9;
            goto L_0x01b9;
        L_0x00da:
            r4 = "math";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x00e2:
            r4 = 20;
            goto L_0x01b9;
        L_0x00e6:
            r4 = "html";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x00ee:
            r4 = 3;
            goto L_0x01b9;
        L_0x00f1:
            r4 = r3.equals(r7);
            if (r4 == 0) goto L_0x01b8;
        L_0x00f7:
            r4 = 6;
            goto L_0x01b9;
        L_0x00fa:
            r4 = r3.equals(r8);
            if (r4 == 0) goto L_0x01b8;
        L_0x0100:
            r4 = 4;
            goto L_0x01b9;
        L_0x0103:
            r4 = "xmp";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x010b:
            r4 = 16;
            goto L_0x01b9;
        L_0x010f:
            r4 = "svg";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0117:
            r4 = 21;
            goto L_0x01b9;
        L_0x011b:
            r4 = "pre";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0123:
            r4 = 28;
            goto L_0x01b9;
        L_0x0127:
            r4 = "rt";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x012f:
            r4 = 35;
            goto L_0x01b9;
        L_0x0133:
            r4 = "rp";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x013b:
            r4 = 34;
            goto L_0x01b9;
        L_0x013f:
            r4 = r3.equals(r9);
            if (r4 == 0) goto L_0x01b8;
        L_0x0145:
            r4 = 2;
            goto L_0x01b9;
        L_0x0148:
            r4 = r3.equals(r10);
            if (r4 == 0) goto L_0x01b8;
        L_0x014e:
            r4 = 12;
            goto L_0x01b9;
        L_0x0152:
            r4 = "dt";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x015a:
            r4 = 31;
            goto L_0x01b9;
        L_0x015d:
            r4 = "dd";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0165:
            r4 = 30;
            goto L_0x01b9;
        L_0x0168:
            r4 = r3.equals(r13);
            if (r4 == 0) goto L_0x01b8;
        L_0x016e:
            r4 = 0;
            goto L_0x01b9;
        L_0x0170:
            r4 = "optgroup";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0178:
            r4 = 32;
            goto L_0x01b9;
        L_0x017b:
            r4 = "select";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x0183:
            r4 = 19;
            goto L_0x01b9;
        L_0x0186:
            r4 = "textarea";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x018e:
            r4 = 15;
            goto L_0x01b9;
        L_0x0191:
            r4 = r3.equals(r11);
            if (r4 == 0) goto L_0x01b8;
        L_0x0197:
            r4 = 33;
            goto L_0x01b9;
        L_0x019a:
            r4 = "iframe";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x01a2:
            r4 = 17;
            goto L_0x01b9;
        L_0x01a5:
            r4 = r3.equals(r12);
            if (r4 == 0) goto L_0x01b8;
        L_0x01ab:
            r4 = 8;
            goto L_0x01b9;
        L_0x01ae:
            r4 = "frameset";
            r4 = r3.equals(r4);
            if (r4 == 0) goto L_0x01b8;
        L_0x01b6:
            r4 = 5;
            goto L_0x01b9;
        L_0x01b8:
            r4 = -1;
        L_0x01b9:
            r5 = "p";
            switch(r4) {
                case 0: goto L_0x05a9;
                case 1: goto L_0x05a1;
                case 2: goto L_0x055b;
                case 3: goto L_0x0528;
                case 4: goto L_0x04d3;
                case 5: goto L_0x047e;
                case 6: goto L_0x0466;
                case 7: goto L_0x0451;
                case 8: goto L_0x0435;
                case 9: goto L_0x041a;
                case 10: goto L_0x03f8;
                case 11: goto L_0x03de;
                case 12: goto L_0x03cd;
                case 13: goto L_0x03b5;
                case 14: goto L_0x0328;
                case 15: goto L_0x030b;
                case 16: goto L_0x02f7;
                case 17: goto L_0x02ef;
                case 18: goto L_0x02ea;
                case 19: goto L_0x02a6;
                case 20: goto L_0x029e;
                case 21: goto L_0x0296;
                case 22: goto L_0x0272;
                case 23: goto L_0x0272;
                case 24: goto L_0x0272;
                case 25: goto L_0x0272;
                case 26: goto L_0x0272;
                case 27: goto L_0x0272;
                case 28: goto L_0x025a;
                case 29: goto L_0x025a;
                case 30: goto L_0x020e;
                case 31: goto L_0x020e;
                case 32: goto L_0x01f5;
                case 33: goto L_0x01f5;
                case 34: goto L_0x01d1;
                case 35: goto L_0x01d1;
                default: goto L_0x01be;
            };
        L_0x01be:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartEmptyFormatters;
            r4 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r4 == 0) goto L_0x05cc;
        L_0x01c6:
            r18.reconstructFormattingElements();
            r1.insertEmpty(r2);
            r1.framesetOk(r15);
            goto L_0x0638;
        L_0x01d1:
            r3 = "ruby";
            r4 = r1.inScope(r3);
            if (r4 == 0) goto L_0x0638;
        L_0x01d9:
            r18.generateImpliedEndTags();
            r4 = r18.currentElement();
            r4 = r4.normalName();
            r4 = r4.equals(r3);
            if (r4 != 0) goto L_0x01f0;
        L_0x01ea:
            r1.error(r0);
            r1.popStackToBefore(r3);
        L_0x01f0:
            r1.insert(r2);
            goto L_0x0638;
        L_0x01f5:
            r3 = r18.currentElement();
            r3 = r3.normalName();
            r3 = r3.equals(r11);
            if (r3 == 0) goto L_0x0206;
        L_0x0203:
            r1.processEndTag(r11);
        L_0x0206:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            goto L_0x0638;
        L_0x020e:
            r1.framesetOk(r15);
            r3 = r18.getStack();
            r4 = r3.size();
            r4 = r4 - r14;
        L_0x021a:
            if (r4 <= 0) goto L_0x024c;
        L_0x021c:
            r6 = r3.get(r4);
            r6 = (org.jsoup.nodes.Element) r6;
            r7 = r6.normalName();
            r8 = org.jsoup.parser.HtmlTreeBuilderState.Constants.DdDt;
            r7 = org.jsoup.internal.StringUtil.inSorted(r7, r8);
            if (r7 == 0) goto L_0x0236;
        L_0x022e:
            r3 = r6.normalName();
            r1.processEndTag(r3);
            goto L_0x024c;
        L_0x0236:
            r7 = r1.isSpecial(r6);
            if (r7 == 0) goto L_0x0249;
        L_0x023c:
            r6 = r6.normalName();
            r7 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartLiBreakers;
            r6 = org.jsoup.internal.StringUtil.inSorted(r6, r7);
            if (r6 != 0) goto L_0x0249;
        L_0x0248:
            goto L_0x024c;
        L_0x0249:
            r4 = r4 + -1;
            goto L_0x021a;
        L_0x024c:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x0255;
        L_0x0252:
            r1.processEndTag(r5);
        L_0x0255:
            r1.insert(r2);
            goto L_0x0638;
        L_0x025a:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x0263;
        L_0x0260:
            r1.processEndTag(r5);
        L_0x0263:
            r1.insert(r2);
            r2 = r1.reader;
            r3 = "\n";
            r2.matchConsume(r3);
            r1.framesetOk(r15);
            goto L_0x0638;
        L_0x0272:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x027b;
        L_0x0278:
            r1.processEndTag(r5);
        L_0x027b:
            r3 = r18.currentElement();
            r3 = r3.normalName();
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.Headings;
            r3 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r3 == 0) goto L_0x0291;
        L_0x028b:
            r1.error(r0);
            r18.pop();
        L_0x0291:
            r1.insert(r2);
            goto L_0x0638;
        L_0x0296:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            goto L_0x0638;
        L_0x029e:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            goto L_0x0638;
        L_0x02a6:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            r1.framesetOk(r15);
            r2 = r18.state();
            r3 = org.jsoup.parser.HtmlTreeBuilderState.InTable;
            r3 = r2.equals(r3);
            if (r3 != 0) goto L_0x02e3;
        L_0x02bb:
            r3 = org.jsoup.parser.HtmlTreeBuilderState.InCaption;
            r3 = r2.equals(r3);
            if (r3 != 0) goto L_0x02e3;
        L_0x02c3:
            r3 = org.jsoup.parser.HtmlTreeBuilderState.InTableBody;
            r3 = r2.equals(r3);
            if (r3 != 0) goto L_0x02e3;
        L_0x02cb:
            r3 = org.jsoup.parser.HtmlTreeBuilderState.InRow;
            r3 = r2.equals(r3);
            if (r3 != 0) goto L_0x02e3;
        L_0x02d3:
            r3 = org.jsoup.parser.HtmlTreeBuilderState.InCell;
            r2 = r2.equals(r3);
            if (r2 == 0) goto L_0x02dc;
        L_0x02db:
            goto L_0x02e3;
        L_0x02dc:
            r2 = org.jsoup.parser.HtmlTreeBuilderState.InSelect;
            r1.transition(r2);
            goto L_0x0638;
        L_0x02e3:
            r2 = org.jsoup.parser.HtmlTreeBuilderState.InSelectInTable;
            r1.transition(r2);
            goto L_0x0638;
        L_0x02ea:
            org.jsoup.parser.HtmlTreeBuilderState.handleRawtext(r2, r1);
            goto L_0x0638;
        L_0x02ef:
            r1.framesetOk(r15);
            org.jsoup.parser.HtmlTreeBuilderState.handleRawtext(r2, r1);
            goto L_0x0638;
        L_0x02f7:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x0300;
        L_0x02fd:
            r1.processEndTag(r5);
        L_0x0300:
            r18.reconstructFormattingElements();
            r1.framesetOk(r15);
            org.jsoup.parser.HtmlTreeBuilderState.handleRawtext(r2, r1);
            goto L_0x0638;
        L_0x030b:
            r1.insert(r2);
            r2 = r2.isSelfClosing();
            if (r2 != 0) goto L_0x0638;
        L_0x0314:
            r2 = r1.tokeniser;
            r3 = org.jsoup.parser.TokeniserState.Rcdata;
            r2.transition(r3);
            r18.markInsertionMode();
            r1.framesetOk(r15);
            r2 = org.jsoup.parser.HtmlTreeBuilderState.Text;
            r1.transition(r2);
            goto L_0x0638;
        L_0x0328:
            r1.error(r0);
            r3 = r18.getFormElement();
            if (r3 == 0) goto L_0x0332;
        L_0x0331:
            return r15;
        L_0x0332:
            r1.processStartTag(r7);
            r3 = r2.attributes;
            r4 = "action";
            r3 = r3.hasKey(r4);
            if (r3 == 0) goto L_0x034c;
        L_0x033f:
            r3 = r18.getFormElement();
            r5 = r2.attributes;
            r5 = r5.get(r4);
            r3.attr(r4, r5);
        L_0x034c:
            r1.processStartTag(r10);
            r3 = "label";
            r1.processStartTag(r3);
            r3 = r2.attributes;
            r4 = "prompt";
            r3 = r3.hasKey(r4);
            if (r3 == 0) goto L_0x0367;
        L_0x035e:
            r3 = r2.attributes;
            r4 = "prompt";
            r3 = r3.get(r4);
            goto L_0x0369;
        L_0x0367:
            r3 = "This is a searchable index. Enter search keywords: ";
        L_0x0369:
            r4 = new org.jsoup.parser.Token$Character;
            r4.<init>();
            r3 = r4.data(r3);
            r1.process(r3);
            r3 = new org.jsoup.nodes.Attributes;
            r3.<init>();
            r2 = r2.attributes;
            r2 = r2.iterator();
        L_0x0380:
            r4 = r2.hasNext();
            if (r4 == 0) goto L_0x039c;
        L_0x0386:
            r4 = r2.next();
            r4 = (org.jsoup.nodes.Attribute) r4;
            r5 = r4.getKey();
            r6 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartInputAttribs;
            r5 = org.jsoup.internal.StringUtil.inSorted(r5, r6);
            if (r5 != 0) goto L_0x0380;
        L_0x0398:
            r3.put(r4);
            goto L_0x0380;
        L_0x039c:
            r2 = "name";
            r4 = "isindex";
            r3.put(r2, r4);
            r2 = "input";
            r1.processStartTag(r2, r3);
            r2 = "label";
            r1.processEndTag(r2);
            r1.processStartTag(r10);
            r1.processEndTag(r7);
            goto L_0x0638;
        L_0x03b5:
            r3 = "svg";
            r3 = r1.getFromStack(r3);
            if (r3 != 0) goto L_0x03c8;
        L_0x03bd:
            r3 = "img";
            r2 = r2.name(r3);
            r1 = r1.process(r2);
            return r1;
        L_0x03c8:
            r1.insert(r2);
            goto L_0x0638;
        L_0x03cd:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x03d6;
        L_0x03d3:
            r1.processEndTag(r5);
        L_0x03d6:
            r1.insertEmpty(r2);
            r1.framesetOk(r15);
            goto L_0x0638;
        L_0x03de:
            r18.reconstructFormattingElements();
            r2 = r1.insertEmpty(r2);
            r3 = "type";
            r2 = r2.attr(r3);
            r3 = "hidden";
            r2 = r2.equalsIgnoreCase(r3);
            if (r2 != 0) goto L_0x0638;
        L_0x03f3:
            r1.framesetOk(r15);
            goto L_0x0638;
        L_0x03f8:
            r3 = r18.getDocument();
            r3 = r3.quirksMode();
            r4 = org.jsoup.nodes.Document.QuirksMode.quirks;
            if (r3 == r4) goto L_0x040d;
        L_0x0404:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x040d;
        L_0x040a:
            r1.processEndTag(r5);
        L_0x040d:
            r1.insert(r2);
            r1.framesetOk(r15);
            r2 = org.jsoup.parser.HtmlTreeBuilderState.InTable;
            r1.transition(r2);
            goto L_0x0638;
        L_0x041a:
            r18.reconstructFormattingElements();
            r3 = r1.inScope(r6);
            if (r3 == 0) goto L_0x042c;
        L_0x0423:
            r1.error(r0);
            r1.processEndTag(r6);
            r18.reconstructFormattingElements();
        L_0x042c:
            r2 = r1.insert(r2);
            r1.pushActiveFormattingElements(r2);
            goto L_0x0638;
        L_0x0435:
            r3 = r1.inButtonScope(r12);
            if (r3 == 0) goto L_0x0446;
        L_0x043b:
            r1.error(r0);
            r1.processEndTag(r12);
            r1.process(r2);
            goto L_0x0638;
        L_0x0446:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            r1.framesetOk(r15);
            goto L_0x0638;
        L_0x0451:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x045a;
        L_0x0457:
            r1.processEndTag(r5);
        L_0x045a:
            r1.insert(r2);
            r1 = r1.tokeniser;
            r2 = org.jsoup.parser.TokeniserState.PLAINTEXT;
            r1.transition(r2);
            goto L_0x0638;
        L_0x0466:
            r3 = r18.getFormElement();
            if (r3 == 0) goto L_0x0470;
        L_0x046c:
            r1.error(r0);
            return r15;
        L_0x0470:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x0479;
        L_0x0476:
            r1.processEndTag(r5);
        L_0x0479:
            r1.insertForm(r2, r14);
            goto L_0x0638;
        L_0x047e:
            r1.error(r0);
            r3 = r18.getStack();
            r4 = r3.size();
            if (r4 == r14) goto L_0x04d2;
        L_0x048b:
            r4 = r3.size();
            r5 = 2;
            if (r4 <= r5) goto L_0x04a3;
        L_0x0492:
            r4 = r3.get(r14);
            r4 = (org.jsoup.nodes.Element) r4;
            r4 = r4.normalName();
            r4 = r4.equals(r8);
            if (r4 != 0) goto L_0x04a3;
        L_0x04a2:
            goto L_0x04d2;
        L_0x04a3:
            r4 = r18.framesetOk();
            if (r4 != 0) goto L_0x04aa;
        L_0x04a9:
            return r15;
        L_0x04aa:
            r4 = r3.get(r14);
            r4 = (org.jsoup.nodes.Element) r4;
            r5 = r4.parent();
            if (r5 == 0) goto L_0x04b9;
        L_0x04b6:
            r4.remove();
        L_0x04b9:
            r4 = r3.size();
            if (r4 <= r14) goto L_0x04c8;
        L_0x04bf:
            r4 = r3.size();
            r4 = r4 - r14;
            r3.remove(r4);
            goto L_0x04b9;
        L_0x04c8:
            r1.insert(r2);
            r2 = org.jsoup.parser.HtmlTreeBuilderState.InFrameset;
            r1.transition(r2);
            goto L_0x0638;
        L_0x04d2:
            return r15;
        L_0x04d3:
            r1.error(r0);
            r3 = r18.getStack();
            r4 = r3.size();
            if (r4 == r14) goto L_0x0527;
        L_0x04e0:
            r4 = r3.size();
            r5 = 2;
            if (r4 <= r5) goto L_0x04f8;
        L_0x04e7:
            r4 = r3.get(r14);
            r4 = (org.jsoup.nodes.Element) r4;
            r4 = r4.normalName();
            r4 = r4.equals(r8);
            if (r4 != 0) goto L_0x04f8;
        L_0x04f7:
            goto L_0x0527;
        L_0x04f8:
            r1.framesetOk(r15);
            r1 = r3.get(r14);
            r1 = (org.jsoup.nodes.Element) r1;
            r2 = r2.getAttributes();
            r2 = r2.iterator();
        L_0x0509:
            r3 = r2.hasNext();
            if (r3 == 0) goto L_0x0638;
        L_0x050f:
            r3 = r2.next();
            r3 = (org.jsoup.nodes.Attribute) r3;
            r4 = r3.getKey();
            r4 = r1.hasAttr(r4);
            if (r4 != 0) goto L_0x0509;
        L_0x051f:
            r4 = r1.attributes();
            r4.put(r3);
            goto L_0x0509;
        L_0x0527:
            return r15;
        L_0x0528:
            r1.error(r0);
            r1 = r18.getStack();
            r1 = r1.get(r15);
            r1 = (org.jsoup.nodes.Element) r1;
            r2 = r2.getAttributes();
            r2 = r2.iterator();
        L_0x053d:
            r3 = r2.hasNext();
            if (r3 == 0) goto L_0x0638;
        L_0x0543:
            r3 = r2.next();
            r3 = (org.jsoup.nodes.Attribute) r3;
            r4 = r3.getKey();
            r4 = r1.hasAttr(r4);
            if (r4 != 0) goto L_0x053d;
        L_0x0553:
            r4 = r1.attributes();
            r4.put(r3);
            goto L_0x053d;
        L_0x055b:
            r1.framesetOk(r15);
            r3 = r18.getStack();
            r4 = r3.size();
            r4 = r4 - r14;
        L_0x0567:
            if (r4 <= 0) goto L_0x0593;
        L_0x0569:
            r6 = r3.get(r4);
            r6 = (org.jsoup.nodes.Element) r6;
            r7 = r6.normalName();
            r7 = r7.equals(r9);
            if (r7 == 0) goto L_0x057d;
        L_0x0579:
            r1.processEndTag(r9);
            goto L_0x0593;
        L_0x057d:
            r7 = r1.isSpecial(r6);
            if (r7 == 0) goto L_0x0590;
        L_0x0583:
            r6 = r6.normalName();
            r7 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartLiBreakers;
            r6 = org.jsoup.internal.StringUtil.inSorted(r6, r7);
            if (r6 != 0) goto L_0x0590;
        L_0x058f:
            goto L_0x0593;
        L_0x0590:
            r4 = r4 + -1;
            goto L_0x0567;
        L_0x0593:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x059c;
        L_0x0599:
            r1.processEndTag(r5);
        L_0x059c:
            r1.insert(r2);
            goto L_0x0638;
        L_0x05a1:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            goto L_0x0638;
        L_0x05a9:
            r3 = r1.getActiveFormattingElement(r13);
            if (r3 == 0) goto L_0x05c1;
        L_0x05af:
            r1.error(r0);
            r1.processEndTag(r13);
            r3 = r1.getFromStack(r13);
            if (r3 == 0) goto L_0x05c1;
        L_0x05bb:
            r1.removeFromActiveFormattingElements(r3);
            r1.removeFromStack(r3);
        L_0x05c1:
            r18.reconstructFormattingElements();
            r2 = r1.insert(r2);
            r1.pushActiveFormattingElements(r2);
            goto L_0x0638;
        L_0x05cc:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartPClosers;
            r4 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r4 == 0) goto L_0x05e1;
        L_0x05d4:
            r3 = r1.inButtonScope(r5);
            if (r3 == 0) goto L_0x05dd;
        L_0x05da:
            r1.processEndTag(r5);
        L_0x05dd:
            r1.insert(r2);
            goto L_0x0638;
        L_0x05e1:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartToHead;
            r4 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r4 == 0) goto L_0x05f2;
        L_0x05e9:
            r2 = org.jsoup.parser.HtmlTreeBuilderState.InHead;
            r3 = r17;
            r1 = r1.process(r3, r2);
            return r1;
        L_0x05f2:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.Formatters;
            r4 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r4 == 0) goto L_0x0605;
        L_0x05fa:
            r18.reconstructFormattingElements();
            r2 = r1.insert(r2);
            r1.pushActiveFormattingElements(r2);
            goto L_0x0638;
        L_0x0605:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartApplets;
            r4 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r4 == 0) goto L_0x061a;
        L_0x060d:
            r18.reconstructFormattingElements();
            r1.insert(r2);
            r18.insertMarkerToFormattingElements();
            r1.framesetOk(r15);
            goto L_0x0638;
        L_0x061a:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartMedia;
            r4 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r4 == 0) goto L_0x0626;
        L_0x0622:
            r1.insertEmpty(r2);
            goto L_0x0638;
        L_0x0626:
            r4 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartDrop;
            r3 = org.jsoup.internal.StringUtil.inSorted(r3, r4);
            if (r3 == 0) goto L_0x0632;
        L_0x062e:
            r1.error(r0);
            return r15;
        L_0x0632:
            r18.reconstructFormattingElements();
            r1.insert(r2);
        L_0x0638:
            return r14;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.7.inBodyStartTag(org.jsoup.parser.Token, org.jsoup.parser.HtmlTreeBuilder):boolean");
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private boolean inBodyEndTag(org.jsoup.parser.Token r8, org.jsoup.parser.HtmlTreeBuilder r9) {
            /*
            r7 = this;
            r0 = r8.asEndTag();
            r1 = r0.normalName();
            r2 = r1.hashCode();
            r3 = 1;
            r4 = "br";
            r5 = "body";
            r6 = 0;
            switch(r2) {
                case 112: goto L_0x00ba;
                case 3152: goto L_0x00b1;
                case 3200: goto L_0x00a7;
                case 3216: goto L_0x009c;
                case 3453: goto L_0x0092;
                case 3029410: goto L_0x008a;
                case 3148996: goto L_0x0080;
                case 3213227: goto L_0x0076;
                case 3536714: goto L_0x006c;
                case 1869063452: goto L_0x0062;
                default: goto L_0x0015;
            };
        L_0x0015:
            switch(r2) {
                case 3273: goto L_0x0056;
                case 3274: goto L_0x004a;
                case 3275: goto L_0x003e;
                case 3276: goto L_0x0032;
                case 3277: goto L_0x0026;
                case 3278: goto L_0x001a;
                default: goto L_0x0018;
            };
        L_0x0018:
            goto L_0x00c4;
        L_0x001a:
            r2 = "h6";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x0022:
            r2 = 14;
            goto L_0x00c5;
        L_0x0026:
            r2 = "h5";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x002e:
            r2 = 13;
            goto L_0x00c5;
        L_0x0032:
            r2 = "h4";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x003a:
            r2 = 12;
            goto L_0x00c5;
        L_0x003e:
            r2 = "h3";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x0046:
            r2 = 11;
            goto L_0x00c5;
        L_0x004a:
            r2 = "h2";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x0052:
            r2 = 10;
            goto L_0x00c5;
        L_0x0056:
            r2 = "h1";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x005e:
            r2 = 9;
            goto L_0x00c5;
        L_0x0062:
            r2 = "sarcasm";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x006a:
            r2 = 0;
            goto L_0x00c5;
        L_0x006c:
            r2 = "span";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x0074:
            r2 = 1;
            goto L_0x00c5;
        L_0x0076:
            r2 = "html";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x007e:
            r2 = 4;
            goto L_0x00c5;
        L_0x0080:
            r2 = "form";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x0088:
            r2 = 5;
            goto L_0x00c5;
        L_0x008a:
            r2 = r1.equals(r5);
            if (r2 == 0) goto L_0x00c4;
        L_0x0090:
            r2 = 3;
            goto L_0x00c5;
        L_0x0092:
            r2 = "li";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x009a:
            r2 = 2;
            goto L_0x00c5;
        L_0x009c:
            r2 = "dt";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x00a4:
            r2 = 8;
            goto L_0x00c5;
        L_0x00a7:
            r2 = "dd";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x00af:
            r2 = 7;
            goto L_0x00c5;
        L_0x00b1:
            r2 = r1.equals(r4);
            if (r2 == 0) goto L_0x00c4;
        L_0x00b7:
            r2 = 15;
            goto L_0x00c5;
        L_0x00ba:
            r2 = "p";
            r2 = r1.equals(r2);
            if (r2 == 0) goto L_0x00c4;
        L_0x00c2:
            r2 = 6;
            goto L_0x00c5;
        L_0x00c4:
            r2 = -1;
        L_0x00c5:
            switch(r2) {
                case 0: goto L_0x01bc;
                case 1: goto L_0x01bc;
                case 2: goto L_0x019a;
                case 3: goto L_0x0189;
                case 4: goto L_0x017e;
                case 5: goto L_0x0150;
                case 6: goto L_0x0126;
                case 7: goto L_0x0103;
                case 8: goto L_0x0103;
                case 9: goto L_0x00dc;
                case 10: goto L_0x00dc;
                case 11: goto L_0x00dc;
                case 12: goto L_0x00dc;
                case 13: goto L_0x00dc;
                case 14: goto L_0x00dc;
                case 15: goto L_0x00d5;
                default: goto L_0x00c8;
            };
        L_0x00c8:
            r0 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyEndAdoptionFormatters;
            r0 = org.jsoup.internal.StringUtil.inSorted(r1, r0);
            if (r0 == 0) goto L_0x01c1;
        L_0x00d0:
            r8 = r7.inBodyEndTagAdoption(r8, r9);
            return r8;
        L_0x00d5:
            r9.error(r7);
            r9.processStartTag(r4);
            return r6;
        L_0x00dc:
            r8 = org.jsoup.parser.HtmlTreeBuilderState.Constants.Headings;
            r8 = r9.inScope(r8);
            if (r8 != 0) goto L_0x00e8;
        L_0x00e4:
            r9.error(r7);
            return r6;
        L_0x00e8:
            r9.generateImpliedEndTags(r1);
            r8 = r9.currentElement();
            r8 = r8.normalName();
            r8 = r8.equals(r1);
            if (r8 != 0) goto L_0x00fc;
        L_0x00f9:
            r9.error(r7);
        L_0x00fc:
            r8 = org.jsoup.parser.HtmlTreeBuilderState.Constants.Headings;
            r9.popStackToClose(r8);
            goto L_0x021f;
        L_0x0103:
            r8 = r9.inScope(r1);
            if (r8 != 0) goto L_0x010d;
        L_0x0109:
            r9.error(r7);
            return r6;
        L_0x010d:
            r9.generateImpliedEndTags(r1);
            r8 = r9.currentElement();
            r8 = r8.normalName();
            r8 = r8.equals(r1);
            if (r8 != 0) goto L_0x0121;
        L_0x011e:
            r9.error(r7);
        L_0x0121:
            r9.popStackToClose(r1);
            goto L_0x021f;
        L_0x0126:
            r8 = r9.inButtonScope(r1);
            if (r8 != 0) goto L_0x0137;
        L_0x012c:
            r9.error(r7);
            r9.processStartTag(r1);
            r8 = r9.process(r0);
            return r8;
        L_0x0137:
            r9.generateImpliedEndTags(r1);
            r8 = r9.currentElement();
            r8 = r8.normalName();
            r8 = r8.equals(r1);
            if (r8 != 0) goto L_0x014b;
        L_0x0148:
            r9.error(r7);
        L_0x014b:
            r9.popStackToClose(r1);
            goto L_0x021f;
        L_0x0150:
            r8 = r9.getFormElement();
            r0 = 0;
            r9.setFormElement(r0);
            if (r8 == 0) goto L_0x017a;
        L_0x015a:
            r0 = r9.inScope(r1);
            if (r0 != 0) goto L_0x0161;
        L_0x0160:
            goto L_0x017a;
        L_0x0161:
            r9.generateImpliedEndTags();
            r0 = r9.currentElement();
            r0 = r0.normalName();
            r0 = r0.equals(r1);
            if (r0 != 0) goto L_0x0175;
        L_0x0172:
            r9.error(r7);
        L_0x0175:
            r9.removeFromStack(r8);
            goto L_0x021f;
        L_0x017a:
            r9.error(r7);
            return r6;
        L_0x017e:
            r8 = r9.processEndTag(r5);
            if (r8 == 0) goto L_0x021f;
        L_0x0184:
            r8 = r9.process(r0);
            return r8;
        L_0x0189:
            r8 = r9.inScope(r5);
            if (r8 != 0) goto L_0x0193;
        L_0x018f:
            r9.error(r7);
            return r6;
        L_0x0193:
            r8 = org.jsoup.parser.HtmlTreeBuilderState.AfterBody;
            r9.transition(r8);
            goto L_0x021f;
        L_0x019a:
            r8 = r9.inListItemScope(r1);
            if (r8 != 0) goto L_0x01a4;
        L_0x01a0:
            r9.error(r7);
            return r6;
        L_0x01a4:
            r9.generateImpliedEndTags(r1);
            r8 = r9.currentElement();
            r8 = r8.normalName();
            r8 = r8.equals(r1);
            if (r8 != 0) goto L_0x01b8;
        L_0x01b5:
            r9.error(r7);
        L_0x01b8:
            r9.popStackToClose(r1);
            goto L_0x021f;
        L_0x01bc:
            r8 = r7.anyOtherEndTag(r8, r9);
            return r8;
        L_0x01c1:
            r0 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyEndClosers;
            r0 = org.jsoup.internal.StringUtil.inSorted(r1, r0);
            if (r0 == 0) goto L_0x01eb;
        L_0x01c9:
            r8 = r9.inScope(r1);
            if (r8 != 0) goto L_0x01d3;
        L_0x01cf:
            r9.error(r7);
            return r6;
        L_0x01d3:
            r9.generateImpliedEndTags();
            r8 = r9.currentElement();
            r8 = r8.normalName();
            r8 = r8.equals(r1);
            if (r8 != 0) goto L_0x01e7;
        L_0x01e4:
            r9.error(r7);
        L_0x01e7:
            r9.popStackToClose(r1);
            goto L_0x021f;
        L_0x01eb:
            r0 = org.jsoup.parser.HtmlTreeBuilderState.Constants.InBodyStartApplets;
            r0 = org.jsoup.internal.StringUtil.inSorted(r1, r0);
            if (r0 == 0) goto L_0x0220;
        L_0x01f3:
            r8 = "name";
            r8 = r9.inScope(r8);
            if (r8 != 0) goto L_0x021f;
        L_0x01fb:
            r8 = r9.inScope(r1);
            if (r8 != 0) goto L_0x0205;
        L_0x0201:
            r9.error(r7);
            return r6;
        L_0x0205:
            r9.generateImpliedEndTags();
            r8 = r9.currentElement();
            r8 = r8.normalName();
            r8 = r8.equals(r1);
            if (r8 != 0) goto L_0x0219;
        L_0x0216:
            r9.error(r7);
        L_0x0219:
            r9.popStackToClose(r1);
            r9.clearFormattingElementsToLastMarker();
        L_0x021f:
            return r3;
        L_0x0220:
            r8 = r7.anyOtherEndTag(r8, r9);
            return r8;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.7.inBodyEndTag(org.jsoup.parser.Token, org.jsoup.parser.HtmlTreeBuilder):boolean");
        }

        boolean anyOtherEndTag(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String str = token.asEndTag().normalName;
            ArrayList stack = htmlTreeBuilder.getStack();
            int size = stack.size() - 1;
            while (size >= 0) {
                Element element = (Element) stack.get(size);
                if (element.normalName().equals(str)) {
                    htmlTreeBuilder.generateImpliedEndTags(str);
                    if (!str.equals(htmlTreeBuilder.currentElement().normalName())) {
                        htmlTreeBuilder.error(this);
                    }
                    htmlTreeBuilder.popStackToClose(str);
                    return true;
                } else if (htmlTreeBuilder.isSpecial(element)) {
                    htmlTreeBuilder.error(this);
                    return null;
                } else {
                    size--;
                }
            }
            return true;
        }

        private boolean inBodyEndTagAdoption(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String normalName = token.asEndTag().normalName();
            ArrayList stack = htmlTreeBuilder.getStack();
            int i = 0;
            while (i < 8) {
                Element activeFormattingElement = htmlTreeBuilder.getActiveFormattingElement(normalName);
                if (activeFormattingElement == null) {
                    return anyOtherEndTag(token, htmlTreeBuilder);
                }
                if (!htmlTreeBuilder.onStack(activeFormattingElement)) {
                    htmlTreeBuilder.error(this);
                    htmlTreeBuilder.removeFromActiveFormattingElements(activeFormattingElement);
                    return true;
                } else if (htmlTreeBuilder.inScope(activeFormattingElement.normalName())) {
                    if (htmlTreeBuilder.currentElement() != activeFormattingElement) {
                        htmlTreeBuilder.error(this);
                    }
                    int size = stack.size();
                    Node node = null;
                    Element element = null;
                    int i2 = 0;
                    Object obj = null;
                    while (i2 < size && i2 < 64) {
                        Node node2 = (Element) stack.get(i2);
                        if (node2 != activeFormattingElement) {
                            if (obj != null && htmlTreeBuilder.isSpecial(node2)) {
                                node = node2;
                                break;
                            }
                        }
                        element = (Element) stack.get(i2 - 1);
                        obj = 1;
                        i2++;
                    }
                    if (node == null) {
                        htmlTreeBuilder.popStackToClose(activeFormattingElement.normalName());
                        htmlTreeBuilder.removeFromActiveFormattingElements(activeFormattingElement);
                        return true;
                    }
                    Element element2 = node;
                    Node node3 = element2;
                    for (int i3 = 0; i3 < 3; i3++) {
                        if (htmlTreeBuilder.onStack(element2)) {
                            element2 = htmlTreeBuilder.aboveOnStack(element2);
                        }
                        if (!htmlTreeBuilder.isInActiveFormattingElements(element2)) {
                            htmlTreeBuilder.removeFromStack(element2);
                        } else if (element2 == activeFormattingElement) {
                            break;
                        } else {
                            Element element3 = new Element(Tag.valueOf(element2.nodeName(), ParseSettings.preserveCase), htmlTreeBuilder.getBaseUri());
                            htmlTreeBuilder.replaceActiveFormattingElement(element2, element3);
                            htmlTreeBuilder.replaceOnStack(element2, element3);
                            if (node3.parent() != null) {
                                node3.remove();
                            }
                            element3.appendChild(node3);
                            element2 = element3;
                            node3 = element2;
                        }
                    }
                    if (StringUtil.inSorted(element.normalName(), Constants.InBodyEndTableFosters)) {
                        if (node3.parent() != null) {
                            node3.remove();
                        }
                        htmlTreeBuilder.insertInFosterParent(node3);
                    } else {
                        if (node3.parent() != null) {
                            node3.remove();
                        }
                        element.appendChild(node3);
                    }
                    Node element4 = new Element(activeFormattingElement.tag(), htmlTreeBuilder.getBaseUri());
                    element4.attributes().addAll(activeFormattingElement.attributes());
                    for (Node appendChild : (Node[]) node.childNodes().toArray(new Node[0])) {
                        element4.appendChild(appendChild);
                    }
                    node.appendChild(element4);
                    htmlTreeBuilder.removeFromActiveFormattingElements(activeFormattingElement);
                    htmlTreeBuilder.removeFromStack(activeFormattingElement);
                    htmlTreeBuilder.insertOnStackAfter(node, element4);
                    i++;
                } else {
                    htmlTreeBuilder.error(this);
                    return false;
                }
            }
            return true;
        }
    },
    Text {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isCharacter()) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isEOF()) {
                htmlTreeBuilder.error(this);
                htmlTreeBuilder.pop();
                htmlTreeBuilder.transition(htmlTreeBuilder.originalState());
                return htmlTreeBuilder.process(token);
            } else if (token.isEndTag() != null) {
                htmlTreeBuilder.pop();
                htmlTreeBuilder.transition(htmlTreeBuilder.originalState());
            }
            return true;
        }
    },
    InTable {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isCharacter()) {
                htmlTreeBuilder.newPendingTableCharacters();
                htmlTreeBuilder.markInsertionMode();
                htmlTreeBuilder.transition(HtmlTreeBuilderState.InTableText);
                return htmlTreeBuilder.process(token);
            } else if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
                return true;
            } else if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
                return false;
            } else {
                String str = "table";
                if (token.isStartTag()) {
                    StartTag asStartTag = token.asStartTag();
                    String normalName = asStartTag.normalName();
                    if (normalName.equals("caption")) {
                        htmlTreeBuilder.clearStackToTableContext();
                        htmlTreeBuilder.insertMarkerToFormattingElements();
                        htmlTreeBuilder.insert(asStartTag);
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.InCaption);
                    } else {
                        String str2 = "colgroup";
                        if (normalName.equals(str2)) {
                            htmlTreeBuilder.clearStackToTableContext();
                            htmlTreeBuilder.insert(asStartTag);
                            htmlTreeBuilder.transition(HtmlTreeBuilderState.InColumnGroup);
                        } else if (normalName.equals("col")) {
                            htmlTreeBuilder.processStartTag(str2);
                            return htmlTreeBuilder.process(token);
                        } else if (StringUtil.inSorted(normalName, Constants.InTableToBody)) {
                            htmlTreeBuilder.clearStackToTableContext();
                            htmlTreeBuilder.insert(asStartTag);
                            htmlTreeBuilder.transition(HtmlTreeBuilderState.InTableBody);
                        } else if (StringUtil.inSorted(normalName, Constants.InTableAddBody)) {
                            htmlTreeBuilder.processStartTag("tbody");
                            return htmlTreeBuilder.process(token);
                        } else if (normalName.equals(str)) {
                            htmlTreeBuilder.error(this);
                            if (htmlTreeBuilder.processEndTag(str)) {
                                return htmlTreeBuilder.process(token);
                            }
                        } else if (StringUtil.inSorted(normalName, Constants.InTableToHead)) {
                            return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InHead);
                        } else {
                            if (normalName.equals("input")) {
                                if (!asStartTag.attributes.get("type").equalsIgnoreCase("hidden")) {
                                    return anythingElse(token, htmlTreeBuilder);
                                }
                                htmlTreeBuilder.insertEmpty(asStartTag);
                            } else if (!normalName.equals(c.c)) {
                                return anythingElse(token, htmlTreeBuilder);
                            } else {
                                htmlTreeBuilder.error(this);
                                if (htmlTreeBuilder.getFormElement() != null) {
                                    return false;
                                }
                                htmlTreeBuilder.insertForm(asStartTag, false);
                            }
                        }
                    }
                    return true;
                } else if (token.isEndTag()) {
                    String normalName2 = token.asEndTag().normalName();
                    if (normalName2.equals(str)) {
                        if (htmlTreeBuilder.inTableScope(normalName2) == null) {
                            htmlTreeBuilder.error(this);
                            return false;
                        }
                        htmlTreeBuilder.popStackToClose(str);
                        htmlTreeBuilder.resetInsertionMode();
                        return true;
                    } else if (!StringUtil.inSorted(normalName2, Constants.InTableEndErr)) {
                        return anythingElse(token, htmlTreeBuilder);
                    } else {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                } else if (!token.isEOF()) {
                    return anythingElse(token, htmlTreeBuilder);
                } else {
                    if (htmlTreeBuilder.currentElement().normalName().equals(PayResultp.HTML) != null) {
                        htmlTreeBuilder.error(this);
                    }
                    return true;
                }
            }
        }

        boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.error(this);
            if (!StringUtil.inSorted(htmlTreeBuilder.currentElement().normalName(), Constants.InTableFoster)) {
                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
            }
            htmlTreeBuilder.setFosterInserts(true);
            token = htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
            htmlTreeBuilder.setFosterInserts(false);
            return token;
        }
    },
    InTableText {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.type == TokenType.Character) {
                token = token.asCharacter();
                if (token.getData().equals(HtmlTreeBuilderState.nullString)) {
                    htmlTreeBuilder.error(this);
                    return false;
                }
                htmlTreeBuilder.getPendingTableCharacters().add(token.getData());
                return true;
            }
            if (htmlTreeBuilder.getPendingTableCharacters().size() > 0) {
                for (String str : htmlTreeBuilder.getPendingTableCharacters()) {
                    if (HtmlTreeBuilderState.isWhitespace(str)) {
                        htmlTreeBuilder.insert(new Character().data(str));
                    } else {
                        htmlTreeBuilder.error(this);
                        if (StringUtil.inSorted(htmlTreeBuilder.currentElement().normalName(), Constants.InTableFoster)) {
                            htmlTreeBuilder.setFosterInserts(true);
                            htmlTreeBuilder.process(new Character().data(str), HtmlTreeBuilderState.InBody);
                            htmlTreeBuilder.setFosterInserts(false);
                        } else {
                            htmlTreeBuilder.process(new Character().data(str), HtmlTreeBuilderState.InBody);
                        }
                    }
                }
                htmlTreeBuilder.newPendingTableCharacters();
            }
            htmlTreeBuilder.transition(htmlTreeBuilder.originalState());
            return htmlTreeBuilder.process(token);
        }
    },
    InCaption {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String str = "caption";
            if (token.isEndTag() && token.asEndTag().normalName().equals(str)) {
                if (htmlTreeBuilder.inTableScope(token.asEndTag().normalName()) == null) {
                    htmlTreeBuilder.error(this);
                    return false;
                }
                htmlTreeBuilder.generateImpliedEndTags();
                if (htmlTreeBuilder.currentElement().normalName().equals(str) == null) {
                    htmlTreeBuilder.error(this);
                }
                htmlTreeBuilder.popStackToClose(str);
                htmlTreeBuilder.clearFormattingElementsToLastMarker();
                htmlTreeBuilder.transition(HtmlTreeBuilderState.InTable);
            } else if ((token.isStartTag() && StringUtil.inSorted(token.asStartTag().normalName(), Constants.InCellCol)) || (token.isEndTag() && token.asEndTag().normalName().equals("table"))) {
                htmlTreeBuilder.error(this);
                if (htmlTreeBuilder.processEndTag(str)) {
                    return htmlTreeBuilder.process(token);
                }
            } else if (!token.isEndTag() || !StringUtil.inSorted(token.asEndTag().normalName(), Constants.InCaptionIgnore)) {
                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
            } else {
                htmlTreeBuilder.error(this);
                return false;
            }
            return true;
        }
    },
    InColumnGroup {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
                return true;
            }
            int i = AnonymousClass24.$SwitchMap$org$jsoup$parser$Token$TokenType[token.type.ordinal()];
            if (i == 1) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (i != 2) {
                boolean z = false;
                String str = PayResultp.HTML;
                if (i == 3) {
                    Tag asStartTag = token.asStartTag();
                    String normalName = asStartTag.normalName();
                    int hashCode = normalName.hashCode();
                    if (hashCode != 98688) {
                        if (hashCode == 3213227) {
                            if (normalName.equals(str)) {
                                if (z) {
                                    return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
                                }
                                if (z) {
                                    return anythingElse(token, htmlTreeBuilder);
                                }
                                htmlTreeBuilder.insertEmpty(asStartTag);
                            }
                        }
                    } else if (normalName.equals("col")) {
                        z = true;
                        if (z) {
                            return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
                        }
                        if (z) {
                            return anythingElse(token, htmlTreeBuilder);
                        }
                        htmlTreeBuilder.insertEmpty(asStartTag);
                    }
                    z = true;
                    if (z) {
                        return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
                    }
                    if (z) {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.insertEmpty(asStartTag);
                } else if (i != 4) {
                    if (i != 6) {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                    if (htmlTreeBuilder.currentElement().normalName().equals(str)) {
                        return true;
                    }
                    return anythingElse(token, htmlTreeBuilder);
                } else if (!token.asEndTag().normalName.equals("colgroup")) {
                    return anythingElse(token, htmlTreeBuilder);
                } else {
                    if (htmlTreeBuilder.currentElement().normalName().equals(str) != null) {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                    htmlTreeBuilder.pop();
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InTable);
                }
            } else {
                htmlTreeBuilder.error(this);
            }
            return true;
        }

        private boolean anythingElse(Token token, TreeBuilder treeBuilder) {
            return treeBuilder.processEndTag("colgroup") ? treeBuilder.process(token) : true;
        }
    },
    InTableBody {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            int i = AnonymousClass24.$SwitchMap$org$jsoup$parser$Token$TokenType[token.type.ordinal()];
            if (i == 3) {
                StartTag asStartTag = token.asStartTag();
                String normalName = asStartTag.normalName();
                if (normalName.equals("template")) {
                    htmlTreeBuilder.insert(asStartTag);
                } else {
                    String str = "tr";
                    if (normalName.equals(str)) {
                        htmlTreeBuilder.clearStackToTableBodyContext();
                        htmlTreeBuilder.insert(asStartTag);
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.InRow);
                    } else if (StringUtil.inSorted(normalName, Constants.InCellNames)) {
                        htmlTreeBuilder.error(this);
                        htmlTreeBuilder.processStartTag(str);
                        return htmlTreeBuilder.process(asStartTag);
                    } else if (StringUtil.inSorted(normalName, Constants.InTableBodyExit)) {
                        return exitTableBody(token, htmlTreeBuilder);
                    } else {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                }
            } else if (i != 4) {
                return anythingElse(token, htmlTreeBuilder);
            } else {
                String normalName2 = token.asEndTag().normalName();
                if (StringUtil.inSorted(normalName2, Constants.InTableEndIgnore)) {
                    if (htmlTreeBuilder.inTableScope(normalName2) == null) {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                    htmlTreeBuilder.clearStackToTableBodyContext();
                    htmlTreeBuilder.pop();
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InTable);
                } else if (normalName2.equals("table")) {
                    return exitTableBody(token, htmlTreeBuilder);
                } else {
                    if (!StringUtil.inSorted(normalName2, Constants.InTableBodyEndIgnore)) {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                    htmlTreeBuilder.error(this);
                    return false;
                }
            }
            return true;
        }

        private boolean exitTableBody(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (htmlTreeBuilder.inTableScope("tbody") || htmlTreeBuilder.inTableScope("thead") || htmlTreeBuilder.inScope("tfoot")) {
                htmlTreeBuilder.clearStackToTableBodyContext();
                htmlTreeBuilder.processEndTag(htmlTreeBuilder.currentElement().normalName());
                return htmlTreeBuilder.process(token);
            }
            htmlTreeBuilder.error(this);
            return null;
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InTable);
        }
    },
    InRow {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String normalName;
            if (token.isStartTag()) {
                StartTag asStartTag = token.asStartTag();
                normalName = asStartTag.normalName();
                if (normalName.equals("template")) {
                    htmlTreeBuilder.insert(asStartTag);
                } else if (StringUtil.inSorted(normalName, Constants.InCellNames)) {
                    htmlTreeBuilder.clearStackToTableRowContext();
                    htmlTreeBuilder.insert(asStartTag);
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InCell);
                    htmlTreeBuilder.insertMarkerToFormattingElements();
                } else if (StringUtil.inSorted(normalName, Constants.InRowMissing)) {
                    return handleMissingTr(token, htmlTreeBuilder);
                } else {
                    return anythingElse(token, htmlTreeBuilder);
                }
            } else if (!token.isEndTag()) {
                return anythingElse(token, htmlTreeBuilder);
            } else {
                String normalName2 = token.asEndTag().normalName();
                normalName = "tr";
                if (normalName2.equals(normalName)) {
                    if (htmlTreeBuilder.inTableScope(normalName2) == null) {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                    htmlTreeBuilder.clearStackToTableRowContext();
                    htmlTreeBuilder.pop();
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InTableBody);
                } else if (normalName2.equals("table")) {
                    return handleMissingTr(token, htmlTreeBuilder);
                } else {
                    if (StringUtil.inSorted(normalName2, Constants.InTableToBody)) {
                        if (htmlTreeBuilder.inTableScope(normalName2)) {
                            htmlTreeBuilder.processEndTag(normalName);
                            return htmlTreeBuilder.process(token);
                        }
                        htmlTreeBuilder.error(this);
                        return false;
                    } else if (!StringUtil.inSorted(normalName2, Constants.InRowIgnore)) {
                        return anythingElse(token, htmlTreeBuilder);
                    } else {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InTable);
        }

        private boolean handleMissingTr(Token token, TreeBuilder treeBuilder) {
            return treeBuilder.processEndTag("tr") ? treeBuilder.process(token) : null;
        }
    },
    InCell {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isEndTag()) {
                String normalName = token.asEndTag().normalName();
                if (StringUtil.inSorted(normalName, Constants.InCellNames)) {
                    if (htmlTreeBuilder.inTableScope(normalName) == null) {
                        htmlTreeBuilder.error(this);
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.InRow);
                        return false;
                    }
                    htmlTreeBuilder.generateImpliedEndTags();
                    if (htmlTreeBuilder.currentElement().normalName().equals(normalName) == null) {
                        htmlTreeBuilder.error(this);
                    }
                    htmlTreeBuilder.popStackToClose(normalName);
                    htmlTreeBuilder.clearFormattingElementsToLastMarker();
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InRow);
                    return true;
                } else if (StringUtil.inSorted(normalName, Constants.InCellBody)) {
                    htmlTreeBuilder.error(this);
                    return false;
                } else if (!StringUtil.inSorted(normalName, Constants.InCellTable)) {
                    return anythingElse(token, htmlTreeBuilder);
                } else {
                    if (htmlTreeBuilder.inTableScope(normalName)) {
                        closeCell(htmlTreeBuilder);
                        return htmlTreeBuilder.process(token);
                    }
                    htmlTreeBuilder.error(this);
                    return false;
                }
            } else if (!token.isStartTag() || !StringUtil.inSorted(token.asStartTag().normalName(), Constants.InCellCol)) {
                return anythingElse(token, htmlTreeBuilder);
            } else {
                if (htmlTreeBuilder.inTableScope("td") || htmlTreeBuilder.inTableScope("th")) {
                    closeCell(htmlTreeBuilder);
                    return htmlTreeBuilder.process(token);
                }
                htmlTreeBuilder.error(this);
                return false;
            }
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
        }

        private void closeCell(HtmlTreeBuilder htmlTreeBuilder) {
            String str = "td";
            if (htmlTreeBuilder.inTableScope(str)) {
                htmlTreeBuilder.processEndTag(str);
            } else {
                htmlTreeBuilder.processEndTag("th");
            }
        }
    },
    InSelect {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            int i = AnonymousClass24.$SwitchMap$org$jsoup$parser$Token$TokenType[token.type.ordinal()];
            String str = PayResultp.HTML;
            String str2 = "select";
            String str3 = "optgroup";
            String str4 = "option";
            switch (i) {
                case 1:
                    htmlTreeBuilder.insert(token.asComment());
                    break;
                case 2:
                    htmlTreeBuilder.error(this);
                    return false;
                case 3:
                    StartTag asStartTag = token.asStartTag();
                    String normalName = asStartTag.normalName();
                    if (normalName.equals(str)) {
                        return htmlTreeBuilder.process(asStartTag, HtmlTreeBuilderState.InBody);
                    }
                    if (normalName.equals(str4)) {
                        if (htmlTreeBuilder.currentElement().normalName().equals(str4) != null) {
                            htmlTreeBuilder.processEndTag(str4);
                        }
                        htmlTreeBuilder.insert(asStartTag);
                        break;
                    } else if (normalName.equals(str3)) {
                        if (htmlTreeBuilder.currentElement().normalName().equals(str4) != null) {
                            htmlTreeBuilder.processEndTag(str4);
                        }
                        if (htmlTreeBuilder.currentElement().normalName().equals(str3) != null) {
                            htmlTreeBuilder.processEndTag(str3);
                        }
                        htmlTreeBuilder.insert(asStartTag);
                        break;
                    } else if (normalName.equals(str2)) {
                        htmlTreeBuilder.error(this);
                        return htmlTreeBuilder.processEndTag(str2);
                    } else if (StringUtil.inSorted(normalName, Constants.InSelectEnd)) {
                        htmlTreeBuilder.error(this);
                        if (htmlTreeBuilder.inSelectScope(str2) == null) {
                            return false;
                        }
                        htmlTreeBuilder.processEndTag(str2);
                        return htmlTreeBuilder.process(asStartTag);
                    } else if (normalName.equals("script")) {
                        return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InHead);
                    } else {
                        return anythingElse(token, htmlTreeBuilder);
                    }
                case 4:
                    String normalName2 = token.asEndTag().normalName();
                    int i2 = -1;
                    int hashCode = normalName2.hashCode();
                    if (hashCode != -1010136971) {
                        if (hashCode != -906021636) {
                            if (hashCode == -80773204) {
                                if (normalName2.equals(str3)) {
                                    i2 = 0;
                                }
                            }
                        } else if (normalName2.equals(str2)) {
                            i2 = 2;
                        }
                    } else if (normalName2.equals(str4)) {
                        i2 = 1;
                    }
                    if (i2 != 0) {
                        if (i2 == 1) {
                            if (htmlTreeBuilder.currentElement().normalName().equals(str4) == null) {
                                htmlTreeBuilder.error(this);
                                break;
                            }
                            htmlTreeBuilder.pop();
                            break;
                        } else if (i2 == 2) {
                            if (htmlTreeBuilder.inSelectScope(normalName2) != null) {
                                htmlTreeBuilder.popStackToClose(normalName2);
                                htmlTreeBuilder.resetInsertionMode();
                                break;
                            }
                            htmlTreeBuilder.error(this);
                            return false;
                        } else {
                            return anythingElse(token, htmlTreeBuilder);
                        }
                    }
                    if (!(htmlTreeBuilder.currentElement().normalName().equals(str4) == null || htmlTreeBuilder.aboveOnStack(htmlTreeBuilder.currentElement()) == null || htmlTreeBuilder.aboveOnStack(htmlTreeBuilder.currentElement()).normalName().equals(str3) == null)) {
                        htmlTreeBuilder.processEndTag(str4);
                    }
                    if (htmlTreeBuilder.currentElement().normalName().equals(str3) == null) {
                        htmlTreeBuilder.error(this);
                        break;
                    }
                    htmlTreeBuilder.pop();
                    break;
                case 5:
                    Character asCharacter = token.asCharacter();
                    if (!asCharacter.getData().equals(HtmlTreeBuilderState.nullString)) {
                        htmlTreeBuilder.insert(asCharacter);
                        break;
                    }
                    htmlTreeBuilder.error(this);
                    return false;
                case 6:
                    if (htmlTreeBuilder.currentElement().normalName().equals(str) == null) {
                        htmlTreeBuilder.error(this);
                        break;
                    }
                    break;
                default:
                    return anythingElse(token, htmlTreeBuilder);
            }
            return true;
        }

        private boolean anythingElse(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            htmlTreeBuilder.error(this);
            return null;
        }
    },
    InSelectInTable {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            String str = "select";
            if (token.isStartTag() && StringUtil.inSorted(token.asStartTag().normalName(), Constants.InSelecTableEnd)) {
                htmlTreeBuilder.error(this);
                htmlTreeBuilder.processEndTag(str);
                return htmlTreeBuilder.process(token);
            } else if (!token.isEndTag() || !StringUtil.inSorted(token.asEndTag().normalName(), Constants.InSelecTableEnd)) {
                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InSelect);
            } else {
                htmlTreeBuilder.error(this);
                if (!htmlTreeBuilder.inTableScope(token.asEndTag().normalName())) {
                    return null;
                }
                htmlTreeBuilder.processEndTag(str);
                return htmlTreeBuilder.process(token);
            }
        }
    },
    AfterBody {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
                return false;
            } else {
                boolean isStartTag = token.isStartTag();
                String str = PayResultp.HTML;
                if (isStartTag && token.asStartTag().normalName().equals(str)) {
                    return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
                }
                if (token.isEndTag() && token.asEndTag().normalName().equals(str)) {
                    if (htmlTreeBuilder.isFragmentParsing() != null) {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.AfterAfterBody);
                } else if (!token.isEOF()) {
                    htmlTreeBuilder.error(this);
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.InBody);
                    return htmlTreeBuilder.process(token);
                }
            }
            return true;
        }
    },
    InFrameset {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
                return false;
            } else {
                boolean isStartTag = token.isStartTag();
                String str = PayResultp.HTML;
                String str2 = "frameset";
                if (isStartTag) {
                    StartTag asStartTag = token.asStartTag();
                    String normalName = asStartTag.normalName();
                    int i = -1;
                    switch (normalName.hashCode()) {
                        case -1644953643:
                            if (normalName.equals(str2)) {
                                i = 1;
                                break;
                            }
                            break;
                        case 3213227:
                            if (normalName.equals(str)) {
                                i = 0;
                                break;
                            }
                            break;
                        case 97692013:
                            if (normalName.equals("frame")) {
                                i = 2;
                                break;
                            }
                            break;
                        case 1192721831:
                            if (normalName.equals("noframes")) {
                                i = 3;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (i == 0) {
                        return htmlTreeBuilder.process(asStartTag, HtmlTreeBuilderState.InBody);
                    }
                    if (i == 1) {
                        htmlTreeBuilder.insert(asStartTag);
                    } else if (i == 2) {
                        htmlTreeBuilder.insertEmpty(asStartTag);
                    } else if (i == 3) {
                        return htmlTreeBuilder.process(asStartTag, HtmlTreeBuilderState.InHead);
                    } else {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                } else if (token.isEndTag() && token.asEndTag().normalName().equals(str2)) {
                    if (htmlTreeBuilder.currentElement().normalName().equals(str) != null) {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                    htmlTreeBuilder.pop();
                    if (htmlTreeBuilder.isFragmentParsing() == null && htmlTreeBuilder.currentElement().normalName().equals(str2) == null) {
                        htmlTreeBuilder.transition(HtmlTreeBuilderState.AfterFrameset);
                    }
                } else if (token.isEOF() == null) {
                    htmlTreeBuilder.error(this);
                    return false;
                } else if (htmlTreeBuilder.currentElement().normalName().equals(str) == null) {
                    htmlTreeBuilder.error(this);
                }
            }
            return true;
        }
    },
    AfterFrameset {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (HtmlTreeBuilderState.isWhitespace(token)) {
                htmlTreeBuilder.insert(token.asCharacter());
            } else if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else if (token.isDoctype()) {
                htmlTreeBuilder.error(this);
                return false;
            } else {
                boolean isStartTag = token.isStartTag();
                String str = PayResultp.HTML;
                if (isStartTag && token.asStartTag().normalName().equals(str)) {
                    return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
                }
                if (token.isEndTag() && token.asEndTag().normalName().equals(str)) {
                    htmlTreeBuilder.transition(HtmlTreeBuilderState.AfterAfterFrameset);
                } else if (token.isStartTag() && token.asStartTag().normalName().equals("noframes")) {
                    return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InHead);
                } else {
                    if (token.isEOF() == null) {
                        htmlTreeBuilder.error(this);
                        return false;
                    }
                }
            }
            return true;
        }
    },
    AfterAfterBody {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else {
                if (!token.isDoctype()) {
                    boolean isStartTag = token.isStartTag();
                    String str = PayResultp.HTML;
                    if (!isStartTag || !token.asStartTag().normalName().equals(str)) {
                        if (HtmlTreeBuilderState.isWhitespace(token)) {
                            Element popStackToClose = htmlTreeBuilder.popStackToClose(str);
                            htmlTreeBuilder.insert(token.asCharacter());
                            htmlTreeBuilder.stack.add(popStackToClose);
                            htmlTreeBuilder.stack.add(popStackToClose.selectFirst(TtmlNode.TAG_BODY));
                        } else if (!token.isEOF()) {
                            htmlTreeBuilder.error(this);
                            htmlTreeBuilder.transition(HtmlTreeBuilderState.InBody);
                            return htmlTreeBuilder.process(token);
                        }
                    }
                }
                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
            }
            return true;
        }
    },
    AfterAfterFrameset {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            if (token.isComment()) {
                htmlTreeBuilder.insert(token.asComment());
            } else {
                if (!(token.isDoctype() || HtmlTreeBuilderState.isWhitespace(token))) {
                    if (!token.isStartTag() || !token.asStartTag().normalName().equals(PayResultp.HTML)) {
                        if (!token.isEOF()) {
                            if (token.isStartTag() && token.asStartTag().normalName().equals("noframes")) {
                                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InHead);
                            }
                            htmlTreeBuilder.error(this);
                            return null;
                        }
                    }
                }
                return htmlTreeBuilder.process(token, HtmlTreeBuilderState.InBody);
            }
            return true;
        }
    },
    ForeignContent {
        boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder) {
            return true;
        }
    };
    
    private static final String nullString = null;

    /* renamed from: org.jsoup.parser.HtmlTreeBuilderState$24 */
    static /* synthetic */ class AnonymousClass24 {
        static final /* synthetic */ int[] $SwitchMap$org$jsoup$parser$Token$TokenType = null;

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.jsoup.parser.Token.TokenType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$jsoup$parser$Token$TokenType = r0;
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.jsoup.parser.Token.TokenType.Comment;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.jsoup.parser.Token.TokenType.Doctype;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.jsoup.parser.Token.TokenType.StartTag;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = org.jsoup.parser.Token.TokenType.EndTag;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = org.jsoup.parser.Token.TokenType.Character;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = org.jsoup.parser.Token.TokenType.EOF;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.24.<clinit>():void");
        }
    }

    static final class Constants {
        static final String[] AfterHeadBody = null;
        static final String[] BeforeHtmlToHead = null;
        static final String[] DdDt = null;
        static final String[] Formatters = null;
        static final String[] Headings = null;
        static final String[] InBodyEndAdoptionFormatters = null;
        static final String[] InBodyEndClosers = null;
        static final String[] InBodyEndTableFosters = null;
        static final String[] InBodyStartApplets = null;
        static final String[] InBodyStartDrop = null;
        static final String[] InBodyStartEmptyFormatters = null;
        static final String[] InBodyStartInputAttribs = null;
        static final String[] InBodyStartLiBreakers = null;
        static final String[] InBodyStartMedia = null;
        static final String[] InBodyStartPClosers = null;
        static final String[] InBodyStartToHead = null;
        static final String[] InCaptionIgnore = null;
        static final String[] InCellBody = null;
        static final String[] InCellCol = null;
        static final String[] InCellNames = null;
        static final String[] InCellTable = null;
        static final String[] InHeadEmpty = null;
        static final String[] InHeadEnd = null;
        static final String[] InHeadNoScriptHead = null;
        static final String[] InHeadNoscriptIgnore = null;
        static final String[] InHeadRaw = null;
        static final String[] InRowIgnore = null;
        static final String[] InRowMissing = null;
        static final String[] InSelecTableEnd = null;
        static final String[] InSelectEnd = null;
        static final String[] InTableAddBody = null;
        static final String[] InTableBodyEndIgnore = null;
        static final String[] InTableBodyExit = null;
        static final String[] InTableEndErr = null;
        static final String[] InTableEndIgnore = null;
        static final String[] InTableFoster = null;
        static final String[] InTableToBody = null;
        static final String[] InTableToHead = null;

        Constants() {
        }

        static {
            InHeadEmpty = new String[]{"base", "basefont", "bgsound", "command", "link"};
            String str = TtmlNode.TAG_STYLE;
            InHeadRaw = new String[]{"noframes", str};
            String str2 = TtmlNode.TAG_BR;
            String str3 = PayResultp.HTML;
            String str4 = TtmlNode.TAG_BODY;
            InHeadEnd = new String[]{str4, str2, str3};
            AfterHeadBody = new String[]{str4, str3};
            String str5 = TtmlNode.TAG_HEAD;
            BeforeHtmlToHead = new String[]{str4, str2, str5, str3};
            InHeadNoScriptHead = new String[]{"basefont", "bgsound", "link", MetaBox.TYPE, "noframes", TtmlNode.TAG_STYLE};
            InBodyStartToHead = new String[]{"base", "basefont", "bgsound", "command", "link", MetaBox.TYPE, "noframes", "script", TtmlNode.TAG_STYLE, "title"};
            InBodyStartPClosers = new String[]{PHONE.ADDRESS, "article", "aside", "blockquote", TtmlNode.CENTER, ErrorBundle.DETAIL_ENTRY, "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "hgroup", "menu", "nav", "ol", "p", "section", ErrorBundle.SUMMARY_ENTRY, "ul"};
            Headings = new String[]{"h1", "h2", "h3", "h4", "h5", "h6"};
            InBodyStartLiBreakers = new String[]{PHONE.ADDRESS, TtmlNode.TAG_DIV, "p"};
            DdDt = new String[]{"dd", "dt"};
            Formatters = new String[]{"b", "big", "code", "em", "font", "i", "s", "small", "strike", "strong", TtmlNode.TAG_TT, "u"};
            InBodyStartApplets = new String[]{"applet", "marquee", "object"};
            InBodyStartEmptyFormatters = new String[]{"area", TtmlNode.TAG_BR, "embed", "img", "keygen", "wbr"};
            InBodyStartMedia = new String[]{"param", LogConstants.ENTER_SOURCE, "track"};
            InBodyStartInputAttribs = new String[]{"action", "name", "prompt"};
            InBodyStartDrop = new String[]{"caption", "col", "colgroup", "frame", TtmlNode.TAG_HEAD, "tbody", "td", "tfoot", "th", "thead", "tr"};
            InBodyEndClosers = new String[]{PHONE.ADDRESS, "article", "aside", "blockquote", "button", TtmlNode.CENTER, ErrorBundle.DETAIL_ENTRY, "dir", TtmlNode.TAG_DIV, "dl", "fieldset", "figcaption", "figure", "footer", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "hgroup", "listing", "menu", "nav", "ol", "pre", "section", ErrorBundle.SUMMARY_ENTRY, "ul"};
            InBodyEndAdoptionFormatters = new String[]{"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", TtmlNode.TAG_TT, "u"};
            str2 = "table";
            String str6 = "tr";
            String str7 = "thead";
            String str8 = "tfoot";
            String str9 = "tbody";
            InBodyEndTableFosters = new String[]{str2, str9, str8, str7, str6};
            InTableToBody = new String[]{str9, str8, str7};
            String str10 = "th";
            String str11 = "td";
            InTableAddBody = new String[]{str11, str10, str6};
            InTableToHead = new String[]{"script", str};
            InCellNames = new String[]{str11, str10};
            InCellBody = new String[]{str4, "caption", "col", "colgroup", str3};
            InCellTable = new String[]{str2, str9, str8, str7, str6};
            InCellCol = new String[]{"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
            InTableEndErr = new String[]{TtmlNode.TAG_BODY, "caption", "col", "colgroup", PayResultp.HTML, "tbody", "td", "tfoot", "th", "thead", "tr"};
            InTableFoster = new String[]{str2, str9, str8, str7, str6};
            InTableBodyExit = new String[]{"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
            InTableBodyEndIgnore = new String[]{TtmlNode.TAG_BODY, "caption", "col", "colgroup", PayResultp.HTML, "td", "th", "tr"};
            InRowMissing = new String[]{"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
            InRowIgnore = new String[]{TtmlNode.TAG_BODY, "caption", "col", "colgroup", PayResultp.HTML, "td", "th"};
            InSelectEnd = new String[]{"input", "keygen", "textarea"};
            InSelecTableEnd = new String[]{"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
            InTableEndIgnore = new String[]{str9, str8, str7};
            InHeadNoscriptIgnore = new String[]{str5, "noscript"};
            InCaptionIgnore = new String[]{TtmlNode.TAG_BODY, "col", "colgroup", PayResultp.HTML, "tbody", "td", "tfoot", "th", "thead", "tr"};
        }
    }

    abstract boolean process(Token token, HtmlTreeBuilder htmlTreeBuilder);

    static {
        nullString = String.valueOf('\u0000');
    }

    private static boolean isWhitespace(Token token) {
        return token.isCharacter() ? StringUtil.isBlank(token.asCharacter().getData()) : null;
    }

    private static boolean isWhitespace(String str) {
        return StringUtil.isBlank(str);
    }

    private static void handleRcData(StartTag startTag, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.tokeniser.transition(TokeniserState.Rcdata);
        htmlTreeBuilder.markInsertionMode();
        htmlTreeBuilder.transition(Text);
        htmlTreeBuilder.insert(startTag);
    }

    private static void handleRawtext(StartTag startTag, HtmlTreeBuilder htmlTreeBuilder) {
        htmlTreeBuilder.tokeniser.transition(TokeniserState.Rawtext);
        htmlTreeBuilder.markInsertionMode();
        htmlTreeBuilder.transition(Text);
        htmlTreeBuilder.insert(startTag);
    }
}
