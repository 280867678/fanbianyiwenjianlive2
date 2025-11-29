package b.b.b.w.z.s;

import java.util.TimeZone;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final TimeZone f2543a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i, char c2) {
        return i < str.length() && str.charAt(i) == c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3 A[Catch: IllegalArgumentException -> 0x01d1, NumberFormatException -> 0x01d3, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d5, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d5, blocks: (B:3:0x0006, B:5:0x0018, B:6:0x001a, B:8:0x0026, B:9:0x0028, B:11:0x0037, B:13:0x003d, B:17:0x0052, B:19:0x0062, B:20:0x0064, B:22:0x0070, B:23:0x0072, B:25:0x0078, B:29:0x0082, B:34:0x0092, B:36:0x009a, B:37:0x009e, B:39:0x00a4, B:44:0x00b1, B:45:0x00b4, B:46:0x00b8, B:50:0x00c8, B:51:0x00cb, B:57:0x00dd, B:59:0x00e3, B:61:0x00ea, B:67:0x00f8, B:68:0x0111, B:69:0x0112, B:72:0x011d, B:73:0x012e, B:75:0x013b, B:78:0x0144, B:80:0x0163, B:83:0x0172, B:84:0x0194, B:85:0x0195, B:86:0x0197, B:88:0x01c9, B:89:0x01d0), top: B:101:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c9 A[Catch: IllegalArgumentException -> 0x01d1, NumberFormatException -> 0x01d3, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d5, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d5, blocks: (B:3:0x0006, B:5:0x0018, B:6:0x001a, B:8:0x0026, B:9:0x0028, B:11:0x0037, B:13:0x003d, B:17:0x0052, B:19:0x0062, B:20:0x0064, B:22:0x0070, B:23:0x0072, B:25:0x0078, B:29:0x0082, B:34:0x0092, B:36:0x009a, B:37:0x009e, B:39:0x00a4, B:44:0x00b1, B:45:0x00b4, B:46:0x00b8, B:50:0x00c8, B:51:0x00cb, B:57:0x00dd, B:59:0x00e3, B:61:0x00ea, B:67:0x00f8, B:68:0x0111, B:69:0x0112, B:72:0x011d, B:73:0x012e, B:75:0x013b, B:78:0x0144, B:80:0x0163, B:83:0x0172, B:84:0x0194, B:85:0x0195, B:86:0x0197, B:88:0x01c9, B:89:0x01d0), top: B:101:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Date b(java.lang.String r17, java.text.ParsePosition r18) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.w.z.s.a.b(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    public static int c(String str, int i, int i2) {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int digit = Character.digit(str.charAt(i), 10);
            if (digit >= 0) {
                i3 = -digit;
            } else {
                StringBuilder i5 = b.a.a.a.a.i("Invalid number: ");
                i5.append(str.substring(i, i2));
                throw new NumberFormatException(i5.toString());
            }
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            i4++;
            int digit2 = Character.digit(str.charAt(i4), 10);
            if (digit2 >= 0) {
                i3 = (i3 * 10) - digit2;
            } else {
                StringBuilder i6 = b.a.a.a.a.i("Invalid number: ");
                i6.append(str.substring(i, i2));
                throw new NumberFormatException(i6.toString());
            }
        }
        return -i3;
    }
}
