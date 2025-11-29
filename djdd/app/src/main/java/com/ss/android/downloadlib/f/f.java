package com.ss.android.downloadlib.f;

import android.os.Build;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: RomUtils.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static String f5737a;

    /* renamed from: b  reason: collision with root package name */
    private static String f5738b;

    /* renamed from: c  reason: collision with root package name */
    private static String f5739c;

    public static boolean a() {
        return a(m4854("틸沌ﳸﾶ").intern());
    }

    public static boolean b() {
        return a(m4854("틫沈ﳻﾰ").intern());
    }

    public static boolean c() {
        return a(m4854("틲沑ﳽﾰ").intern());
    }

    public static String d() {
        if (f5737a == null) {
            a("");
        }
        return f5737a;
    }

    public static final String e() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    /* renamed from: ًًَََُِْٖٟٖٖٚٙٙٚٚٓٛٝٗٔٛٚٞ٘ٚ٘ٙٓٔٓٞٗٝٚٚٛٛٞ  reason: not valid java name and contains not printable characters */
    private static String m4854(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53949));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27841));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64685));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٌٍٍُُُُُْٖٟٕٕٖٖٕٜٜٖٛٔ٘٘ٗٞٝٓٛٛٛٓٛٔٗ  reason: not valid java name and contains not printable characters */
    private static int m4855(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-979251100);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean a(String str) {
        String str2 = f5738b;
        if (str2 != null) {
            return str2.equals(str);
        }
        String b2 = b(m4854("틏沮ﲃﾒ틔沴ﳄ\uffd1틈沨ﲃﾉ틘河ﳞﾖ틒沯ﲃﾑ틜沬ﳈ").intern());
        f5739c = b2;
        if (!TextUtils.isEmpty(b2)) {
            f5738b = m4854("티沈ﳸﾶ").intern();
            f5737a = m4854("틞沮ﳀ\uffd1틅沨ﳌﾐ틐沨ﲃﾒ틜河ﳆﾚ틉").intern();
        } else {
            String b3 = b(m4854("틏沮ﲃﾝ틈沨ﳁﾛ튓沷ﳈﾍ틎沨ﳂﾑ튓沤ﳀﾊ틔").intern());
            f5739c = b3;
            if (!TextUtils.isEmpty(b3)) {
                f5738b = m4854("틸沌ﳸﾶ").intern();
                f5737a = m4854("틞沮ﳀ\uffd1틕沴ﳌﾈ틘沨ﲃﾞ틍沱ﳀﾞ틏沪ﳈﾋ").intern();
            } else {
                String b4 = b(m4854("틏沮ﲃﾝ틈沨ﳁﾛ튓沷ﳈﾍ틎沨ﳂﾑ튓沮ﳝﾏ틒河ﳂﾒ").intern());
                f5739c = b4;
                if (!TextUtils.isEmpty(b4)) {
                    f5738b = m4854("틲沑ﳽﾰ").intern();
                    f5737a = m4854("틞沮ﳀ\uffd1틒沱ﳝﾐ튓沬ﳌﾍ틖沤ﳙ").intern();
                } else {
                    String b5 = b(m4854("틏沮ﲃﾉ틔沷ﳂ\uffd1틒沲ﲃﾉ틘河ﳞﾖ틒沯").intern());
                    f5739c = b5;
                    if (!TextUtils.isEmpty(b5)) {
                        f5738b = m4854("틫沈ﳻﾰ").intern();
                        f5737a = m4854("틞沮ﳀ\uffd1틟沣ﳆ\uffd1틜沱ﳝﾌ틉沮ﳟﾚ").intern();
                    } else {
                        String b6 = b(m4854("틏沮ﲃﾌ틐沠ﳟﾋ틔沲ﳌﾑ튓沷ﳈﾍ틎沨ﳂﾑ").intern());
                        f5739c = b6;
                        if (!TextUtils.isEmpty(b6)) {
                            f5738b = m4854("틮沌ﳬﾭ틩沈ﳾﾾ틳").intern();
                            f5737a = m4854("틞沮ﳀ\uffd1틎沬ﳌﾍ틉沨ﳞﾞ틓沮ﳞ\uffd1틜沱ﳝﾌ틉沮ﳟﾚ").intern();
                        } else {
                            String b7 = b(m4854("틏沮ﲃﾘ틓泯ﳞﾉ튓沷ﳈﾍ틎沨ﳂﾑ").intern());
                            f5739c = b7;
                            if (!TextUtils.isEmpty(b7)) {
                                f5738b = m4854("틬沈ﳢﾱ틸沄").intern();
                                f5737a = m4854("틞沮ﳀ\uffd1틚沨ﳂﾑ틘沤ﲃﾞ틒河ﳌ\uffd1틐沠ﳟﾔ틘沵").intern();
                            } else {
                                String b8 = b(m4854("틏沮ﲃﾓ틘沯ﳂﾉ틒泯ﳁﾉ틍泯ﳛﾚ틏沲ﳄﾐ틓").intern());
                                f5739c = b8;
                                if (!TextUtils.isEmpty(b8)) {
                                    f5738b = m4854("틱沄ﳣﾰ틫沎").intern();
                                    f5737a = m4854("틞沮ﳀ\uffd1틑沤ﳃﾐ틋沮ﲃﾓ틘沮ﳞ\uffd1틜沱ﳝﾌ틉沮ﳟﾚ").intern();
                                } else {
                                    String upperCase = e().toUpperCase();
                                    String intern = m4854("틮沀ﳠﾬ틨沏ﳪ").intern();
                                    if (upperCase.contains(intern)) {
                                        f5738b = intern;
                                        f5737a = m4854("틞沮ﳀ\uffd1틎沤ﳎ\uffd1틜沯ﳉﾍ틒沨ﳉ\uffd1틜沱ﳝ\uffd1틎沠ﳀﾌ틈沯ﳊﾞ틍沱ﳞ").intern();
                                    } else {
                                        String upperCase2 = e().toUpperCase();
                                        String intern2 = m4854("틧沕ﳨ").intern();
                                        if (upperCase2.contains(intern2)) {
                                            f5738b = intern2;
                                            f5737a = m4854("틇沵ﳈ\uffd1틞沮ﳀ\uffd1틐沠ﳟﾔ틘沵").intern();
                                        } else {
                                            String lowerCase = e().toLowerCase();
                                            String intern3 = m4854("틳沔ﳯﾶ틼").intern();
                                            if (lowerCase.contains(intern3)) {
                                                f5738b = intern3;
                                                f5737a = m4854("틞沯ﲃﾑ틈沣ﳄﾞ튓沯ﳈﾐ틎沵ﳂﾍ틘").intern();
                                            } else {
                                                f5739c = Build.DISPLAY;
                                                String upperCase3 = f5739c.toUpperCase();
                                                String intern4 = m4854("티沄ﳤﾥ틨").intern();
                                                if (upperCase3.contains(intern4)) {
                                                    f5738b = intern4;
                                                    f5737a = m4854("틞沮ﳀ\uffd1틐沤ﳄﾅ틈泯ﳀﾌ틉沮ﳟﾚ").intern();
                                                } else {
                                                    f5739c = m4854("틈沯ﳆﾑ틒沶ﳃ").intern();
                                                    f5738b = Build.MANUFACTURER.toUpperCase();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return f5738b.equals(str);
    }

    public static String b(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(m4854("틚沤ﳙﾏ틏沮ﳝ\uffdf").intern() + str).getInputStream()), 1024);
            try {
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return readLine;
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
