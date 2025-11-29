package com.duoduo.util;

import android.text.TextUtils;
import com.duoduo.data.model.r;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OptionalDataException;
import java.io.RandomAccessFile;
import java.io.StreamCorruptedException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;

/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public class p {
    public static final int MIN_SD_SPACE = 52428800;

    /* renamed from: a  reason: collision with root package name */
    private static final String f4922a = "FileUtil";

    /* renamed from: b  reason: collision with root package name */
    private static final String f4923b = ".*\\(\\d+\\)\\..{3,4}$";

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f4924c = Pattern.compile(m4015("ڋ湵㚘ￖۿ湳㛮ﾛڈ渇㚛ￗۿ湵㚜ﾄڐ湷㚆ﾂڊ湿").intern());

    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    static class a implements FileFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4925a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4926b;

        a(String str, String str2) {
            this.f4925a = str;
            this.f4926b = str2;
        }

        /* renamed from: ًًٍٍٍََِّّْْْْٕٜٕٕٕٕٜٖٝٝٛٙٝٚٔٓٔٓٙٓٔٔٚٗٓٛ  reason: not valid java name and contains not printable characters */
        private static String m4017(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62716));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64454));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11549));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٍٍََُِِِّّّّّٟٖٟٗٙٛ٘ٓ٘ٚٝ٘ٓٗٛٝٞٔٛٙٛ  reason: not valid java name and contains not printable characters */
        private static int m4018(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-323066505);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (!file.isDirectory() && !file.isHidden()) {
                String name = file.getName();
                if (name.startsWith(this.f4925a) && name.endsWith(this.f4926b)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class b implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4927a;

        b(String str) {
            this.f4927a = str;
        }

        /* renamed from: ًًٌٌٌٌٍٍُُِّّْٟٖٖٜٟٕٜٕٜٗٚٗٗ٘ٚٔٔٗٛ٘ٞٝٞٚٞ٘  reason: not valid java name and contains not printable characters */
        private static int m4019(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1128034239;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍََََِّّْْٟٜٕٟٜ٘ٚٓٚٚٝٚٚٙٛٚٗٗٗٔٛٙٛ٘ٗٓ  reason: not valid java name and contains not printable characters */
        private static String m4020(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7533));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65281));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12035));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            int lastIndexOf = str.lastIndexOf(m4020("ᵃ").intern());
            if (lastIndexOf != -1) {
                String substring = str.substring(0, lastIndexOf);
                if (substring.startsWith(this.f4927a)) {
                    String replace = substring.replace(this.f4927a, "");
                    if (replace.length() == 0 || replace.matches(m4020("ᴳ｝⼫ﾣᴉＪ⽟ￖᵉ").intern())) {
                        com.duoduo.util.v0.a.d(m4020("ᴫｨ⽯ﾚᴸｵ⽪ﾓ").intern(), m4020("ᴞｨ⽮ﾖᴁ｠⽱\uffdfᴋｨ⽯ﾚᵗ").intern() + str);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class c implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f4928a;

        c(String[] strArr) {
            this.f4928a = strArr;
        }

        /* renamed from: ًًٌٌَُُُُِِِِِّّْْٖٖٜٟٜٖٖٟٕٜٟٓٝٝٗٓٝٗٚٝٝ٘  reason: not valid java name and contains not printable characters */
        private static int m4021(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1356465916;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍَََُُِِِّْْْٟٕٜٖٟٜٜٕٕٚ٘٘ٝٚٔٞٓٝٛٙٓٔ  reason: not valid java name and contains not printable characters */
        private static String m4022(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45092));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52703));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54431));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str != null && !"".equals(str)) {
                for (String str2 : this.f4928a) {
                    if (str.toLowerCase(Locale.CHINA).endsWith(str2)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class d implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f4929a;

        d(String[] strArr) {
            this.f4929a = strArr;
        }

        /* renamed from: ًًٌٌٍٍٍَُُُِّّّْٖٕٕٟٖٟٟٕٝٔٔٗٙٞٗٔ٘ٛٞٞٔٚٛٝ  reason: not valid java name and contains not printable characters */
        private static int m4023(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 51197862;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍََُُُُِْْٟٕٟٕٕٕٖٙٗ٘ٓٔٚٔٙٝٗٛٚٔٓٗٞٝٞ  reason: not valid java name and contains not printable characters */
        private static String m4024(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39907));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1335));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21380));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str != null && !"".equals(str)) {
                for (String str2 : this.f4929a) {
                    if (str.toLowerCase(Locale.CHINA).endsWith(str2)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    static class e implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4930a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4931b;

        e(String str, String str2) {
            this.f4930a = str;
            this.f4931b = str2;
        }

        /* renamed from: ًٌٌٍٍَََُِِّّّّٕٟٖٟٕٕٖٜٕٟٟٗٝٙٔ٘ٝٗٔٛٗٛ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static String m4025(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25588));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18565));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14883));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍََُُِِِّّّْٕٜٕٓٓٔٛٝٛٛٗٞ٘ٝٔٛٗٙٚ٘ٞٓٞٔ  reason: not valid java name and contains not printable characters */
        private static int m4026(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-327831079);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (str == null || "".equals(str) || !str.matches(this.f4930a)) {
                return false;
            }
            String str2 = this.f4931b;
            if (str2 == null || str2.length() == 0) {
                return true;
            }
            return !str.matches(this.f4931b);
        }
    }

    public static String a(File file, String str, String str2) {
        File[] listFiles = file.listFiles(new a(str, str2));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                String name = file2.getName();
                if (!arrayList.contains(name)) {
                    arrayList.add(name);
                }
            }
        }
        while (true) {
            String str3 = i2 == 0 ? str + str2 : str + m4015("ڋ").intern() + i2 + m4015("ڊ").intern() + str2;
            if (!arrayList.contains(str3)) {
                return str3;
            }
            i2++;
        }
    }

    public static boolean b(String str, String str2) {
        return a(new File(str), new File(str2));
    }

    public static boolean c(String str, String str2) {
        return a(str, str2, true);
    }

    private static String[] d(String str, String str2) throws IOException {
        String str3;
        String str4;
        String intern = m4015("ۥ渲㛞ﾚ۶港㛛ﾓ").intern();
        com.duoduo.util.v0.a.d(intern, m4015("ۅ渲㛜ﾛڃ渨㛛ﾒۊ渷㛓ﾍڃ渽㛛ﾓۆ渨㚒ﾖۍ湻㛖ﾖۑ湡").intern() + str + m4015("ڃ測㛛ﾋۋ湻㛔ﾖۏ渾㛜ﾞێ渾㚈").intern() + str2);
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        if (str2.matches(m4015("ڍ湱㛮ￗۿ渿㚙ﾣڊ渇㚜\uffd1ۘ湨㚞ￋ۞湿").intern())) {
            Matcher matcher = f4924c.matcher(str2);
            if (!matcher.find()) {
                return null;
            }
            str3 = matcher.group(1);
            str4 = matcher.group(2);
        } else {
            int lastIndexOf = str2.lastIndexOf(m4015("ڍ").intern());
            if (lastIndexOf == -1) {
                lastIndexOf = str2.length();
            }
            String substring = str2.substring(0, lastIndexOf);
            str4 = str2.substring(lastIndexOf);
            str3 = substring;
        }
        com.duoduo.util.v0.a.d(intern, m4015("ۥ渲㛞ﾚڃ渵㛓ﾒۆ湻㛅ﾖۗ渳㛝ﾊۗ湻㛁ﾊۅ渽㛛ﾇڃ湦㚒").intern() + str3);
        com.duoduo.util.v0.a.d(intern, m4015("ۥ渲㛞ﾚڃ渵㛓ﾒۆ湻㛁ﾊۅ渽㛛ﾇڃ湦㚒").intern() + str4);
        if (file.isDirectory()) {
            return file.list(new b(str3));
        }
        throw new IOException(m4015("۪渔㛷ﾇۀ渾㛂ﾋۊ渴㛜\uffdf۔渳㛗ﾑڃ渷㛛ﾌۗ").intern());
    }

    public static long e(String str) {
        long j2 = 0;
        if (k0.e(str)) {
            return 0L;
        }
        File[] m = m(str);
        if (m != null) {
            for (File file : m) {
                j2 += file.length();
            }
        }
        return j2;
    }

    public static ArrayList<File> f(String str) {
        File[] listFiles;
        ArrayList<File> arrayList = new ArrayList<>();
        File file = new File(str);
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    arrayList.add(file2);
                }
            }
        }
        return arrayList;
    }

    public static String g(String str) {
        String str2 = str + m4015("ڍ港㛟ﾏ").intern();
        try {
            return a(d(i.a(2) + File.separator, str2), str2);
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String h(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(m4015("ڍ").intern())) == -1) {
            return null;
        }
        String substring = str.substring(lastIndexOf + 1, str.length());
        if (TextUtils.isEmpty(substring)) {
            return null;
        }
        return substring;
    }

    public static long i(String str) {
        if (k0.e(str)) {
            return 0L;
        }
        return new File(str).length();
    }

    public static String j(String str) {
        int lastIndexOf;
        return (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf(File.separator)) > 0 && lastIndexOf != str.length() + (-1)) ? k(str.substring(lastIndexOf + 1, str.length())) : str;
    }

    public static String k(String str) {
        int lastIndexOf = str.lastIndexOf(m4015("ڍ").intern());
        return lastIndexOf != -1 ? str.substring(0, lastIndexOf) : "";
    }

    public static String l(String str) {
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf != -1 ? str.substring(0, lastIndexOf) : "";
    }

    public static File[] m(String str) {
        return a(str, (String[]) null);
    }

    public static List<r> n(String str) {
        File file = new File(i.a(18), str);
        try {
            if (!file.exists()) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<r> list = (List) objectInputStream.readObject();
            fileInputStream.close();
            objectInputStream.close();
            return list;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (OptionalDataException e3) {
            e3.printStackTrace();
            return null;
        } catch (StreamCorruptedException e4) {
            e4.printStackTrace();
            return null;
        } catch (IOException e5) {
            e5.printStackTrace();
            return null;
        } catch (ClassNotFoundException e6) {
            e6.printStackTrace();
            return null;
        } catch (SecurityException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static Document o(String str) throws Exception {
        return a(new File(str));
    }

    public static boolean p(String str) {
        if (k0.e(str)) {
            return false;
        }
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean q(String str) {
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return file.mkdirs();
        }
        return true;
    }

    public static String r(String str) throws Exception {
        return r.e(new FileInputStream(new File(str)));
    }

    /* renamed from: ًٌٍَُِِِّّْْْٕٟٕٖٜٗ٘ٛٚٔٞٙٙٗٞٙٛٓٞٝ٘ٙٚٙٔٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4015(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1699));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28251));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14002));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍَُُِّّْٜٜٖٕٖٕٟٕٜٓٓ٘ٙٛٗٗٞٓٔٛٔٛٗٝٙٓٝ  reason: not valid java name and contains not printable characters */
    private static int m4016(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2022218473;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static boolean b(String str) {
        String[] list;
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return file.delete();
        }
        for (String str2 : file.list()) {
            if (!b(str + File.separator + str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String str) {
        String[] list;
        if (k0.e(str)) {
            return true;
        }
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return file.delete();
        }
        return false;
    }

    public static void e(String str, String str2) throws Exception {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        fileOutputStream.write(str2.getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String a(java.lang.String[] r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.p.a(java.lang.String[], java.lang.String):java.lang.String");
    }

    public static boolean d(String str) {
        String[] list;
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (file.isDirectory()) {
            for (String str2 : file.list()) {
                if (!d(str + File.separator + str2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.io.Closeable[]] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.io.File r6, java.io.File r7) {
        /*
            boolean r0 = r6.exists()
            r1 = 1
            if (r0 == 0) goto L_0x0056
            r0 = 2048(0x800, float:2.87E-42)
            byte[] r0 = new byte[r0]
            r2 = 0
            r3 = 2
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x0037, IOException -> 0x003a
            r5.<init>(r6)     // Catch: all -> 0x0037, IOException -> 0x003a
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: all -> 0x0031, IOException -> 0x0033
            r6.<init>(r7)     // Catch: all -> 0x0031, IOException -> 0x0033
        L_0x0018:
            int r7 = r5.read(r0)     // Catch: all -> 0x002d, IOException -> 0x002f
            r2 = -1
            if (r7 == r2) goto L_0x0023
            r6.write(r0, r4, r7)     // Catch: all -> 0x002d, IOException -> 0x002f
            goto L_0x0018
        L_0x0023:
            java.io.Closeable[] r7 = new java.io.Closeable[r3]
            r7[r4] = r5
            r7[r1] = r6
            com.duoduo.util.r.a(r7)
            goto L_0x0056
        L_0x002d:
            r7 = move-exception
            goto L_0x004b
        L_0x002f:
            r7 = move-exception
            goto L_0x0035
        L_0x0031:
            r7 = move-exception
            goto L_0x004c
        L_0x0033:
            r7 = move-exception
            r6 = r2
        L_0x0035:
            r2 = r5
            goto L_0x003c
        L_0x0037:
            r7 = move-exception
            r5 = r2
            goto L_0x004c
        L_0x003a:
            r7 = move-exception
            r6 = r2
        L_0x003c:
            r7.printStackTrace()     // Catch: all -> 0x0049
            java.io.Closeable[] r7 = new java.io.Closeable[r3]
            r7[r4] = r2
            r7[r1] = r6
            com.duoduo.util.r.a(r7)
            return r4
        L_0x0049:
            r7 = move-exception
            r5 = r2
        L_0x004b:
            r2 = r6
        L_0x004c:
            java.io.Closeable[] r6 = new java.io.Closeable[r3]
            r6[r4] = r5
            r6[r1] = r2
            com.duoduo.util.r.a(r6)
            throw r7
        L_0x0056:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.p.a(java.io.File, java.io.File):boolean");
    }

    public static boolean a(String str, String str2, boolean z) {
        if (!k0.e(str) && !k0.e(str2)) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                File file2 = new File(l(str2));
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                boolean renameTo = file.renameTo(new File(str2));
                if (p(str) && p(str2)) {
                    d(str);
                }
                return renameTo;
            }
        }
        return false;
    }

    public static String a(String str) {
        String intern = m4015("ۊ渨㛝ￒڛ湣㚇ￆڎ湪").intern();
        String intern2 = m4015("ۄ渹㛙").intern();
        if (str != null) {
            try {
                if (!j0.b(str, intern2) && j0.b(str, intern)) {
                    return new String(str.getBytes(intern), intern2);
                }
            } catch (UnsupportedEncodingException e2) {
                com.duoduo.util.v0.a.a((Exception) e2);
            }
        }
        return str;
    }

    public static boolean a(String str, long j2) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, m4015("ۑ測").intern());
        randomAccessFile.setLength(j2);
        randomAccessFile.close();
        return true;
    }

    public static boolean a(String str, String str2) {
        String[] list;
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (file.isDirectory()) {
            for (String str3 : file.list()) {
                if (!a(str.endsWith(File.separator) ? str + str3 : str + File.separator + str3, str2)) {
                    return false;
                }
            }
            return true;
        } else if (!str.equals(str2)) {
            return file.delete();
        } else {
            return true;
        }
    }

    public static Document a(File file) throws Exception {
        DocumentBuilder newDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        if (!file.exists()) {
            return null;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        Document parse = newDocumentBuilder.parse(fileInputStream);
        fileInputStream.close();
        return parse;
    }

    public static File[] a(String str, String[] strArr) {
        File file = new File(str);
        if (!file.isDirectory()) {
            return null;
        }
        if (strArr == null) {
            return file.listFiles();
        }
        return file.listFiles(new c(strArr));
    }

    public static List<File> a(String str, String[] strArr, int i2) {
        ArrayList arrayList = new ArrayList();
        a(arrayList, str, strArr, i2);
        return arrayList;
    }

    private static void a(List<File> list, String str, String[] strArr, int i2) {
        if (list != null) {
            File file = new File(str);
            if (file.isDirectory()) {
                if (strArr == null) {
                    list.addAll(Arrays.asList(file.listFiles()));
                } else {
                    list.addAll(Arrays.asList(file.listFiles(new d(strArr))));
                }
                if (i2 > 1) {
                    for (File file2 : f(str)) {
                        a(list, file2.getAbsolutePath(), strArr, i2 - 1);
                    }
                }
            }
        }
    }

    public static File[] a(String str, String str2, String str3) {
        File file = new File(str);
        if (file.isDirectory()) {
            return file.listFiles(new e(str2, str3));
        }
        return null;
    }

    public static boolean a(String str, ArrayList<r> arrayList) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(i.a(18), str));
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(arrayList);
            fileOutputStream.close();
            objectOutputStream.close();
            return true;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return false;
        } catch (IOException e3) {
            e3.printStackTrace();
            return false;
        }
    }
}
