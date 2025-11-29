package com.duoduo.util;

import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.g.f;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: StringUtils.java */
/* loaded from: classes.dex */
public class k0 {

    /* renamed from: a  reason: collision with root package name */
    private static a f4851a = null;

    /* renamed from: c  reason: collision with root package name */
    static final int f4853c = -32;

    /* renamed from: d  reason: collision with root package name */
    static final int f4854d = 32;

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f4852b = {m3958("䚸").intern(), m3958("䚹").intern(), m3958("䚺").intern(), m3958("䚻").intern(), m3958("䚼").intern(), m3958("䚽").intern(), m3958("䚾").intern(), m3958("䚿").intern(), m3958("䚰").intern(), m3958("䚱").intern(), m3958("䛩").intern(), m3958("䛪").intern(), m3958("䛫").intern(), m3958("䛬").intern(), m3958("䛭").intern(), m3958("䛮").intern()};

    /* renamed from: e  reason: collision with root package name */
    private static List<String> f4855e = new ArrayList();

    /* compiled from: StringUtils.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًًٌٌٌٍٍَََُُِِّّْْْٖٖٟٖٓٔٗٗٝٗٞٓٓٙٝٙٚ٘  reason: not valid java name and contains not printable characters */
        private static int m3959(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1686797769);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍََََُِِّْٟٟٖٖٕٟٟٜٟٜٟٜٓٔٙٚٓٔٚٝٓٛٗٔٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3960(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57168));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53661));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15907));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        String a(char c2);
    }

    public static void a(a aVar) {
        f4851a = aVar;
    }

    public static int b(String str, String str2) {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str == null) {
            return -1;
        }
        if (str2 == null) {
            return 1;
        }
        if (str.equals(str2)) {
            return 0;
        }
        return e(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b A[LOOP:0: B:5:0x001a->B:17:0x004b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051 A[EDGE_INSN: B:31:0x0051->B:20:0x0051 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int c(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "䛯\ue463宑"
            java.lang.String r0 = m3958(r0)
            java.lang.String r0 = r0.intern()
            r1 = 0
            byte[] r5 = r5.getBytes(r0)     // Catch: UnsupportedEncodingException -> 0x0059
            byte[] r6 = r6.getBytes(r0)     // Catch: UnsupportedEncodingException -> 0x0059
            int r0 = r5.length     // Catch: UnsupportedEncodingException -> 0x0059
            int r2 = r6.length     // Catch: UnsupportedEncodingException -> 0x0059
            int r0 = java.lang.Math.min(r0, r2)     // Catch: UnsupportedEncodingException -> 0x0059
            r2 = 0
        L_0x001a:
            if (r1 >= r0) goto L_0x0051
            r3 = r5[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            if (r3 <= 0) goto L_0x003a
            r3 = r6[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            if (r3 <= 0) goto L_0x003a
            r3 = r5[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            int r3 = java.lang.Character.toLowerCase(r3)     // Catch: UnsupportedEncodingException -> 0x004e
            r4 = r6[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            int r2 = java.lang.Character.toLowerCase(r4)     // Catch: UnsupportedEncodingException -> 0x004e
            int r2 = r3 - r2
            if (r2 != 0) goto L_0x0048
            r3 = r5[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            r2 = r6[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            int r3 = r3 - r2
            goto L_0x0047
        L_0x003a:
            r3 = r5[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            int r3 = r3 + 256
            int r3 = r3 % 256
            r4 = r6[r1]     // Catch: UnsupportedEncodingException -> 0x004e
            int r4 = r4 + 256
            int r4 = r4 % 256
            int r3 = r3 - r4
        L_0x0047:
            r2 = r3
        L_0x0048:
            if (r2 == 0) goto L_0x004b
            goto L_0x0051
        L_0x004b:
            int r1 = r1 + 1
            goto L_0x001a
        L_0x004e:
            r5 = move-exception
            r1 = r2
            goto L_0x005a
        L_0x0051:
            r1 = r2
            if (r1 != 0) goto L_0x005d
            int r5 = r5.length     // Catch: UnsupportedEncodingException -> 0x0059
            int r6 = r6.length     // Catch: UnsupportedEncodingException -> 0x0059
            int r1 = r5 - r6
            goto L_0x005d
        L_0x0059:
            r5 = move-exception
        L_0x005a:
            r5.printStackTrace()
        L_0x005d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.k0.c(java.lang.String, java.lang.String):int");
    }

    public static boolean c(int i2) {
        return i2 >= 48 && i2 <= 57;
    }

    public static int d(String str, String str2) {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str == null) {
            return -1;
        }
        if (str2 == null) {
            return 1;
        }
        if (str.equals(str2)) {
            return 0;
        }
        return e(str.toLowerCase(), str2.toLowerCase());
    }

    public static boolean d(int i2) {
        return (i2 >= 65 && i2 <= 90) || (i2 >= 97 && i2 <= 122);
    }

    public static boolean e(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean f(String str) {
        return a(m3958("䛝\ue472実ﾍ䛆\ue460宗ﾚ䛋\ue469実ﾜ䛣\ue453実ﾘ䛭\ue479").intern(), str, b(m3957(-927418735)));
    }

    public static boolean g(String str) {
        return b(m3958("䛋\ue46e宔ﾋ䛭\ue46f宎ﾼ䛠\ue464宙ﾔ䛚\ue464宝ﾚ䛰").intern(), str, b(m3957(-927418734)));
    }

    public static boolean h(String str) {
        return str.matches(m3958("䚠\ue45f寋ﾤ䚸\ue42c寃ﾢ䛳\ue430寊ﾂ䚬\ue428").intern());
    }

    /* renamed from: ًًًٍٍََََُُُِِْٖٜٜٟٕٟٕٖٕٓٔٗٚٛٗٔٙٙٙٔٔٗٛٞ٘  reason: not valid java name and contains not printable characters */
    private static int m3957(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1604206153);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٍََََُُُُُِِّّّّْٟٟٟٖٜٖٜٖٟٞٞٔٗٗٗٗ٘ٗٗٗٚٓ  reason: not valid java name and contains not printable characters */
    private static String m3958(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18056));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58369));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23546));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(byte r3) {
        /*
            if (r3 >= 0) goto L_0x0004
            int r3 = r3 + 256
        L_0x0004:
            int r0 = r3 / 16
            int r3 = r3 % 16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String[] r2 = com.duoduo.util.k0.f4852b
            r0 = r2[r0]
            r1.append(r0)
            java.lang.String[] r0 = com.duoduo.util.k0.f4852b
            r3 = r0[r3]
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.k0.a(byte):java.lang.String");
    }

    private static int e(String str, String str2) {
        if (f4851a == null) {
            return c(str, str2);
        }
        int min = Math.min(str.length(), str2.length());
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            i2 = a(str.charAt(i3), str2.charAt(i3));
            if (i2 != 0) {
                break;
            }
        }
        return i2 == 0 ? str.length() - str2.length() : i2;
    }

    public static String b(String str) {
        return (str == null || str.length() == 0) ? "" : str.replaceAll(m3958("䛔\ue45d宆ﾣ䚢\ue47d宦\uffc0䛴\ue45d寀ﾃ䛔\ue425宆ﾣ䚧\ue47d寝ﾃ䚪\ue47d寖ﾃ䛨\ue47d宦ﾡ䛴\ue43d宆\uffc1䛴\ue45d寑").intern(), m3958("䛗").intern());
    }

    public static boolean f(String str, String str2) {
        return Pattern.compile(str2, 10).matcher(str).find();
    }

    public static boolean g(String str, String str2) {
        return f(str2, f.b().b(m3958("䛝\ue446容").intern(), str, m3958("\u1ff0").intern()));
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            stringBuffer.append(a(b2));
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static String b(int i2) {
        return App.d().getString(i2);
    }

    public static boolean d(String str) {
        return a(m3958("䛋\ue46e宔ﾋ䛭\ue46f宎ﾼ䛠\ue464宙ﾔ䛚\ue464宝ﾚ䛰").intern(), str, b(m3957(-927418734)));
    }

    public static boolean b(String str, String str2, String str3) {
        return f(str2, f.b().a(m3958("䛝\ue446容").intern(), str, str3));
    }

    private static int a(char c2, char c3) {
        String a2 = f4851a.a(c2);
        String a3 = f4851a.a(c3);
        int min = Math.min(a2.length(), a3.length());
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            char charAt = a2.charAt(i3);
            char charAt2 = a3.charAt(i3);
            if (c(charAt)) {
                i2--;
            }
            if (c(charAt2)) {
                i2++;
            }
            if (i2 != 0) {
                break;
            }
            if (d(charAt)) {
                i2--;
            }
            if (d(charAt2)) {
                i2++;
            }
            if (i2 != 0) {
                break;
            }
            i2 = Character.toLowerCase(charAt) - Character.toLowerCase(charAt2);
            if (i2 == 0) {
                i2 = charAt - charAt2;
            }
            if (i2 != 0) {
                break;
            }
        }
        return i2 == 0 ? a2.length() - a3.length() : i2;
    }

    public static String c(String str, String str2, String str3) {
        int lastIndexOf;
        if (e(str) || e(str2) || e(str3) || (lastIndexOf = str.lastIndexOf(str2)) < 0) {
            return str;
        }
        String replaceFirst = str.substring(lastIndexOf).replaceFirst(str2, str3);
        return str.substring(0, lastIndexOf) + replaceFirst;
    }

    public static boolean c(String str) {
        if (e(str)) {
            return false;
        }
        return str.contains(m3958("䛔").intern()) || str.contains(m3958("䚧").intern()) || str.contains(m3958("䚲").intern()) || str.contains(m3958("䚢").intern()) || str.contains(m3958("䚷").intern()) || str.contains(m3958("䚪").intern()) || str.contains(m3958("䚴").intern()) || str.contains(m3958("䚶").intern()) || str.contains(m3958("䛴").intern());
    }

    public static String a(int i2) {
        if (i2 < 10000) {
            return "" + i2;
        }
        return (i2 / 10000) + m3958("\u088f").intern();
    }

    public static String a(Exception exc) {
        StackTraceElement[] stackTrace;
        if (exc == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
            sb.append(stackTraceElement.getClassName());
            sb.append(m3958("䚦").intern());
            sb.append(stackTraceElement.getMethodName());
            sb.append(m3958("䚠").intern());
            sb.append(stackTraceElement.getFileName());
            sb.append(m3958("䚲").intern());
            sb.append(stackTraceElement.getLineNumber());
            sb.append(m3958("䚡").intern());
            sb.append(m3958("䚂").intern());
        }
        return sb.toString();
    }

    public static boolean a(String str, String str2, String str3) {
        if (!Pattern.compile(m3958("䛓\ue430寗ￆ䛕\ue45a寊ￒ䚱\ue45c宁\uffc9䚤\ue47c").intern(), 10).matcher(str2).find() && !Pattern.compile(m3958("䚹\ue429寉ﾤ䚸\ue42c寃ﾢ䛴\ue434审ￏ䚥\ue432寏ￒ䚱\ue45c宆ￇ䛓\ue431寈ￊ䚥\ue438宧ￖ䛔\ue465宁ￇ䛵").intern()).matcher(str2).find() && !Pattern.compile(m3958("䛔\ue42f宙ﾐ䛥\ue47d宦\uffd1䛫\ue46f宆ﾈ䛿\ue476宆ﾆ䚺\ue431寊ￍ").intern(), 2).matcher(str2).find()) {
            return b(str, str2, str3);
        }
        return true;
    }

    public static boolean a(String str, String str2, int i2, int i3) {
        if (e(str2)) {
            n0.c(str + b(m3957(-927418512)));
            return false;
        } else if (str2.trim().length() < i2) {
            n0.c(String.format(b(m3957(-927419096)), str, Integer.valueOf(i2)));
            return false;
        } else if (str2.trim().length() <= i3) {
            return true;
        } else {
            n0.c(String.format(b(m3957(-927419113)), str, Integer.valueOf(i3)));
            return false;
        }
    }

    public static int a(String str, String str2) {
        if (e(str)) {
            return str2.length();
        }
        if (e(str2)) {
            return str.length();
        }
        int length = str.length();
        int length2 = str2.length();
        int[][] iArr = (int[][]) Array.newInstance(int.class, length + 1, length2 + 1);
        for (int i2 = 0; i2 <= length; i2++) {
            iArr[i2][0] = i2;
        }
        for (int i3 = 0; i3 <= length2; i3++) {
            iArr[0][i3] = i3;
        }
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 1; i5 <= length2; i5++) {
                int i6 = i4 - 1;
                int i7 = i5 - 1;
                if (str.charAt(i6) == str2.charAt(i7)) {
                    iArr[i4][i5] = iArr[i6][i7];
                } else {
                    iArr[i4][i5] = Math.min(iArr[i6][i5], iArr[i4][i7]) + 1;
                }
            }
        }
        return iArr[length][length2];
    }

    public static boolean a(String str) {
        if (!e(str) && str.length() >= 8) {
            int max = Math.max(5, (int) (str.length() * 2 * 0.2f));
            for (String str2 : f4855e) {
                if (a(str2, str) < max) {
                    return true;
                }
            }
            f4855e.add(str);
        }
        return false;
    }
}
