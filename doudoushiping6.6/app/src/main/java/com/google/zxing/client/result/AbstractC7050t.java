package com.google.zxing.client.result;

import com.alipay.sdk.p086g.C2773a;
import com.google.zxing.C7107k;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.t */
/* loaded from: classes4.dex */
public abstract class AbstractC7050t {

    /* renamed from: f */
    private static final String f23197f = "\ufeff";

    /* renamed from: b */
    private static final AbstractC7050t[] f23193b = {new C7036f(), new C7033c(), new C7040j(), new C7032b(), new C7026ae(), new C7035e(), new C7027af(), new C7039i(), new C7054x(), new C7056z(), new C7051u(), new C7053w(), new C7044n(), new C7031aj(), new C7025ad(), new C7024ac(), new C7046p(), new C7049s(), new C7042l(), new C7029ah()};

    /* renamed from: c */
    private static final Pattern f23194c = Pattern.compile("\\d+");

    /* renamed from: d */
    private static final Pattern f23195d = Pattern.compile(C2773a.f5664b);

    /* renamed from: e */
    private static final Pattern f23196e = Pattern.compile("=");

    /* renamed from: a */
    static final String[] f23192a = new String[0];

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m46856a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    /* renamed from: b */
    public abstract AbstractC7047q mo46827b(C7107k kVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static String m46846c(C7107k kVar) {
        String a = kVar.m46555a();
        return a.startsWith(f23197f) ? a.substring(1) : a;
    }

    /* renamed from: d */
    public static AbstractC7047q m46844d(C7107k kVar) {
        for (AbstractC7050t tVar : f23193b) {
            AbstractC7047q b = tVar.mo46827b(kVar);
            if (b != null) {
                return b;
            }
        }
        return new C7022aa(kVar.m46555a(), null);
    }

    /* renamed from: a */
    protected static void m46851a(String str, StringBuilder sb) {
        if (str != null) {
            sb.append('\n');
            sb.append(str);
        }
    }

    /* renamed from: a */
    protected static void m46850a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                sb.append('\n');
                sb.append(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static String[] m46848b(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    /* renamed from: c */
    protected static String m46845c(String str) {
        int indexOf = str.indexOf(92);
        if (indexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length - 1);
        sb.append(str.toCharArray(), 0, indexOf);
        boolean z = false;
        while (indexOf < length) {
            char charAt = str.charAt(indexOf);
            if (z || charAt != '\\') {
                sb.append(charAt);
                z = false;
            } else {
                z = true;
            }
            indexOf++;
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m46855a(CharSequence charSequence, int i) {
        return charSequence != null && i > 0 && i == charSequence.length() && f23194c.matcher(charSequence).matches();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m46854a(CharSequence charSequence, int i, int i2) {
        int i3;
        return charSequence != null && i2 > 0 && charSequence.length() >= (i3 = i2 + i) && f23194c.matcher(charSequence.subSequence(i, i3)).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Map<String, String> m46843d(String str) {
        int indexOf = str.indexOf(63);
        if (indexOf < 0) {
            return null;
        }
        HashMap hashMap = new HashMap(3);
        for (String str2 : f23195d.split(str.substring(indexOf + 1))) {
            m46853a(str2, hashMap);
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m46853a(CharSequence charSequence, Map<String, String> map) {
        String[] split = f23196e.split(charSequence, 2);
        if (split.length == 2) {
            try {
                map.put(split[0], m46842e(split[1]));
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static String m46842e(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String[] m46852a(String str, String str2, char c, boolean z) {
        int i;
        int length = str2.length();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < length; i2 = i) {
            int indexOf = str2.indexOf(str, i2);
            if (indexOf < 0) {
                break;
            }
            int length2 = indexOf + str.length();
            boolean z2 = true;
            i = length2;
            while (z2) {
                int indexOf2 = str2.indexOf(c, i);
                if (indexOf2 < 0) {
                    i = str2.length();
                } else if (m46849b(str2, indexOf2) % 2 != 0) {
                    i = indexOf2 + 1;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList(3);
                    }
                    String c2 = m46845c(str2.substring(length2, indexOf2));
                    if (z) {
                        c2 = c2.trim();
                    }
                    if (!c2.isEmpty()) {
                        arrayList.add(c2);
                    }
                    i = indexOf2 + 1;
                }
                z2 = false;
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(f23192a);
    }

    /* renamed from: b */
    private static int m46849b(CharSequence charSequence, int i) {
        int i2 = 0;
        for (int i3 = i - 1; i3 >= 0 && charSequence.charAt(i3) == '\\'; i3--) {
            i2++;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m46847b(String str, String str2, char c, boolean z) {
        String[] a = m46852a(str, str2, c, z);
        if (a == null) {
            return null;
        }
        return a[0];
    }
}
