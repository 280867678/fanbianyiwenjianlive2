package com.slzhibo.library.utils.emoji;

import com.slzhibo.library.utils.emoji.EmojiTrie.Matches;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;

public class EmojiParser {
    private static final Pattern ALIAS_CANDIDATE_PATTERN = Pattern.compile("(?<=:)\\+?(\\w|\\||\\-)+(?=:)");

    public interface EmojiTransformer {
        String transform(UnicodeCandidate unicodeCandidate);
    }

    /* renamed from: com.slzhibo.library.utils.emoji.EmojiParser$6 */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction = new int[FitzpatrickAction.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.utils.emoji.EmojiParser.FitzpatrickAction.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction = r0;
            r0 = $SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.utils.emoji.EmojiParser.FitzpatrickAction.PARSE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.utils.emoji.EmojiParser.FitzpatrickAction.REMOVE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.utils.emoji.EmojiParser.FitzpatrickAction.IGNORE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.emoji.EmojiParser.6.<clinit>():void");
        }
    }

    protected static class AliasCandidate {
        public final String alias;
        public final Fitzpatrick fitzpatrick;
        public final String fullString;

        private AliasCandidate(String str, String str2, String str3) {
            this.fullString = str;
            this.alias = str2;
            if (str3 == null) {
                this.fitzpatrick = null;
            } else {
                this.fitzpatrick = Fitzpatrick.fitzpatrickFromType(str3);
            }
        }
    }

    public enum FitzpatrickAction {
        PARSE,
        REMOVE,
        IGNORE
    }

    public static class UnicodeCandidate {
        private final Emoji emoji;
        private final Fitzpatrick fitzpatrick;
        private final int startIndex;

        private UnicodeCandidate(Emoji emoji, String str, int i) {
            this.emoji = emoji;
            this.fitzpatrick = Fitzpatrick.fitzpatrickFromUnicode(str);
            this.startIndex = i;
        }

        public Emoji getEmoji() {
            return this.emoji;
        }

        public boolean hasFitzpatrick() {
            return getFitzpatrick() != null;
        }

        public Fitzpatrick getFitzpatrick() {
            return this.fitzpatrick;
        }

        public String getFitzpatrickType() {
            return hasFitzpatrick() ? this.fitzpatrick.name().toLowerCase() : "";
        }

        public String getFitzpatrickUnicode() {
            return hasFitzpatrick() ? this.fitzpatrick.unicode : "";
        }

        public int getEmojiStartIndex() {
            return this.startIndex;
        }

        public int getEmojiEndIndex() {
            return this.startIndex + this.emoji.getUnicode().length();
        }

        public int getFitzpatrickEndIndex() {
            return getEmojiEndIndex() + (this.fitzpatrick != null ? 2 : 0);
        }
    }

    public static String parseToAliases(String str) {
        return parseToAliases(str, FitzpatrickAction.PARSE);
    }

    public static String parseToAliases(String str, final FitzpatrickAction fitzpatrickAction) {
        return parseFromUnicode(str, new EmojiTransformer() {
            public String transform(UnicodeCandidate unicodeCandidate) {
                StringBuilder stringBuilder;
                int i = AnonymousClass6.$SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction[fitzpatrickAction.ordinal()];
                String str = "|";
                String str2 = ":";
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str2);
                            stringBuilder.append((String) unicodeCandidate.getEmoji().getAliases().get(0));
                            stringBuilder.append(str);
                            stringBuilder.append(unicodeCandidate.getFitzpatrickType());
                            stringBuilder.append(str2);
                            return stringBuilder.toString();
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append((String) unicodeCandidate.getEmoji().getAliases().get(0));
                        stringBuilder.append(str2);
                        stringBuilder.append(unicodeCandidate.getFitzpatrickUnicode());
                        return stringBuilder.toString();
                    }
                } else if (unicodeCandidate.hasFitzpatrick()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append((String) unicodeCandidate.getEmoji().getAliases().get(0));
                    stringBuilder.append(str);
                    stringBuilder.append(unicodeCandidate.getFitzpatrickType());
                    stringBuilder.append(str2);
                    return stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append((String) unicodeCandidate.getEmoji().getAliases().get(0));
                stringBuilder.append(str2);
                return stringBuilder.toString();
            }
        });
    }

    public static String parseToUnicode(String str) {
        for (AliasCandidate aliasCandidate : getAliasCandidates(str)) {
            Emoji forAlias = EmojiManager.getForAlias(aliasCandidate.alias);
            if (forAlias != null && (forAlias.supportsFitzpatrick() || (!forAlias.supportsFitzpatrick() && aliasCandidate.fitzpatrick == null))) {
                StringBuilder stringBuilder;
                CharSequence unicode = forAlias.getUnicode();
                if (aliasCandidate.fitzpatrick != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(unicode);
                    stringBuilder.append(aliasCandidate.fitzpatrick.unicode);
                    unicode = stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                String str2 = ":";
                stringBuilder.append(str2);
                stringBuilder.append(aliasCandidate.fullString);
                stringBuilder.append(str2);
                str = str.replace(stringBuilder.toString(), unicode);
            }
        }
        for (Emoji emoji : EmojiManager.getAll()) {
            str = str.replace(emoji.getHtmlHexadecimal(), emoji.getUnicode()).replace(emoji.getHtmlDecimal(), emoji.getUnicode());
        }
        return str;
    }

    protected static List<AliasCandidate> getAliasCandidates(String str) {
        List<AliasCandidate> arrayList = new ArrayList();
        str = ALIAS_CANDIDATE_PATTERN.matcher(str).useTransparentBounds(true);
        while (str.find()) {
            String group = str.group();
            if (group.contains("|")) {
                String[] split = group.split("\\|");
                if (split.length != 2) {
                    if (split.length <= 2) {
                        arrayList.add(new AliasCandidate(group, group, null));
                    }
                }
                arrayList.add(new AliasCandidate(group, split[0], split[1]));
            } else {
                arrayList.add(new AliasCandidate(group, group, null));
            }
        }
        return arrayList;
    }

    public static String parseToHtmlDecimal(String str) {
        return parseToHtmlDecimal(str, FitzpatrickAction.PARSE);
    }

    public static String parseToHtmlDecimal(String str, final FitzpatrickAction fitzpatrickAction) {
        return parseFromUnicode(str, new EmojiTransformer() {
            public String transform(UnicodeCandidate unicodeCandidate) {
                if (AnonymousClass6.$SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction[fitzpatrickAction.ordinal()] != 3) {
                    return unicodeCandidate.getEmoji().getHtmlDecimal();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(unicodeCandidate.getEmoji().getHtmlDecimal());
                stringBuilder.append(unicodeCandidate.getFitzpatrickUnicode());
                return stringBuilder.toString();
            }
        });
    }

    public static String parseToHtmlHexadecimal(String str) {
        return parseToHtmlHexadecimal(str, FitzpatrickAction.PARSE);
    }

    public static String parseToHtmlHexadecimal(String str, final FitzpatrickAction fitzpatrickAction) {
        return parseFromUnicode(str, new EmojiTransformer() {
            public String transform(UnicodeCandidate unicodeCandidate) {
                if (AnonymousClass6.$SwitchMap$com$slzhibo$library$utils$emoji$EmojiParser$FitzpatrickAction[fitzpatrickAction.ordinal()] != 3) {
                    return unicodeCandidate.getEmoji().getHtmlHexadecimal();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(unicodeCandidate.getEmoji().getHtmlHexadecimal());
                stringBuilder.append(unicodeCandidate.getFitzpatrickUnicode());
                return stringBuilder.toString();
            }
        });
    }

    public static String removeAllEmojis(String str) {
        return parseFromUnicode(str, -$$Lambda$EmojiParser$e9dzTjp5r-Nm_4Yy7KSARjTrtM0.INSTANCE);
    }

    public static String removeEmojis(String str, final Collection<Emoji> collection) {
        return parseFromUnicode(str, new EmojiTransformer() {
            public String transform(UnicodeCandidate unicodeCandidate) {
                if (collection.contains(unicodeCandidate.getEmoji())) {
                    return "";
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(unicodeCandidate.getEmoji().getUnicode());
                stringBuilder.append(unicodeCandidate.getFitzpatrickUnicode());
                return stringBuilder.toString();
            }
        });
    }

    public static String removeAllEmojisExcept(String str, final Collection<Emoji> collection) {
        return parseFromUnicode(str, new EmojiTransformer() {
            public String transform(UnicodeCandidate unicodeCandidate) {
                if (!collection.contains(unicodeCandidate.getEmoji())) {
                    return "";
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(unicodeCandidate.getEmoji().getUnicode());
                stringBuilder.append(unicodeCandidate.getFitzpatrickUnicode());
                return stringBuilder.toString();
            }
        });
    }

    public static String parseFromUnicode(String str, EmojiTransformer emojiTransformer) {
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        for (UnicodeCandidate unicodeCandidate : getUnicodeCandidates(str)) {
            stringBuilder.append(str.substring(i, unicodeCandidate.getEmojiStartIndex()));
            stringBuilder.append(emojiTransformer.transform(unicodeCandidate));
            i = unicodeCandidate.getFitzpatrickEndIndex();
        }
        stringBuilder.append(str.substring(i));
        return stringBuilder.toString();
    }

    public static List<String> extractEmojis(String str) {
        String<UnicodeCandidate> unicodeCandidates = getUnicodeCandidates(str);
        List<String> arrayList = new ArrayList();
        for (UnicodeCandidate emoji : unicodeCandidates) {
            arrayList.add(emoji.getEmoji().getUnicode());
        }
        return arrayList;
    }

    protected static List<UnicodeCandidate> getUnicodeCandidates(String str) {
        str = str.toCharArray();
        List<UnicodeCandidate> arrayList = new ArrayList();
        int i = 0;
        while (true) {
            UnicodeCandidate nextUnicodeCandidate = getNextUnicodeCandidate(str, i);
            if (nextUnicodeCandidate == null) {
                return arrayList;
            }
            arrayList.add(nextUnicodeCandidate);
            i = nextUnicodeCandidate.getFitzpatrickEndIndex();
        }
    }

    protected static UnicodeCandidate getNextUnicodeCandidate(char[] cArr, int i) {
        while (i < cArr.length) {
            int emojiEndPos = getEmojiEndPos(cArr, i);
            if (emojiEndPos != -1) {
                return new UnicodeCandidate(EmojiManager.getByUnicode(new String(cArr, i, emojiEndPos - i)), emojiEndPos + 2 <= cArr.length ? new String(cArr, emojiEndPos, 2) : null, i);
            }
            i++;
        }
        return null;
    }

    protected static int getEmojiEndPos(char[] cArr, int i) {
        int i2 = -1;
        for (int i3 = i + 1; i3 <= cArr.length; i3++) {
            Matches isEmoji = EmojiManager.isEmoji(Arrays.copyOfRange(cArr, i, i3));
            if (isEmoji.exactMatch()) {
                i2 = i3;
            } else if (isEmoji.impossibleMatch()) {
                return i2;
            }
        }
        return i2;
    }
}
