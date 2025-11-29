package com.amazonaws.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes2.dex */
public class StringUtils {

    /* renamed from: a */
    public static final Charset f9201a = Charset.forName("UTF-8");

    /* renamed from: b */
    private static final String f9202b = "UTF-8";

    /* renamed from: a */
    public static String m61900a(String str) {
        return str;
    }

    /* renamed from: a */
    public static Integer m61897a(StringBuilder sb) {
        return Integer.valueOf(Integer.parseInt(sb.toString()));
    }

    /* renamed from: b */
    public static String m61891b(StringBuilder sb) {
        return sb.toString();
    }

    /* renamed from: c */
    public static Boolean m61889c(StringBuilder sb) {
        return Boolean.valueOf(Boolean.getBoolean(sb.toString()));
    }

    /* renamed from: a */
    public static String m61902a(Integer num) {
        return Integer.toString(num.intValue());
    }

    /* renamed from: a */
    public static String m61901a(Long l) {
        return Long.toString(l.longValue());
    }

    /* renamed from: a */
    public static String m61907a(Boolean bool) {
        return Boolean.toString(bool.booleanValue());
    }

    /* renamed from: a */
    public static String m61895a(BigInteger bigInteger) {
        return bigInteger.toString();
    }

    /* renamed from: a */
    public static String m61896a(BigDecimal bigDecimal) {
        return bigDecimal.toString();
    }

    /* renamed from: b */
    public static BigInteger m61892b(String str) {
        return new BigInteger(str);
    }

    /* renamed from: c */
    public static BigDecimal m61890c(String str) {
        return new BigDecimal(str);
    }

    /* renamed from: a */
    public static String m61903a(Float f) {
        return Float.toString(f.floatValue());
    }

    /* renamed from: a */
    public static String m61893a(Date date) {
        return DateUtils.m61953a(date);
    }

    /* renamed from: a */
    public static String m61904a(Double d) {
        return Double.toString(d.doubleValue());
    }

    /* renamed from: a */
    public static String m61906a(Byte b) {
        return Byte.toString(b.byteValue());
    }

    /* renamed from: a */
    public static String m61894a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return Base64.encodeAsString(byteBuffer.array());
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return Base64.encodeAsString(bArr);
    }

    /* renamed from: a */
    public static String m61899a(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer(str.length());
        stringBuffer.append(str);
        int indexOf = stringBuffer.indexOf(str2);
        while (indexOf != -1) {
            stringBuffer = stringBuffer.replace(indexOf, str2.length() + indexOf, str3);
            indexOf = stringBuffer.indexOf(str2);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m61898a(String str, String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            sb.append(strArr[i]);
            if (i < strArr.length - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static String m61888d(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? "" : str.toLowerCase(Locale.ENGLISH);
    }

    /* renamed from: e */
    public static String m61887e(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? "" : str.toUpperCase(Locale.ENGLISH);
    }

    /* renamed from: a */
    public static boolean m61905a(CharSequence charSequence) {
        int length;
        if (!(charSequence == null || (length = charSequence.length()) == 0)) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(charSequence.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }
}
