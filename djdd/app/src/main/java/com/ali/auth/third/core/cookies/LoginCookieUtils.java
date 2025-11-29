package com.ali.auth.third.core.cookies;

import android.text.TextUtils;
import com.ali.auth.third.core.trace.SDKLogger;
import com.heytap.mcssdk.n.d;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoginCookieUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final int f934a = 6;

    /* renamed from: b  reason: collision with root package name */
    private static final int f935b = 8;

    public static void expiresCookies(c cVar) {
        Long l = 1000L;
        cVar.f945e = l.longValue();
    }

    public static String getHttpDomin(c cVar) {
        String str = cVar.f941a;
        if (!TextUtils.isEmpty(str) && str.startsWith(m38("\uee1a").intern())) {
            str = str.substring(1);
        }
        return m38("\uee5cﭕ个ﾏ\uee0e\ufb0e乱").intern() + str;
    }

    public static JSONObject getKeyValues(String str) {
        String[] split;
        String intern = m38("\uee09").intern();
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            String cookie = a.a().getCookie(m38("\uee1aﭕ丿ﾐ\uee56נּ丱\uffd1\uee57פֿ丳").intern());
            if (!TextUtils.isEmpty(cookie)) {
                for (String str2 : cookie.split(m38("\uee0f").intern())) {
                    String[] split2 = str2.split(intern);
                    if (split2.length >= 2 && split2[0].contains(str)) {
                        if (split2.length == 2) {
                            jSONObject.put(split2[0].trim(), split2[1].trim());
                        } else {
                            jSONObject.put(split2[0].trim(), str2.substring(str2.indexOf(intern) + 1));
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public static String getValue(String str) {
        String[] split;
        String intern = m38("\uee09").intern();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String cookie = a.a().getCookie(m38("\uee1aﭕ丿ﾐ\uee56נּ丱\uffd1\uee57פֿ丳").intern());
            if (!TextUtils.isEmpty(cookie)) {
                for (String str2 : cookie.split(m38("\uee0f").intern())) {
                    String[] split2 = str2.split(intern);
                    if (split2.length >= 2 && str.equals(split2[0].trim())) {
                        return split2.length == 2 ? split2[1].trim() : str2.substring(str2.indexOf(intern) + 1);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public static c parseCookie(String str) {
        int i2;
        StringBuilder sb;
        String intern;
        int indexOf;
        int indexOf2;
        String substring;
        int length = str.length();
        int i3 = 0;
        while (true) {
            if (i3 < 0 || i3 >= length) {
                break;
            }
            char c2 = ' ';
            if (str.charAt(i3) == ' ') {
                i3++;
            } else {
                int indexOf3 = str.indexOf(59, i3);
                char c3 = '=';
                int indexOf4 = str.indexOf(61, i3);
                c cVar = new c();
                if ((indexOf3 == -1 || indexOf3 >= indexOf4) && indexOf4 != -1) {
                    cVar.f943c = str.substring(i3, indexOf4);
                    if (indexOf4 >= length - 1 || str.charAt(indexOf4 + 1) != '\"' || (i3 = str.indexOf(34, indexOf4 + 2)) != -1) {
                        i2 = str.indexOf(59, i3);
                        if (i2 == -1) {
                            i2 = length;
                        }
                        if (i2 - indexOf4 > 4096) {
                            int i4 = indexOf4 + 1;
                            substring = str.substring(i4, i4 + d.MESSAGE_BASE);
                        } else {
                            int i5 = indexOf4 + 1;
                            substring = (i5 == i2 || i2 < indexOf4) ? "" : str.substring(i5, i2);
                        }
                        cVar.f944d = substring;
                    }
                } else {
                    if (indexOf3 == -1) {
                        indexOf3 = length;
                    }
                    cVar.f943c = str.substring(i3, indexOf3);
                    cVar.f944d = null;
                    i2 = indexOf3;
                }
                while (i2 >= 0 && i2 < length) {
                    if (str.charAt(i2) != c2 && str.charAt(i2) != ';') {
                        if (str.charAt(i2) == ',') {
                            break;
                        }
                        int i6 = length - i2;
                        int i7 = f934a;
                        if (i6 < i7 || !str.substring(i2, i7 + i2).equalsIgnoreCase(m38("\uee47פּ丽ﾊ\uee46פּ").intern())) {
                            int i8 = f935b;
                            if (i6 < i8 || !str.substring(i2, i8 + i2).equalsIgnoreCase(m38("\uee5cﭕ个ﾏ\uee5bﭏ串ﾆ").intern())) {
                                int indexOf5 = str.indexOf(c3, i2);
                                if (indexOf5 > 0) {
                                    String lowerCase = str.substring(i2, indexOf5).toLowerCase();
                                    String intern2 = m38("\uee51ﭙ丮ﾖ\uee46פּ中").intern();
                                    if (lowerCase.equals(intern2) && (indexOf2 = str.indexOf(44, indexOf5)) != -1 && indexOf2 - indexOf5 <= 10) {
                                        i2 = indexOf2 + 1;
                                    }
                                    int indexOf6 = str.indexOf(59, i2);
                                    indexOf6 = str.indexOf(44, i2);
                                    if (indexOf6 == -1 && indexOf6 == -1) {
                                        indexOf6 = length;
                                    } else if (indexOf6 != -1) {
                                        if (indexOf6 != -1) {
                                            indexOf6 = Math.min(indexOf6, indexOf6);
                                        }
                                    }
                                    String substring2 = str.substring(indexOf5 + 1, indexOf6);
                                    if (substring2.length() > 2 && substring2.charAt(0) == '\"' && (indexOf = substring2.indexOf(34, 1)) > 0) {
                                        substring2 = substring2.substring(1, indexOf);
                                    }
                                    boolean equals = lowerCase.equals(intern2);
                                    String intern3 = m38("\uee58פֿ丹ﾖ\uee5a\ufb0f丒ﾐ\uee53רּ丰ﾼ\uee5bפֿ丵ﾖ\uee51ﭴ个ﾖ\uee58ﭒ").intern();
                                    if (equals) {
                                        try {
                                            cVar.f945e = b.a(substring2);
                                        } catch (IllegalArgumentException e2) {
                                            e = e2;
                                            sb = new StringBuilder();
                                            intern = m38("\uee5dכֿ串ﾚ\uee53נּ串\uffdf\uee52פֿ丬ﾒ\uee55ﭕ乾ﾙ\uee5bﭓ乾ﾚ\uee4cﭑ丷ﾍ\uee51ﭒ乤\uffdf").intern();
                                            sb.append(intern);
                                            sb.append(substring2);
                                            SDKLogger.e(intern3, sb.toString(), e);
                                            i2 = indexOf6;
                                            c2 = ' ';
                                            c3 = '=';
                                        }
                                        i2 = indexOf6;
                                    } else {
                                        if (lowerCase.equals(m38("\uee59נּ並ￒ\uee55צּ主").intern())) {
                                            try {
                                                long currentTimeMillis = System.currentTimeMillis();
                                                long parseLong = Long.parseLong(substring2);
                                                Long.signum(parseLong);
                                                cVar.f945e = currentTimeMillis + (parseLong * 1000);
                                            } catch (NumberFormatException e3) {
                                                e = e3;
                                                sb = new StringBuilder();
                                                intern = m38("\uee5dכֿ串ﾚ\uee53נּ串\uffdf\uee52פֿ丬ﾒ\uee55ﭕ乾ﾙ\uee5bﭓ乾ﾒ\uee55ﭙ乳ﾞ\uee53פּ乤\uffdf").intern();
                                                sb.append(intern);
                                                sb.append(substring2);
                                                SDKLogger.e(intern3, sb.toString(), e);
                                                i2 = indexOf6;
                                                c2 = ' ';
                                                c3 = '=';
                                            }
                                        } else if (lowerCase.equals(m38("\uee44נּ个ﾗ").intern())) {
                                            if (substring2.length() > 0) {
                                                cVar.f942b = substring2;
                                            }
                                        } else if (lowerCase.equals(m38("\uee50פֿ丳ﾞ\uee5dﭏ").intern())) {
                                            int lastIndexOf = substring2.lastIndexOf(46);
                                            if (lastIndexOf == 0) {
                                                cVar.f941a = null;
                                            } else {
                                                try {
                                                    Integer.parseInt(substring2.substring(lastIndexOf + 1));
                                                } catch (NumberFormatException unused) {
                                                    String lowerCase2 = substring2.toLowerCase();
                                                    if (lowerCase2.charAt(0) != '.') {
                                                        lowerCase2 = '.' + lowerCase2;
                                                    }
                                                    cVar.f941a = lowerCase2;
                                                }
                                            }
                                        }
                                        i2 = indexOf6;
                                    }
                                } else {
                                    i2 = length;
                                }
                            } else {
                                i2 += f935b;
                                cVar.f947g = true;
                                if (i2 == length) {
                                    break;
                                } else if (str.charAt(i2) == c3) {
                                    i2++;
                                }
                            }
                        } else {
                            i2 += f934a;
                            cVar.f946f = true;
                            if (i2 == length) {
                                break;
                            } else if (str.charAt(i2) == c3) {
                                i2++;
                            }
                        }
                    } else {
                        i2++;
                    }
                    c2 = ' ';
                    c3 = '=';
                }
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: ًًٌٌٌٌٍٍَُُُِِْْٖٕٕٕٖٕٟٖ٘٘ٔٞٛٝٗٙٞٚ٘ٚٝٓٓٛ  reason: not valid java name and contains not printable characters */
    private static String m38(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60980));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64289));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20062));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍَََُُُِِِّّّّْٟٕٟٜٕٖٜٕٚٙٝٝٓٚ٘ٞٔٔٚٝٝٚٝ  reason: not valid java name and contains not printable characters */
    private static int m39(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-804088690);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
