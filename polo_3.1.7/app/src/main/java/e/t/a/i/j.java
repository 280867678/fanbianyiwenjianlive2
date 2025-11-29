package e.t.a.i;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: EmojiFilter.java */
/* loaded from: classes2.dex */
public class j {
    public static boolean a(String str) {
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (55296 > charAt || charAt > 56319) {
                if ((8448 <= charAt && charAt <= 10239 && charAt != 9787) || ((11013 <= charAt && charAt <= 11015) || ((10548 <= charAt && charAt <= 10549) || ((12951 <= charAt && charAt <= 12953) || charAt == 169 || charAt == 174 || charAt == 12349 || charAt == 12336 || charAt == 11093 || charAt == 11036 || charAt == 11035 || charAt == 11088 || charAt == 8986)))) {
                    z = true;
                }
                if (!z) {
                    if (str.length() > 1) {
                        if (i2 < str.length() - 1) {
                            if (str.charAt(i2 + 1) != 8419) {
                            }
                            z = true;
                        }
                    }
                }
            } else {
                if (str.length() > 1) {
                    int charAt2 = ((charAt - 55296) * 1024) + (str.charAt(i2 + 1) - 56320) + 65536;
                    if (118784 <= charAt2) {
                        if (charAt2 > 128895) {
                        }
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("☎|\u1f57f|✆|℡|📞|📱|\u1f57b|\u1f57d|☏|\u1f580|📲|\ue08e|U+005cU+006e|U+005cU+0074|\ue08e|\ue00a|".replaceAll("U\\+", "\\\\u"), 66).matcher(str);
        return matcher.find() ? matcher.replaceAll("*") : str;
    }
}
