package p477jc.pinyin4j;

import p477jc.pinyin4j.format.HanyuPinyinOutputFormat;
import p477jc.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

/* renamed from: jc.pinyin4j.PinyinHelper */
/* loaded from: classes.dex */
public class PinyinHelper {
    private static final String[] ARR_EMPTY = new String[0];
    private static final String EMPTY = "";

    public static String[] toHanyuPinyinStringArray(char c) {
        return getUnformattedHanyuPinyinStringArray(c);
    }

    public static String[] toHanyuPinyinStringArray(char c, HanyuPinyinOutputFormat hanyuPinyinOutputFormat) throws BadHanyuPinyinOutputFormatCombination {
        return getFormattedHanyuPinyinStringArray(c, hanyuPinyinOutputFormat);
    }

    private static String[] getFormattedHanyuPinyinStringArray(char c, HanyuPinyinOutputFormat hanyuPinyinOutputFormat) throws BadHanyuPinyinOutputFormatCombination {
        String[] unformattedHanyuPinyinStringArray = getUnformattedHanyuPinyinStringArray(c);
        if (unformattedHanyuPinyinStringArray == null) {
            return ARR_EMPTY;
        }
        for (int i = 0; i < unformattedHanyuPinyinStringArray.length; i++) {
            unformattedHanyuPinyinStringArray[i] = PinyinFormatter.formatHanyuPinyin(unformattedHanyuPinyinStringArray[i], hanyuPinyinOutputFormat);
        }
        return unformattedHanyuPinyinStringArray;
    }

    private static String[] getUnformattedHanyuPinyinStringArray(char c) {
        return ChineseToPinyinResource.getInstance().getHanyuPinyinStringArray(c);
    }

    public static String[] toTongyongPinyinStringArray(char c) {
        return convertToTargetPinyinStringArray(c, PinyinRomanizationType.TONGYONG_PINYIN);
    }

    public static String[] toWadeGilesPinyinStringArray(char c) {
        return convertToTargetPinyinStringArray(c, PinyinRomanizationType.WADEGILES_PINYIN);
    }

    public static String[] toMPS2PinyinStringArray(char c) {
        return convertToTargetPinyinStringArray(c, PinyinRomanizationType.MPS2_PINYIN);
    }

    public static String[] toYalePinyinStringArray(char c) {
        return convertToTargetPinyinStringArray(c, PinyinRomanizationType.YALE_PINYIN);
    }

    private static String[] convertToTargetPinyinStringArray(char c, PinyinRomanizationType pinyinRomanizationType) {
        String[] unformattedHanyuPinyinStringArray = getUnformattedHanyuPinyinStringArray(c);
        if (unformattedHanyuPinyinStringArray == null) {
            return ARR_EMPTY;
        }
        String[] strArr = new String[unformattedHanyuPinyinStringArray.length];
        for (int i = 0; i < unformattedHanyuPinyinStringArray.length; i++) {
            strArr[i] = PinyinRomanizationTranslator.convertRomanizationSystem(unformattedHanyuPinyinStringArray[i], PinyinRomanizationType.HANYU_PINYIN, pinyinRomanizationType);
        }
        return strArr;
    }

    public static String[] toGwoyeuRomatzyhStringArray(char c) {
        return convertToGwoyeuRomatzyhStringArray(c);
    }

    private static String[] convertToGwoyeuRomatzyhStringArray(char c) {
        String[] unformattedHanyuPinyinStringArray = getUnformattedHanyuPinyinStringArray(c);
        if (unformattedHanyuPinyinStringArray == null) {
            return ARR_EMPTY;
        }
        String[] strArr = new String[unformattedHanyuPinyinStringArray.length];
        for (int i = 0; i < unformattedHanyuPinyinStringArray.length; i++) {
            strArr[i] = GwoyeuRomatzyhTranslator.convertHanyuPinyinToGwoyeuRomatzyh(unformattedHanyuPinyinStringArray[i]);
        }
        return strArr;
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
        */
    public static java.lang.String toHanYuPinyinString(java.lang.String r9, p477jc.pinyin4j.format.HanyuPinyinOutputFormat r10, java.lang.String r11, boolean r12) throws p477jc.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination {
        /*
            jc.pinyin4j.ChineseToPinyinResource r0 = p477jc.pinyin4j.ChineseToPinyinResource.getInstance()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            char[] r9 = r9.toCharArray()
            r2 = 0
            r3 = 0
        Lf:
            int r4 = r9.length
            if (r3 >= r4) goto L76
            r4 = 0
            char r5 = r9[r3]
            jc.pinyin4j.multipinyin.Trie r6 = r0.getUnicodeToHanyuPinyinTable()
            r8 = r3
            r7 = r4
            r4 = r8
        L1c:
            java.lang.String r5 = java.lang.Integer.toHexString(r5)
            java.lang.String r5 = r5.toUpperCase()
            jc.pinyin4j.multipinyin.Trie r5 = r6.get(r5)
            if (r5 == 0) goto L39
            java.lang.String r6 = r5.getPinyin()
            if (r6 == 0) goto L35
            java.lang.String r7 = r5.getPinyin()
            r8 = r4
        L35:
            jc.pinyin4j.multipinyin.Trie r5 = r5.getNextTire()
        L39:
            r6 = r5
            int r4 = r4 + 1
            int r5 = r9.length
            if (r4 >= r5) goto L43
            char r5 = r9[r4]
            if (r6 != 0) goto L1c
        L43:
            if (r7 != 0) goto L4d
            if (r12 == 0) goto L73
            char r3 = r9[r3]
            r1.append(r3)
            goto L73
        L4d:
            java.lang.String[] r5 = r0.parsePinyinString(r7)
            if (r5 == 0) goto L73
            r6 = 0
        L54:
            int r7 = r5.length
            if (r6 >= r7) goto L73
            r7 = r5[r6]
            java.lang.String r7 = p477jc.pinyin4j.PinyinFormatter.formatHanyuPinyin(r7, r10)
            r1.append(r7)
            int r7 = r9.length
            if (r4 < r7) goto L6a
            int r7 = r5.length
            int r7 = r7 + (-1)
            if (r6 >= r7) goto L6d
            if (r3 == r8) goto L6d
        L6a:
            r1.append(r11)
        L6d:
            if (r3 != r8) goto L70
            goto L73
        L70:
            int r6 = r6 + 1
            goto L54
        L73:
            int r3 = r8 + 1
            goto Lf
        L76:
            java.lang.String r9 = r1.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p477jc.pinyin4j.PinyinHelper.toHanYuPinyinString(java.lang.String, jc.pinyin4j.format.HanyuPinyinOutputFormat, java.lang.String, boolean):java.lang.String");
    }

    private PinyinHelper() {
    }
}
