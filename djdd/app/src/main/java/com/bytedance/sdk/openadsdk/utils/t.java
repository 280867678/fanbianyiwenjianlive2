package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: MimeDetector.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: c  reason: collision with root package name */
    private static volatile t f3537c;

    /* renamed from: a  reason: collision with root package name */
    private Map<String, String> f3538a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f3539b = false;

    /* renamed from: d  reason: collision with root package name */
    private Context f3540d;

    private t(Context context) {
        if (context != null && this.f3540d == null) {
            this.f3540d = StubApp.getOrigApplicationContext(context.getApplicationContext());
            a();
        }
        this.f3540d = context;
    }

    private static String b(String str) {
        String str2;
        int indexOf = str.indexOf(47);
        int indexOf2 = str.indexOf(59);
        if (indexOf < 0) {
            return null;
        }
        String lowerCase = str.substring(0, indexOf).trim().toLowerCase(Locale.ENGLISH);
        if (!c(lowerCase)) {
            return null;
        }
        int i2 = indexOf + 1;
        if (indexOf2 < 0) {
            str2 = str.substring(i2);
        } else {
            str2 = str.substring(i2, indexOf2);
        }
        String lowerCase2 = str2.trim().toLowerCase(Locale.ENGLISH);
        if (!c(lowerCase2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length() + lowerCase2.length() + 1);
        sb.append(lowerCase);
        sb.append('/');
        sb.append(lowerCase2);
        return sb.toString();
    }

    private static boolean c(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (!a(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    private String d(String str) {
        String str2;
        String e2 = e(str);
        if (e2.isEmpty()) {
            return null;
        }
        a();
        Map<String, String> map = this.f3538a;
        if (map == null || map.isEmpty()) {
            return null;
        }
        do {
            str2 = this.f3538a.get(e2);
            if (str2 == null) {
                e2 = e(e2);
            }
            if (str2 != null) {
                break;
            }
        } while (!e2.isEmpty());
        return str2;
    }

    private static String e(String str) {
        int indexOf;
        return (str == null || str.isEmpty() || (indexOf = str.indexOf(46)) < 0 || indexOf >= str.length() + (-1)) ? "" : str.substring(indexOf + 1);
    }

    private void f(String str) {
        String trim = str.trim();
        if (!trim.isEmpty()) {
            if (trim.charAt(0) != '#') {
                String replaceAll = trim.replaceAll(m2517("ķ쮽걲ￜŅ쯤").intern(), "");
                int i2 = 1;
                if (replaceAll.indexOf(61) > 0) {
                    Matcher matcher = Pattern.compile(m2517("ķ쮬갬ﾆě쮫걥ￗŉ쮒갨ﾄĬ쮼갹ﾏă쮳걳\uffc0ń쮒갨ﾄĬ쮼갹ﾏă쮳걳\uffc0ŉ쮲간ﾏĐ쮉갪ﾞě쮦갥ￔń쮒갨ﾄĬ쮼갹ﾏă쮳걳ﾣĉ쯧").intern()).matcher(replaceAll);
                    if (matcher.find()) {
                        String substring = matcher.group().substring(5);
                        if (substring.charAt(0) == '\"') {
                            substring = substring.substring(1, substring.length() - 1);
                        }
                        Matcher matcher2 = Pattern.compile(m2517("ķ쮬갽ﾇğ쮽걥ￗŉ쮕간ﾏĐ쮉갪ﾞě쮦갥ﾃķ쮾갣ﾽć쮯갶ﾔĖ쮓걳\uffc0ŉ쮲간ﾏĐ쮉갪ﾞě쮦갥ￔķ쮬걱").intern()).matcher(replaceAll);
                        if (matcher2.find()) {
                            String substring2 = matcher2.group().substring(5);
                            if (substring2.charAt(0) == '\"') {
                                substring2 = substring2.substring(1, substring2.length() - 1);
                            }
                            for (String str2 : substring2.split(m2517("İ쮒갨ﾄĩ쮢갹ﾑĀ쮳갤ﾣě쮵갈ﾊą쮭갬ﾂĶ쯥").intern())) {
                                a(str2, substring);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                String[] split = replaceAll.split(m2517("ķ쮽걳").intern());
                while (i2 < split.length) {
                    i2++;
                    a(split[i2], split[0]);
                }
            }
        }
    }

    /* renamed from: ًًٌٌٌٍٍٍَُُّّّْْٖٖٕٖٜٟٖٜٛٓٚٓٓٛ٘ٞٝٔٗ٘ٛٝٚٚ  reason: not valid java name and contains not printable characters */
    private static String m2517(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 363));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52174));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44120));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍُُُِِّٟٕٕٟٟٖٜٖٖٚٙٚٞ٘ٝٓٓٚٙٗٚٚ٘ٚٚٓٛٚٚٗٔ  reason: not valid java name and contains not printable characters */
    private static int m2518(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1291511767);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static String a(Context context, String str) {
        if (str != null) {
            try {
                if (str.startsWith(m2517("ă쮺갬ﾏ").intern()) && str.contains(m2517("Ŕ").intern())) {
                    str = str.split(m2517("ķ쯱").intern())[0];
                    if (str.endsWith(m2517("ń").intern())) {
                        str = str.substring(0, str.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return a(context).a(str);
    }

    static t a(Context context) {
        if (f3537c == null) {
            synchronized (t.class) {
                if (f3537c == null) {
                    f3537c = new t(context);
                }
            }
        }
        return f3537c;
    }

    public final String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String d2 = d(str);
        if (TextUtils.isEmpty(d2)) {
            return null;
        }
        return b(d2);
    }

    private static boolean a(char c2) {
        return c2 > ' ' && c2 < 127 && m2517("Ń쯧걤\uffc1ī쯢걣ￅń쮕갅\uffc0Ŗ쮒걺").intern().indexOf(c2) < 0;
    }

    private void a() {
        if (this.f3540d != null && !this.f3539b) {
            synchronized (this) {
                if (!this.f3539b) {
                    List list = (List) AccessController.doPrivileged(new PrivilegedAction<List<String>>() { // from class: com.bytedance.sdk.openadsdk.utils.t.1
                        /* renamed from: ًًٌٌٌٍََََُُُِّْْْٜٟٜٜٛٛٗٞٞ٘ٝٓٛٝٗٓٝٓٞٞٗٚ  reason: not valid java name and contains not printable characters */
                        private static String m2519(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 18003));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 906));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 38170));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًٌٌٌٌٍٍٍَُُُِّّْٕٕٟٖٟٕٜٜٝ٘ٝٝٔٛٛٚٙٚٓٙٛ٘٘  reason: not valid java name and contains not printable characters */
                        private static int m2520(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 1500697689;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: a */
                        public List<String> run() {
                            BufferedReader bufferedReader;
                            InputStream inputStream = null;
                            try {
                                ArrayList arrayList = new ArrayList();
                                InputStream open = t.this.f3540d.getAssets().open(m2519("䘧Ͼ镅ﾒ䘺ϧ长ﾠ䘧ϳ镪ﾚ䙽Ϻ镨ﾐ").intern());
                                try {
                                    bufferedReader = new BufferedReader(new InputStreamReader(open));
                                    while (true) {
                                        try {
                                            String readLine = bufferedReader.readLine();
                                            if (readLine == null) {
                                                break;
                                            } else if (!TextUtils.isEmpty(readLine)) {
                                                arrayList.add(readLine);
                                            }
                                        } catch (Throwable unused) {
                                            inputStream = open;
                                            try {
                                                List<String> emptyList = Collections.emptyList();
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                if (bufferedReader != null) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable unused3) {
                                                    }
                                                }
                                                return emptyList;
                                            } catch (Throwable th) {
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Throwable unused4) {
                                                    }
                                                }
                                                if (bufferedReader != null) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable unused5) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    if (open != null) {
                                        try {
                                            open.close();
                                        } catch (Throwable unused6) {
                                        }
                                    }
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable unused7) {
                                    }
                                    return arrayList;
                                } catch (Throwable unused8) {
                                    bufferedReader = null;
                                }
                            } catch (Throwable unused9) {
                                bufferedReader = null;
                            }
                        }
                    });
                    this.f3538a = new HashMap(list.size());
                    String str = "";
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = str + ((String) it.next());
                        if (str2.endsWith(m2517("ķ").intern())) {
                            str = str2.substring(0, str2.length() - 1);
                        } else {
                            f(str2);
                            str = "";
                        }
                    }
                    if (!str.isEmpty()) {
                        f(str);
                    }
                    this.f3539b = true;
                }
            }
        }
    }

    private void a(String str, String str2) {
        if (str != null && !str.isEmpty() && str2 != null && !str2.isEmpty() && !this.f3538a.containsKey(str)) {
            this.f3538a.put(str, str2);
        }
    }
}
