package p063c.p064a.p073b.p074a.p077c.p081f;

import java.util.Map;

/* renamed from: c.a.b.a.c.f.h */
/* loaded from: classes.dex */
public class C1430h {
    /* renamed from: a */
    public static String m20717a(Map<String, String> map) {
        if (map != null) {
            boolean z = true;
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : map.keySet()) {
                String str2 = map.get(str);
                if (str2 != null && str != null) {
                    if (z) {
                        if (!"--invalid--".equals(str2)) {
                            stringBuffer.append(str + "=" + str2);
                        } else {
                            stringBuffer.append(str);
                        }
                        z = false;
                    } else {
                        boolean equals = "--invalid--".equals(str2);
                        stringBuffer.append(",");
                        if (!equals) {
                            str = str + "=" + str2;
                        }
                        stringBuffer.append(str);
                    }
                }
            }
            return stringBuffer.toString();
        }
        return null;
    }

    /* renamed from: b */
    public static String m20716b(Object obj) {
        if (obj != null) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj instanceof Integer) {
                return "" + ((Integer) obj).intValue();
            } else if (obj instanceof Long) {
                return "" + ((Long) obj).longValue();
            } else if (obj instanceof Double) {
                return "" + ((Double) obj).doubleValue();
            } else if (obj instanceof Float) {
                return "" + ((Float) obj).floatValue();
            } else if (obj instanceof Short) {
                return "" + ((int) ((Short) obj).shortValue());
            } else if (!(obj instanceof Byte)) {
                return obj instanceof Boolean ? ((Boolean) obj).toString() : obj instanceof Character ? ((Character) obj).toString() : obj.toString();
            } else {
                return "" + ((int) ((Byte) obj).byteValue());
            }
        }
        return "";
    }

    /* renamed from: c */
    public static boolean m20715c(CharSequence charSequence) {
        int length;
        if (charSequence != null && (length = charSequence.length()) != 0) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(charSequence.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m20714d(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: e */
    public static boolean m20713e(CharSequence charSequence) {
        return !m20715c(charSequence);
    }
}
