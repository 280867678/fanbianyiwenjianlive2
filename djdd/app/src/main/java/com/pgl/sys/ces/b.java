package com.pgl.sys.ces;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.duoduo.util.t;
import com.pgl.sys.ces.a.a;
import com.pgl.sys.ces.a.c;
import com.pgl.sys.ces.a.d;
import com.pgl.sys.ces.a.f;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.i.a.b.e;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends Thread implements ISdkLite {

    /* renamed from: g  reason: collision with root package name */
    public static boolean f5537g;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f5538h;

    /* renamed from: i  reason: collision with root package name */
    private static volatile b f5539i;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f5540j;
    private static boolean l;
    private static Map<String, Object> m;

    /* renamed from: b  reason: collision with root package name */
    public Context f5542b;

    /* renamed from: c  reason: collision with root package name */
    public String f5543c;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5541a = false;

    /* renamed from: d  reason: collision with root package name */
    public String f5544d = "";

    /* renamed from: e  reason: collision with root package name */
    public String f5545e = "";

    /* renamed from: f  reason: collision with root package name */
    public String f5546f = "";

    /* renamed from: k  reason: collision with root package name */
    private boolean f5547k = false;

    private b(Context context, String str) {
        this.f5542b = null;
        this.f5543c = "";
        setName("CZL-00");
        this.f5542b = context;
        this.f5543c = str;
    }

    public static b a() {
        return f5539i;
    }

    public static b a(Context context, String str, int i2) {
        if (f5539i == null) {
            synchronized (b.class) {
                if (f5539i == null) {
                    if (context == null) {
                        context = StubApp.getOrigApplicationContext(a.a().getApplicationContext());
                    }
                    if (context == null) {
                        return null;
                    }
                    f5539i = new b(context, str);
                }
                d.i.a.a.a.a(i2);
                e.a(context, "nms");
                a(context);
            }
        }
        return f5539i;
    }

    private static void a(Context context) {
        synchronized (b.class) {
            if (context != null) {
                if (!f5540j) {
                    try {
                        a.meta(101, null, "0");
                        a.meta(1020, null, "" + b());
                        a.meta(105, null, "" + a.b(context));
                        a.meta(106, null, "" + a.a(context));
                        a.meta(107, null, "" + a.c(context));
                        a.meta(108, null, "" + a.d(context));
                        a.meta(109, null, "" + a.b());
                        a.meta(110, null, "" + a.c());
                        f5540j = true;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        new Thread("CZL-" + str) { // from class: com.pgl.sys.ces.b.1
            /* renamed from: ًٌٌٍٍََُُُّّّْْٜٟٟٕٜٜٟٟٜٙٚٚٔٝ٘ٛٗٝٙٓ٘ٓٙٛٚ  reason: not valid java name and contains not printable characters */
            private static String m4601(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29988));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 16476));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 26089));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٍٍٍَََُُُِِِِّّّّْٜٖٟٜٟٝٛ٘ٝٚٝٚٔٞٓ٘  reason: not valid java name and contains not printable characters */
            private static int m4602(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-81870991);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                d.f5558a = 0;
                d.a(b.this.f5542b);
            }
        }.start();
    }

    public static String b() {
        return a().f5543c;
    }

    public static String c() {
        return a().f5545e;
    }

    public static String d() {
        return a().f5544d;
    }

    private boolean e() {
        return this.f5547k;
    }

    private void f() {
        d.i.c.a.b.a(this.f5542b, b(), new d.i.c.a.a.a() { // from class: com.pgl.sys.ces.b.2
            /* renamed from: ًٌٌٍُُِِّْْْْٕٜٟٟٖٜٖٙٚٔ٘ٞٔٔٚٔ٘ٓٛٙٓٙٛٓٓٔٗ  reason: not valid java name and contains not printable characters */
            private static int m4603(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1838802607);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍٍََََُِْْْٜٜٖٟٜٕٖٟ٘ٔ٘ٓ٘ٙٝٚ٘ٚٗٝٓٗٓ  reason: not valid java name and contains not printable characters */
            private static String m4604(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 36015));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48676));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 2134));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.i.c.a.a.a
            public void a(String str) {
                boolean unused = b.l = true;
            }
        });
    }

    private boolean g() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f5542b.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return activeNetworkInfo.isConnected();
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void SetRegionType(int i2) {
        d.i.a.a.a.a(i2);
    }

    public Object a(int i2, Object obj) {
        String trim;
        String str = null;
        if (i2 == 123) {
            return com.pgl.sys.ces.a.e.a(this.f5542b);
        }
        if (i2 == 121) {
            return c.c(this.f5542b);
        }
        if (i2 == 122) {
            return c.a();
        }
        if (i2 == 126) {
            return c.d(this.f5542b);
        }
        if (i2 == 127) {
            return c.a(this.f5542b);
        }
        if (i2 == 128) {
            return c.b(this.f5542b);
        }
        if (i2 == 120) {
            return com.pgl.sys.ces.a.b.a();
        }
        if (i2 == 124) {
            return f.b(this.f5542b);
        }
        if (i2 == 130) {
            return f.a(this.f5542b);
        }
        if (i2 == 125) {
            return f.c(this.f5542b);
        }
        if (i2 == 129) {
            return d.a(this.f5542b);
        }
        if (i2 == 131) {
            return d.i.c.a.b.a();
        }
        if (i2 == 132) {
            reportNow((String) obj);
            return null;
        } else if (i2 == 134) {
            return com.pgl.sys.ces.b.a.a(this.f5542b).a();
        } else {
            if (i2 == 133) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, Object> entry : m.entrySet()) {
                        if (entry.getValue() == null) {
                            jSONObject.put(entry.getKey(), "");
                        } else {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                    str = jSONObject.toString();
                } catch (Throwable unused) {
                }
                trim = str == null ? "{}" : str.trim();
            } else if (i2 == 135) {
                String a2 = c.a();
                trim = a2 == null ? "0000000000000000000000000000000000000000" : a2.trim();
            } else if (i2 != 136) {
                return null;
            } else {
                try {
                    return this.f5542b.getPackageManager().getPackageInfo(this.f5542b.getPackageName(), 64).signatures[0].toByteArray();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return null;
                }
            }
            return trim;
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String debugEntry(Context context, int i2) {
        return (String) a.meta(1024768, null, null);
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String onEvent() {
        return d.i.c.a.b.a();
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String pullSg() {
        return c.a();
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public String pullVer(String str) {
        return c.a(str);
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void reportNow(final String str) {
        try {
            new Thread("CZL-LRT") { // from class: com.pgl.sys.ces.b.3
                /* renamed from: ًٌََُُِِِِّّْٜٜٟٖٗ٘ٞٚ٘ٙ٘ٔٗٛٔٔٛٔ٘ٙٚٝٛٗ٘ٔٚ  reason: not valid java name and contains not printable characters */
                private static String m4605(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 40120));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 3291));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 15298));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٍٍٍٍََََُُِِّْْْٟٖٕٜٛٓٝٝٗٛ٘ٚٔٔٝٝٞٙٛ٘  reason: not valid java name and contains not printable characters */
                private static int m4606(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1635429226;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        if (!b.f5538h) {
                            b.this.a(m4605("鳪ಋ㮖ￒ鳫").intern());
                        }
                        long j2 = 0;
                        long timeInMillis = b.a().f5541a ? Calendar.getInstance().getTimeInMillis() : 0L;
                        byte[] bArr = (byte[]) a.meta(222, b.this.f5542b, str);
                        if (b.a().f5541a) {
                            j2 = Calendar.getInstance().getTimeInMillis();
                        }
                        if (b.a().f5541a) {
                            String intern = m4605("鳻\u0c81㮎ﾠ鳽ಽ㮤ﾖ鳛ಲ㮧ﾑ鳌").intern();
                            Log.d(intern, m4605("鳣ಞ㮤ﾙ鳑ಸ㮫ﾚ鳖ಯ㮟\uffdf鳊ಾ㮲ﾐ鳊ಯ㯢ￅ鲘").intern() + (j2 - timeInMillis));
                        }
                        if (bArr == null || bArr.length <= 0) {
                            throw new NullPointerException(m4605("鳶ಮ㮮ﾓ鳨\u0cb4㮫ﾑ鳌ಾ㮰ﾺ鳀ಸ㮧ﾏ鳌ಲ㮭ﾑ").intern());
                        }
                        new com.pgl.sys.ces.c.a(b.this.f5542b, b.this.f5544d).a(1, 2, bArr);
                    } catch (Throwable unused) {
                    }
                }
            }.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f5547k = true;
        d.i.a.b.f.a(t.T_MS_MINUTE);
        reportNow("CZL-L1st");
        while (true) {
            d.i.a.b.f.a(7200000L);
            if (g()) {
                reportNow("CZL-LLP");
                d.i.a.b.f.a(t.T_MS_MINUTE);
                a("CZL-LSP");
            }
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void setCustomInfo(HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            m = hashMap;
        }
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void setEfficientDebug(boolean z) {
        this.f5541a = z;
    }

    @Override // com.pgl.sys.ces.out.ISdkLite
    public void setParams(String str, String str2) {
        if (str != null && str.length() > 0) {
            this.f5545e = str;
            a.meta(103, null, str);
        }
        if (str2 != null && str2.length() > 0) {
            this.f5546f = str2;
            a.meta(104, null, str2);
        }
        a("SP1");
        f();
        if (!isAlive() || !e()) {
            try {
                start();
            } catch (Throwable unused) {
            }
        }
    }
}
