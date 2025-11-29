package com.pgl.sys.ces.a;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final FileFilter f5530a = new a();

    /* loaded from: classes.dex */
    static class a implements FileFilter {
        a() {
        }

        /* renamed from: ًًًًٌٌٍٍَََُُّّّّْٕٜٕٟٖٖٕٟٕٚٗٙٙٚ٘ٗٙٛٞٓٗٞ  reason: not valid java name and contains not printable characters */
        private static int m4589(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 939486885;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍََُُُُِْْٖٟٖٟٟٜٖٟٜٔٗٓٞٛٚٚٙٔٙٙٞٛٔٚٛٓٗ  reason: not valid java name and contains not printable characters */
        private static String m4590(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21978));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54467));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11269));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches(m4590("喹풳Ɒﾤ嗪퓮ⰼﾢ").intern(), file.getName());
        }
    }

    public static String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> b2 = b();
            jSONObject.put(m4588("젚\uf184쏲ﾚ").intern(), c());
            jSONObject.put(m4588("접\uf19c").intern(), a(b2, m4588("젱\uf18a쏲ﾛ젎\uf18a쏲ﾚ").intern()));
            jSONObject.put(m4588("젔\uf18a쏸").intern(), a(m4588("졖\uf198쏹ﾌ졖\uf18f쏥ﾉ점\uf188쏥ﾌ졖\uf198쏹ﾌ젍\uf18e쏭\uffd0젚\uf19b쏵\uffd0젚\uf19b쏵ￏ졖\uf188쏰ﾊ젟\uf199쏥ﾎ졖\uf188쏰ﾊ점\uf185쏦ﾐ젦\uf186쏡ﾇ젦\uf18d쏲ﾚ절").intern()));
            jSONObject.put(m4588("젔\uf182쏮").intern(), a(m4588("졖\uf198쏹ﾌ졖\uf18f쏥ﾉ점\uf188쏥ﾌ졖\uf198쏹ﾌ젍\uf18e쏭\uffd0젚\uf19b쏵\uffd0젚\uf19b쏵ￏ졖\uf188쏰ﾊ젟\uf199쏥ﾎ졖\uf188쏰ﾊ점\uf185쏦ﾐ젦\uf186쏩ﾑ젦\uf18d쏲ﾚ절").intern()));
            jSONObject.put(m4588("젟\uf19f").intern(), a(b2, m4588("젿\uf18e쏡ﾋ젌\uf199쏥ﾌ").intern()));
        } catch (Throwable unused) {
        }
        String jSONObject2 = jSONObject.toString();
        return jSONObject2 == null ? m4588("젂\uf196").intern() : jSONObject2.trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
        if (r1 == null) goto L_0x0028;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(java.lang.String r2) {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch: all -> 0x001c
            r1.<init>(r2)     // Catch: all -> 0x001c
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x001a
            r2.<init>(r1)     // Catch: all -> 0x001a
            java.lang.String r0 = r2.readLine()     // Catch: all -> 0x0018
            r2.close()     // Catch: all -> 0x0012
        L_0x0012:
            r1.close()     // Catch: all -> 0x0016
            goto L_0x0028
        L_0x0016:
            goto L_0x0028
        L_0x0018:
            goto L_0x001e
        L_0x001a:
            r2 = r0
            goto L_0x001e
        L_0x001c:
            r2 = r0
            r1 = r2
        L_0x001e:
            if (r2 == 0) goto L_0x0025
            r2.close()     // Catch: all -> 0x0024
            goto L_0x0025
        L_0x0024:
        L_0x0025:
            if (r1 == 0) goto L_0x0028
            goto L_0x0012
        L_0x0028:
            if (r0 != 0) goto L_0x0035
            java.lang.String r2 = "졉"
            java.lang.String r2 = m4588(r2)
            java.lang.String r2 = r2.intern()
            goto L_0x0039
        L_0x0035:
            java.lang.String r2 = r0.trim()
        L_0x0039:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.sys.ces.a.b.a(java.lang.String):java.lang.String");
    }

    private static String a(HashMap<String, String> hashMap, String str) {
        String str2;
        try {
            str2 = hashMap.get(str);
        } catch (Throwable unused) {
            str2 = null;
        }
        return str2 == null ? "" : str2.trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
        if (r2 == null) goto L_0x0063;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.HashMap<java.lang.String, java.lang.String> b() {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: all -> 0x0057
            java.lang.String r3 = "졖\uf19b쏲ﾐ젚\uf1c4쏣ﾏ젌\uf182쏮ﾙ젖"
            java.lang.String r3 = m4588(r3)     // Catch: all -> 0x0057
            java.lang.String r3 = r3.intern()     // Catch: all -> 0x0057
            r2.<init>(r3)     // Catch: all -> 0x0057
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: all -> 0x0055
            r3.<init>(r2)     // Catch: all -> 0x0055
        L_0x001a:
            java.lang.String r1 = r3.readLine()     // Catch: all -> 0x0053
            if (r1 != 0) goto L_0x0027
            r3.close()     // Catch: all -> 0x0023
        L_0x0023:
            r2.close()     // Catch: all -> 0x0063
            goto L_0x0063
        L_0x0027:
            java.lang.String r4 = "졃"
            java.lang.String r4 = m4588(r4)     // Catch: all -> 0x0053
            java.lang.String r4 = r4.intern()     // Catch: all -> 0x0053
            r5 = 2
            java.lang.String[] r1 = r1.split(r4, r5)     // Catch: all -> 0x0053
            int r4 = r1.length     // Catch: all -> 0x0053
            if (r4 >= r5) goto L_0x003a
            goto L_0x001a
        L_0x003a:
            r4 = 0
            r4 = r1[r4]     // Catch: all -> 0x0053
            java.lang.String r4 = r4.trim()     // Catch: all -> 0x0053
            r5 = 1
            r1 = r1[r5]     // Catch: all -> 0x0053
            java.lang.String r1 = r1.trim()     // Catch: all -> 0x0053
            java.lang.Object r5 = r0.get(r4)     // Catch: all -> 0x0053
            if (r5 == 0) goto L_0x004f
            goto L_0x001a
        L_0x004f:
            r0.put(r4, r1)     // Catch: all -> 0x0053
            goto L_0x001a
        L_0x0053:
            goto L_0x0059
        L_0x0055:
            r3 = r1
            goto L_0x0059
        L_0x0057:
            r2 = r1
            r3 = r2
        L_0x0059:
            if (r3 == 0) goto L_0x0060
            r3.close()     // Catch: all -> 0x005f
            goto L_0x0060
        L_0x005f:
        L_0x0060:
            if (r2 == 0) goto L_0x0063
            goto L_0x0023
        L_0x0063:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.sys.ces.a.b.b():java.util.HashMap");
    }

    private static int c() {
        try {
            return new File(m4588("졖\uf198쏹ﾌ졖\uf18f쏥ﾉ점\uf188쏥ﾌ졖\uf198쏹ﾌ젍\uf18e쏭\uffd0젚\uf19b쏵\uffd0").intern()).listFiles(f5530a).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: ًًًٌٌُُِّْْٕٖٜٟٟٟٕٟٞٞٝٝ٘ٗٚٝٓٓ٘٘ٓٝٗٝٞٗٓٝٝ  reason: not valid java name and contains not printable characters */
    private static int m4587(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1471294165;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍَََُُِّّْْْْْٟٖٕٜٜٟٛٓٔٞٝٗٞٗ٘ٝٙٝ٘ٚٓٝ  reason: not valid java name and contains not printable characters */
    private static String m4588(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51321));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61931));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50048));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
