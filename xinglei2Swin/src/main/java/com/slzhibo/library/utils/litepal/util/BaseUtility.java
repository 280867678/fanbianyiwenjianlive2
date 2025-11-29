package com.slzhibo.library.utils.litepal.util;

import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
import com.slzhibo.library.utils.litepal.parser.LitePalAttr;
import com.slzhibo.library.utils.litepal.util.Const.Config;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Locale;

public class BaseUtility {
    private BaseUtility() {
    }

    public static String changeCase(String str) {
        if (str == null) {
            return null;
        }
        String cases = LitePalAttr.getInstance().getCases();
        if (Config.CASES_KEEP.equals(cases)) {
            return str;
        }
        if (Config.CASES_UPPER.equals(cases)) {
            return str.toUpperCase(Locale.US);
        }
        return str.toLowerCase(Locale.US);
    }

    public static boolean containsIgnoreCases(Collection<String> collection, String str) {
        boolean z = false;
        if (collection == null) {
            return false;
        }
        if (str == null) {
            return collection.contains(null);
        }
        for (String equalsIgnoreCase : collection) {
            if (str.equalsIgnoreCase(equalsIgnoreCase)) {
                z = true;
                break;
            }
        }
        return z;
    }

    public static String capitalize(String str) {
        if (TextUtils.isEmpty(str)) {
            return str == null ? null : "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str.substring(0, 1).toUpperCase(Locale.US));
        stringBuilder.append(str.substring(1));
        return stringBuilder.toString();
    }

    public static int count(String str, String str2) {
        int i = 0;
        if (!(TextUtils.isEmpty(str) || TextUtils.isEmpty(str2))) {
            int indexOf = str.indexOf(str2);
            while (indexOf != -1) {
                i++;
                str = str.substring(indexOf + str2.length());
                indexOf = str.indexOf(str2);
            }
        }
        return i;
    }

    public static void checkConditionsCorrect(String... strArr) {
        if (strArr != null) {
            int length = strArr.length;
            if (length <= 0) {
                return;
            }
            if (length != count(strArr[0], "?") + 1) {
                throw new LitePalSupportException(LitePalSupportException.UPDATE_CONDITIONS_EXCEPTION);
            }
        }
    }

    public static boolean isFieldTypeSupported(String str) {
        if ("boolean".equals(str)) {
            return true;
        }
        if ("java.lang.Boolean".equals(str)) {
            return true;
        }
        if ("float".equals(str)) {
            return true;
        }
        if ("java.lang.Float".equals(str)) {
            return true;
        }
        if ("double".equals(str)) {
            return true;
        }
        if ("java.lang.Double".equals(str)) {
            return true;
        }
        if ("int".equals(str)) {
            return true;
        }
        if ("java.lang.Integer".equals(str)) {
            return true;
        }
        if ("long".equals(str)) {
            return true;
        }
        if ("java.lang.Long".equals(str)) {
            return true;
        }
        if ("short".equals(str)) {
            return true;
        }
        if ("java.lang.Short".equals(str)) {
            return true;
        }
        if ("char".equals(str)) {
            return true;
        }
        if ("java.lang.Character".equals(str)) {
            return true;
        }
        if ("[B".equals(str)) {
            return true;
        }
        if ("[Ljava.lang.Byte;".equals(str)) {
            return true;
        }
        if ("java.lang.String".equals(str)) {
            return true;
        }
        if ("java.util.Date".equals(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean isGenericTypeSupported(String str) {
        if ("java.lang.String".equals(str) || "java.lang.Integer".equals(str) || "java.lang.Float".equals(str) || "java.lang.Double".equals(str) || "java.lang.Long".equals(str) || "java.lang.Short".equals(str) || "java.lang.Boolean".equals(str)) {
            return true;
        }
        return "java.lang.Character".equals(str);
    }

    public static boolean isLitePalXMLExists() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = com.slzhibo.library.utils.litepal.LitePalApplication.getContext();	 Catch:{ IOException -> 0x0027 }
        r1 = r1.getAssets();	 Catch:{ IOException -> 0x0027 }
        r2 = "";	 Catch:{ IOException -> 0x0027 }
        r1 = r1.list(r2);	 Catch:{ IOException -> 0x0027 }
        if (r1 == 0) goto L_0x0027;	 Catch:{ IOException -> 0x0027 }
    L_0x0011:
        r2 = r1.length;	 Catch:{ IOException -> 0x0027 }
        if (r2 <= 0) goto L_0x0027;	 Catch:{ IOException -> 0x0027 }
    L_0x0014:
        r2 = r1.length;	 Catch:{ IOException -> 0x0027 }
        r3 = 0;	 Catch:{ IOException -> 0x0027 }
    L_0x0016:
        if (r3 >= r2) goto L_0x0027;	 Catch:{ IOException -> 0x0027 }
    L_0x0018:
        r4 = r1[r3];	 Catch:{ IOException -> 0x0027 }
        r5 = "localLitepal.xml";	 Catch:{ IOException -> 0x0027 }
        r4 = r5.equalsIgnoreCase(r4);	 Catch:{ IOException -> 0x0027 }
        if (r4 == 0) goto L_0x0024;
    L_0x0022:
        r0 = 1;
        return r0;
    L_0x0024:
        r3 = r3 + 1;
        goto L_0x0016;
    L_0x0027:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.util.BaseUtility.isLitePalXMLExists():boolean");
    }

    public static boolean isClassAndMethodExist(String str, String str2) {
        try {
            for (Method name : Class.forName(str).getMethods()) {
                if (str2.equals(name.getName())) {
                    return true;
                }
            }
        } catch (String str3) {
            str3.printStackTrace();
        }
        return false;
    }
}
