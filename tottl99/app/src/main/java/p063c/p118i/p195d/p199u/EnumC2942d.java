package p063c.p118i.p195d.p199u;

import com.arialyy.aria.util.CommonUtil;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p195d.C2919g;

/* renamed from: c.i.d.u.d */
/* loaded from: classes.dex */
public enum EnumC2942d {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, CommonUtil.SERVER_CHARSET),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, 170}, "US-ASCII"),
    Big5(28),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");
    
    private final String[] otherEncodingNames;
    private final int[] values;
    private static final Map<Integer, EnumC2942d> VALUE_TO_ECI = new HashMap();
    private static final Map<String, EnumC2942d> NAME_TO_ECI = new HashMap();

    static {
        EnumC2942d[] values;
        for (EnumC2942d enumC2942d : values()) {
            for (int i : enumC2942d.values) {
                VALUE_TO_ECI.put(Integer.valueOf(i), enumC2942d);
            }
            NAME_TO_ECI.put(enumC2942d.name(), enumC2942d);
            for (String str : enumC2942d.otherEncodingNames) {
                NAME_TO_ECI.put(str, enumC2942d);
            }
        }
    }

    EnumC2942d(int i) {
        this(new int[]{i}, new String[0]);
    }

    EnumC2942d(int i, String... strArr) {
        this.values = new int[]{i};
        this.otherEncodingNames = strArr;
    }

    EnumC2942d(int[] iArr, String... strArr) {
        this.values = iArr;
        this.otherEncodingNames = strArr;
    }

    public static EnumC2942d getCharacterSetECIByName(String str) {
        return NAME_TO_ECI.get(str);
    }

    public static EnumC2942d getCharacterSetECIByValue(int i) {
        if (i < 0 || i >= 900) {
            throw C2919g.m13951a();
        }
        return VALUE_TO_ECI.get(Integer.valueOf(i));
    }

    public int getValue() {
        return this.values[0];
    }
}
