package org.jsoup.nodes;

import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.text.Typography;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.parser.CharacterReader;
import org.jsoup.parser.Parser;

public class Entities {
    private static final OutputSettings DefaultOutput = new OutputSettings();
    private static final char[] codeDelims = new char[]{',', ';'};
    static final int codepointRadix = 36;
    private static final int empty = -1;
    private static final String emptyName = "";
    private static final HashMap<String, String> multipoints = new HashMap();

    /* renamed from: org.jsoup.nodes.Entities$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jsoup$nodes$Entities$CoreCharset = new int[CoreCharset.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.jsoup.nodes.Entities.CoreCharset.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$jsoup$nodes$Entities$CoreCharset = r0;
            r0 = $SwitchMap$org$jsoup$nodes$Entities$CoreCharset;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.jsoup.nodes.Entities.CoreCharset.ascii;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$jsoup$nodes$Entities$CoreCharset;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.jsoup.nodes.Entities.CoreCharset.utf;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.Entities.1.<clinit>():void");
        }
    }

    enum CoreCharset {
        ascii,
        utf,
        fallback;

        static CoreCharset byName(String str) {
            if (str.equals("US-ASCII")) {
                return ascii;
            }
            if (str.startsWith("UTF-") != null) {
                return utf;
            }
            return fallback;
        }
    }

    public enum EscapeMode {
        xhtml(EntitiesData.xmlPoints, 4),
        base(EntitiesData.basePoints, 106),
        extended(EntitiesData.fullPoints, 2125);
        
        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        private EscapeMode(String str, int i) {
            Entities.load(this, str, i);
        }

        int codepointForName(String str) {
            str = Arrays.binarySearch(this.nameKeys, str);
            return str >= null ? this.codeVals[str] : -1;
        }

        String nameForCodepoint(int i) {
            int binarySearch = Arrays.binarySearch(this.codeKeys, i);
            if (binarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (binarySearch < strArr.length - 1) {
                int i2 = binarySearch + 1;
                if (this.codeKeys[i2] == i) {
                    i = strArr[i2];
                    return i;
                }
            }
            i = this.nameVals[binarySearch];
            return i;
        }

        private int size() {
            return this.nameKeys.length;
        }
    }

    private Entities() {
    }

    public static boolean isNamedEntity(String str) {
        return EscapeMode.extended.codepointForName(str) != -1 ? true : null;
    }

    public static boolean isBaseNamedEntity(String str) {
        return EscapeMode.base.codepointForName(str) != -1 ? true : null;
    }

    public static String getByName(String str) {
        String str2 = (String) multipoints.get(str);
        if (str2 != null) {
            return str2;
        }
        if (EscapeMode.extended.codepointForName(str) == -1) {
            return "";
        }
        return new String(new int[]{EscapeMode.extended.codepointForName(str)}, 0, 1);
    }

    public static int codepointsForName(String str, int[] iArr) {
        String str2 = (String) multipoints.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        str = EscapeMode.extended.codepointForName(str);
        if (str == -1) {
            return 0;
        }
        iArr[0] = str;
        return 1;
    }

    public static String escape(String str, OutputSettings outputSettings) {
        if (str == null) {
            return "";
        }
        Appendable borrowBuilder = StringUtil.borrowBuilder();
        try {
            escape(borrowBuilder, str, outputSettings, false, false, false);
            return StringUtil.releaseBuilder(borrowBuilder);
        } catch (String str2) {
            throw new SerializationException(str2);
        }
    }

    public static String escape(String str) {
        return escape(str, DefaultOutput);
    }

    static void escape(Appendable appendable, String str, OutputSettings outputSettings, boolean z, boolean z2, boolean z3) throws IOException {
        EscapeMode escapeMode = outputSettings.escapeMode();
        CharsetEncoder encoder = outputSettings.encoder();
        outputSettings = outputSettings.coreCharset;
        int length = str.length();
        int i = 0;
        Object obj = null;
        Object obj2 = null;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (z2) {
                if (!StringUtil.isWhitespace(codePointAt)) {
                    obj = 1;
                    obj2 = null;
                } else if (z3 && r5 == null) {
                    i += Character.charCount(codePointAt);
                } else {
                    if (obj2 == null) {
                        appendable.append(' ');
                        obj2 = 1;
                    }
                    i += Character.charCount(codePointAt);
                }
            }
            if (codePointAt < 65536) {
                char c = (char) codePointAt;
                if (c != Typography.quote) {
                    if (c == Typography.amp) {
                        appendable.append("&amp;");
                    } else if (c == Typography.less) {
                        if (z) {
                            if (escapeMode != EscapeMode.xhtml) {
                                appendable.append(c);
                            }
                        }
                        appendable.append("&lt;");
                    } else if (c != Typography.greater) {
                        if (c != Typography.nbsp) {
                            if (canEncode(outputSettings, c, encoder)) {
                                appendable.append(c);
                            } else {
                                appendEncoded(appendable, escapeMode, codePointAt);
                            }
                        } else if (escapeMode != EscapeMode.xhtml) {
                            appendable.append("&nbsp;");
                        } else {
                            appendable.append("&#xa0;");
                        }
                    } else if (z) {
                        appendable.append(c);
                    } else {
                        appendable.append("&gt;");
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c);
                }
            } else {
                CharSequence str2 = new String(Character.toChars(codePointAt));
                if (encoder.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    appendEncoded(appendable, escapeMode, codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    private static void appendEncoded(Appendable appendable, EscapeMode escapeMode, int i) throws IOException {
        escapeMode = escapeMode.nameForCodepoint(i);
        if ("".equals(escapeMode)) {
            appendable.append("&#x").append(Integer.toHexString(i)).append(';');
        } else {
            appendable.append(38).append(escapeMode).append(';');
        }
    }

    public static String unescape(String str) {
        return unescape(str, false);
    }

    static String unescape(String str, boolean z) {
        return Parser.unescapeEntities(str, z);
    }

    private static boolean canEncode(CoreCharset coreCharset, char c, CharsetEncoder charsetEncoder) {
        coreCharset = AnonymousClass1.$SwitchMap$org$jsoup$nodes$Entities$CoreCharset[coreCharset.ordinal()];
        boolean z = true;
        if (coreCharset == 1) {
            if (c >= '') {
                z = false;
            }
            return z;
        } else if (coreCharset != 2) {
            return charsetEncoder.canEncode(c);
        } else {
            return true;
        }
    }

    private static void load(EscapeMode escapeMode, String str, int i) {
        escapeMode.nameKeys = new String[i];
        escapeMode.codeVals = new int[i];
        escapeMode.codeKeys = new int[i];
        escapeMode.nameVals = new String[i];
        CharacterReader characterReader = new CharacterReader(str);
        str = null;
        int i2 = 0;
        while (!characterReader.isEmpty()) {
            int parseInt;
            String consumeTo = characterReader.consumeTo('=');
            characterReader.advance();
            int parseInt2 = Integer.parseInt(characterReader.consumeToAny(codeDelims), 36);
            char current = characterReader.current();
            characterReader.advance();
            if (current == ',') {
                parseInt = Integer.parseInt(characterReader.consumeTo(';'), 36);
                characterReader.advance();
            } else {
                parseInt = -1;
            }
            int parseInt3 = Integer.parseInt(characterReader.consumeTo((char) Typography.amp), 36);
            characterReader.advance();
            escapeMode.nameKeys[i2] = consumeTo;
            escapeMode.codeVals[i2] = parseInt2;
            escapeMode.codeKeys[parseInt3] = parseInt2;
            escapeMode.nameVals[parseInt3] = consumeTo;
            if (parseInt != -1) {
                multipoints.put(consumeTo, new String(new int[]{parseInt2, parseInt}, 0, 2));
            }
            i2++;
        }
        if (i2 == i) {
            str = true;
        }
        Validate.isTrue(str, "Unexpected count of entities loaded");
    }
}
