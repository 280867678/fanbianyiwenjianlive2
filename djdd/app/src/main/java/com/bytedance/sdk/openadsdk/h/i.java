package com.bytedance.sdk.openadsdk.h;

import android.net.Uri;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public final c f3317a;

    /* renamed from: b  reason: collision with root package name */
    public final List<b> f3318b;

    /* renamed from: c  reason: collision with root package name */
    public final a f3319c;

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    static final class a {

        /* renamed from: a  reason: collision with root package name */
        final int f3320a;

        /* renamed from: b  reason: collision with root package name */
        final String f3321b;

        /* renamed from: c  reason: collision with root package name */
        final String f3322c;

        /* renamed from: d  reason: collision with root package name */
        final int f3323d;

        /* renamed from: e  reason: collision with root package name */
        final int f3324e;

        /* renamed from: f  reason: collision with root package name */
        final String f3325f;

        /* renamed from: g  reason: collision with root package name */
        final List<String> f3326g;

        private a(int i2, String str, String str2, int i3, int i4, String str3, List<String> list) {
            this.f3320a = i2;
            this.f3321b = str;
            this.f3322c = str2;
            this.f3323d = i3;
            this.f3324e = i4;
            this.f3325f = str3;
            this.f3326g = list;
        }

        static a a(c cVar, List<b> list) throws d {
            String intern;
            int i2;
            int i3;
            String str;
            int indexOf = cVar.f3330b.indexOf(m2255("ᩨ").intern());
            if (indexOf != -1) {
                ArrayList arrayList = new ArrayList();
                String[] split = cVar.f3330b.substring(indexOf + 1).split(m2255("ᩱ").intern());
                int length = split.length;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    intern = m2255("ᩪ").intern();
                    if (i4 >= length) {
                        break;
                    }
                    String[] split2 = split[i4].split(intern);
                    if (split2.length == 2) {
                        if (m2255("ᨥﶌ").intern().equals(split2[0])) {
                            str3 = Uri.decode(split2[1]);
                        } else if (m2255("ᨼ").intern().equals(split2[0])) {
                            str4 = Uri.decode(split2[1]);
                        } else if (split2[0].startsWith(m2255("ᨢ").intern())) {
                            arrayList.add(Uri.decode(split2[1]));
                        } else if (m2255("ᨱ").intern().equals(split2[0]) && com.bytedance.sdk.openadsdk.h.g.d.b(split2[1]) == 1) {
                            i5 = 1;
                        }
                    }
                    i4++;
                }
                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                    throw new d(m2255("ᨥﶆ㳨ﾴᨲﶞ㲿ﾐᨥﷇ㳴ﾚᨮﷇ㳶ﾌ᩷ﶂ㳲ﾏᨣﶞ㲳\uffdfᨧﶆ㳫ﾗᩭﷇ").intern() + cVar.f3330b);
                }
                if (list != null) {
                    int i6 = 0;
                    int i7 = 0;
                    for (b bVar : list) {
                        if (bVar != null) {
                            if (m2255("ᨅﶆ㳱ﾘᨲ").intern().equalsIgnoreCase(bVar.f3327a)) {
                                int indexOf2 = bVar.f3328b.indexOf(intern);
                                String intern2 = m2255("ᨅﶆ㳱ﾘᨲﷇ㳹ﾐᨥﶊ㳾ﾋ᩷ﶂ㳭ﾍᨸﶕ㲳\uffdfᨅﶆ㳱ﾘᨲ\ufddd㲿").intern();
                                if (indexOf2 == -1) {
                                    throw new d(intern2 + bVar.f3328b);
                                } else if (m2255("ᨵﶞ㳫ﾚᨤ").intern().equalsIgnoreCase(bVar.f3328b.substring(0, indexOf2).trim())) {
                                    String substring = bVar.f3328b.substring(indexOf2 + 1);
                                    if (!substring.contains(m2255("᩻").intern())) {
                                        int indexOf3 = substring.indexOf(m2255("᩺").intern());
                                        if (indexOf3 != -1) {
                                            String trim = substring.substring(0, indexOf3).trim();
                                            String trim2 = substring.substring(indexOf3 + 1).trim();
                                            try {
                                                if (trim.length() > 0) {
                                                    i6 = Integer.parseInt(trim);
                                                }
                                                if (trim2.length() > 0 && i6 > (i7 = Integer.parseInt(trim2))) {
                                                    throw new d(intern2 + bVar.f3328b);
                                                }
                                                str2 = bVar.f3328b;
                                            } catch (NumberFormatException unused) {
                                                throw new d(intern2 + bVar.f3328b);
                                            }
                                        } else {
                                            throw new d(intern2 + bVar.f3328b);
                                        }
                                    } else {
                                        throw new d(intern2 + bVar.f3328b);
                                    }
                                } else {
                                    throw new d(intern2 + bVar.f3328b);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    i3 = i6;
                    i2 = i7;
                    str = str2;
                } else {
                    str = null;
                    i2 = 0;
                    i3 = 0;
                }
                if (!arrayList.isEmpty()) {
                    return new a(i5, str3, str4, i3, i2, str, arrayList);
                }
                throw new d(m2255("ᨹﶈ㲿ﾊᨥﶋ㲿ﾙᨸﶒ㳱ﾛᩭﷇ㳯ﾞᨣﶏ㲥\uffdf").intern() + cVar.f3330b);
            }
            throw new d(m2255("ᨧﶆ㳫ﾗ᩷ﶁ㳰ﾍᨺﶆ㳫\uffdfᨲﶕ㳭ﾐᨥ\ufdcb㲿ﾏᨶﶓ㳷ￅ᩷").intern() + cVar.f3330b);
        }

        /* renamed from: ًًًٌٍَُُِِِّْْٕٕٟٕٕٜٟٟٕٖٖٛٚٛٚٙٞٝٓٛ٘ٓٔٔ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m2255(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6743));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64999));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15519));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌَُُِِِِِْٜٟٖٕٟٟٜٜٖٞٝٚٗٙٓٗ٘ٗٞ٘ٗٞٗ٘ٗٝٞ  reason: not valid java name and contains not printable characters */
        private static int m2256(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1537945361;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public String toString() {
            return m2255("ᨒﶟ㳫ﾍᨶﶜ㳹ﾓᨶﶀ㲢").intern() + this.f3320a + m2255("᩻ﷇ㳭ﾞᨠﶬ㳺ﾆᩪﷀ").intern() + this.f3321b + '\'' + m2255("᩻ﷇ㳴ﾚᨮ\ufdda㲸").intern() + this.f3322c + '\'' + m2255("᩻ﷇ㳹ﾍᨸﶊ㲢").intern() + this.f3323d + m2255("᩻ﷇ㳫ﾐᩪ").intern() + this.f3324e + m2255("᩻ﷇ㳪ﾍᨻﶔ㲢").intern() + this.f3326g + '}';
        }
    }

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f3327a;

        /* renamed from: b  reason: collision with root package name */
        public final String f3328b;

        public b(String str, String str2) {
            this.f3327a = str;
            this.f3328b = str2;
        }

        static b a(String str) throws d {
            int indexOf = str.indexOf(m2257("췒").intern());
            String intern = m2257("춚쑿\uf0eaﾊ춍쑩\uf0ef\uffdf춀쑿\uf0faﾛ춍쑨\uf0bbﾙ춇쑨\uf0f6ﾞ출쐺\uf0feﾍ춚쑵\uf0e9ￓ췈쑲\uf0feﾞ춌쑿\uf0e9ￅ췈").intern();
            if (indexOf != -1) {
                String trim = str.substring(0, indexOf).trim();
                String trim2 = str.substring(indexOf + 1).trim();
                if (trim.length() != 0 && trim2.length() != 0) {
                    return new b(trim, trim2);
                }
                throw new d(intern + str);
            }
            throw new d(intern + str);
        }

        /* renamed from: ًًٌٌٍٍٍٍٍَََُُْْٟٟٕٜٜٖٖٕٕٕٟٖٞٓٙٛٞٙ٘٘ٓٞٗٝ  reason: not valid java name and contains not printable characters */
        private static String m2257(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52712));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50202));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61595));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍُُُِِِّّْٟٜٖٜٕٜٜٕٕٞٝٓٙٞ٘ٚٗٝٞٓ٘ٔٚٚٛٗٙ  reason: not valid java name and contains not printable characters */
        private static int m2258(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1843476271);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public String toString() {
            return m2257("춠쑿\uf0faﾛ춍쑨\uf0e0ﾑ춉쑷\uf0feￂ췏").intern() + this.f3327a + '\'' + m2257("췄쐺\uf0edﾞ춄쑯\uf0feￂ췏").intern() + this.f3328b + "'}";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        final String f3329a;

        /* renamed from: b  reason: collision with root package name */
        final String f3330b;

        /* renamed from: c  reason: collision with root package name */
        final String f3331c;

        private c(String str, String str2, String str3) {
            this.f3329a = str;
            this.f3330b = str2;
            this.f3331c = str3;
        }

        static c a(String str) throws d {
            int indexOf = str.indexOf(32);
            String intern = m2260("涿幌씪ﾊ涨幚씯\uffdf涡幀씵ﾚ淭幏씴ﾍ涠幈씯\uffdf涨幛씩ﾐ涿帅앻ﾓ涤幇씾ￅ淭").intern();
            if (indexOf != -1) {
                int lastIndexOf = str.lastIndexOf(32);
                if (lastIndexOf > indexOf) {
                    String trim = str.substring(0, indexOf).trim();
                    String trim2 = str.substring(indexOf + 1, lastIndexOf).trim();
                    String trim3 = str.substring(lastIndexOf + 1).trim();
                    if (trim.length() != 0 && trim2.length() != 0 && trim3.length() != 0) {
                        return new c(trim, trim2, trim3);
                    }
                    throw new d(intern + str);
                }
                throw new d(intern + str);
            }
            throw new d(intern + str);
        }

        /* renamed from: ًٌٌٌٌٌٌٌٌٍَُِّّْٕٟٕٖٖٜٖٜٜٖ٘ٚٔٞٔ٘ٛٔ٘ٚٝٙٝٝ  reason: not valid java name and contains not printable characters */
        private static int m2259(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2093759776;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍٍََُُِّّّْْْٕٕٖٖٝٝٔٙٔٗٔٚٔٚ٘ٞٝٔٔٞٔٗ  reason: not valid java name and contains not printable characters */
        private static String m2260(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28109));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24105));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50523));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public String toString() {
            return m2260("涟幌씪ﾊ涨幚씯ﾳ涤幇씾ﾄ涠幌씯ﾗ涢幍앦\uffd8").intern() + this.f3329a + '\'' + m2260("淡帉씫ﾞ涹幁앦\uffd8").intern() + this.f3330b + '\'' + m2260("淡帉씭ﾚ涿幚씲ﾐ涣帔야").intern() + this.f3331c + "'}";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static final class d extends Exception {
        d(String str) {
            super(str);
        }

        /* renamed from: ٌٌٌَََُِِّّّْْٕٟٜٜٜٖٖٜٕٖٔٓٔٓٛٛٗٔٓٓٛٙٚٝٙ٘  reason: not valid java name and contains not printable characters */
        private static String m2261(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7682));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5027));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48936));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍَُِِّْْٟٕٜٟٟٕٟٖٟٕٕٙٗٙٗ٘ٝٗٙٙٝٛٛٗٗٔٝٝٓ  reason: not valid java name and contains not printable characters */
        private static int m2262(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1538006870;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public i(c cVar, List<b> list, a aVar) {
        this.f3317a = cVar;
        this.f3318b = list;
        this.f3319c = aVar;
    }

    public static i a(InputStream inputStream) throws IOException, d {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, com.bytedance.sdk.openadsdk.h.g.d.f3312a));
        ArrayList arrayList = new ArrayList();
        c cVar = null;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                break;
            }
            String trim = readLine.trim();
            if (cVar == null) {
                cVar = c.a(trim);
            } else {
                arrayList.add(b.a(trim));
            }
        }
        if (cVar != null) {
            return new i(cVar, arrayList, a.a(cVar, arrayList));
        }
        throw new d(m2253("\ue026談鷮ﾊ\ue031諑鷫\uffdf\ue038請鷱ﾚ\ue074請鷬\uffdf\ue03a諗鷳ﾓ").intern());
    }

    /* renamed from: ًًًٌٌٍٍََِِِِِْْْٕٖٕٜٜٗٛٙٞٛٗٔٚ٘ٗ٘ٓٞٓٛٗٞٔ  reason: not valid java name and contains not printable characters */
    private static String m2253(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57428));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35490));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40351));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌَُِِِِِّّّْٜٖٟٜٕٕٟٜٙٓٝٚٔٗٛٚٝٚ٘ٓ٘ٚٚٛٞٗ  reason: not valid java name and contains not printable characters */
    private static int m2254(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 206907856;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String toString() {
        return m2253("\ue006談鷮ﾊ\ue031諑鷫ﾄ\ue026談鷮ﾊ\ue031諑鷫ﾳ\ue03d諌鷺ￂ").intern() + this.f3317a + m2253("\ue078誂鷷ﾚ\ue035諆鷺ﾍ\ue027誟").intern() + this.f3318b + m2253("\ue078誂鷺ﾇ\ue020諐鷾ￂ").intern() + this.f3319c + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder((int) e.a.a.c.b.FILTER_TYPE_OVERLAPPING);
        String str3 = null;
        do {
            if (str3 != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            str3 = a(sb, str, str2, list);
        } while (str3.length() > 3072);
        return str3;
    }

    private static String a(StringBuilder sb, String str, String str2, List<String> list) {
        sb.delete(0, sb.length());
        sb.append(m2253("\ue026諉").intern());
        String intern = m2253("\ue069").intern();
        sb.append(intern);
        sb.append(Uri.encode(str));
        String intern2 = m2253("\ue072").intern();
        sb.append(intern2);
        sb.append(m2253("\ue03f").intern());
        sb.append(intern);
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(intern2);
            sb.append(m2253("\ue021").intern());
            sb.append(i2);
            sb.append(intern);
            sb.append(Uri.encode(list.get(i2)));
        }
        return sb.toString();
    }
}
