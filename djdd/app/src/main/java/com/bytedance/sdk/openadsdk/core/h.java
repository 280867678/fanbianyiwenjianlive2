package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.ali.auth.third.login.LoginConstants;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.TTDownloadEventLogger;
import com.bytedance.sdk.openadsdk.TTGlobalAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTSecAbs;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.a;
import com.bytedance.sdk.openadsdk.utils.f;
import com.bytedance.sdk.openadsdk.utils.w;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: GlobalInfo.java */
/* loaded from: classes.dex */
public class h {
    private static final h r = new h();
    private static TTCustomController u = new TTCustomController() { // from class: com.bytedance.sdk.openadsdk.core.h.1
        /* renamed from: ًٌٍٍٍٍََُُّّّْْٟٜٕٕٜٜٟٖٜٖٙٝٝٔ٘٘ٗٚ٘ٝٞٞٚٙٔ  reason: not valid java name and contains not printable characters */
        private static String m1377(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45767));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59342));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33541));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍَُُُِِّْْْٜٟٟٖٜٕٟٖٖٕٗ٘٘ٗٝٗٔٛٛٗٓٓٔٝ  reason: not valid java name and contains not printable characters */
        private static int m1378(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1655512937);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    };
    @g0

    /* renamed from: a  reason: collision with root package name */
    private String f2173a;
    @g0

    /* renamed from: b  reason: collision with root package name */
    private String f2174b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2175c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private String f2176d;
    @h0

    /* renamed from: e  reason: collision with root package name */
    private String f2177e;

    /* renamed from: i  reason: collision with root package name */
    private TTGlobalAppDownloadListener f2181i;
    private TTDownloadEventLogger n;
    private TTSecAbs o;
    private String[] p;
    private TTCustomController q;
    private c s;
    private com.bytedance.sdk.openadsdk.core.h.c t;

    /* renamed from: f  reason: collision with root package name */
    private int f2178f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2179g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2180h = false;

    /* renamed from: j  reason: collision with root package name */
    private final Set<Integer> f2182j = Collections.synchronizedSet(new HashSet());

    /* renamed from: k  reason: collision with root package name */
    private boolean f2183k = false;
    private Bitmap l = null;
    private a m = new a();

    private h() {
        com.bytedance.sdk.openadsdk.h.g.a.a(n.a());
        this.f2182j.add(4);
        Context a2 = n.a();
        if (a2 instanceof Application) {
            ((Application) a2).registerActivityLifecycleCallbacks(this.m);
        } else if (a2 != null && StubApp.getOrigApplicationContext(a2.getApplicationContext()) != null) {
            ((Application) StubApp.getOrigApplicationContext(a2.getApplicationContext())).registerActivityLifecycleCallbacks(this.m);
        }
    }

    public static h b() {
        return r;
    }

    public boolean a() {
        return this.m.a();
    }

    @g0
    public TTCustomController c() {
        TTCustomController tTCustomController = this.q;
        return tTCustomController == null ? u : tTCustomController;
    }

    @g0
    public String d() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", LoginConstants.APP_ID, (String) null);
        }
        return this.f2173a;
    }

    @g0
    public String e() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "name", (String) null);
        }
        return this.f2174b;
    }

    public boolean f() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_paid", false);
        }
        return this.f2175c;
    }

    @h0
    public String g() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "keywords", (String) null);
        }
        return this.f2176d;
    }

    @h0
    public String h() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "extra_data", (String) null);
        }
        return this.f2177e;
    }

    public int i() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "title_bar_theme", 0);
        }
        return this.f2178f;
    }

    public boolean j() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "allow_show_notify", true);
        }
        return this.f2179g;
    }

    public boolean k() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "allow_lp_when_screen_lock", false);
        }
        return this.f2180h;
    }

    public TTDownloadEventLogger l() {
        return this.n;
    }

    public TTSecAbs m() {
        return this.o;
    }

    public void n() {
        e(this.f2173a);
        f(this.f2174b);
    }

    public c o() {
        if (this.s == null) {
            this.s = new c(10, 8);
        }
        return this.s;
    }

    public com.bytedance.sdk.openadsdk.core.h.c p() {
        if (this.t == null) {
            this.t = new com.bytedance.sdk.openadsdk.core.h.c(10, 8);
        }
        return this.t;
    }

    public boolean q() {
        if (b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_use_texture", false);
        }
        return this.f2183k;
    }

    public Bitmap r() {
        if (b.b()) {
            return f.a(com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "pause_icon", (String) null));
        }
        return this.l;
    }

    public String[] s() {
        if (b.b()) {
            String b2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "need_clear_task_reset", (String) null);
            if (!TextUtils.isEmpty(b2)) {
                return b2.split(",");
            }
        }
        return this.p;
    }

    public boolean a(Activity activity) {
        return this.m.a(activity);
    }

    public void b(@g0 String str) {
        f(str);
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "name", str);
        }
        this.f2174b = str;
    }

    public void c(@h0 String str) {
        g(str);
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "keywords", str);
        }
        this.f2176d = str;
    }

    public void a(TTCustomController tTCustomController) {
        this.q = tTCustomController;
    }

    private static void e(String str) {
        w.a(str, "appid不能为空");
    }

    private static void f(String str) {
        w.a(str, "name不能为空");
    }

    private static void g(String str) {
        if (!TextUtils.isEmpty(str)) {
            w.a(str.length() <= 1000, "keyword超长, 最长为1000");
        }
    }

    private static void h(String str) {
        if (!TextUtils.isEmpty(str)) {
            w.a(str.length() <= 1000, "data超长, 最长为1000");
        }
    }

    public void a(@g0 String str) {
        e(str);
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", LoginConstants.APP_ID, str);
        }
        this.f2173a = str;
    }

    public void d(@h0 String str) {
        h(str);
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "extra_data", str);
        }
        this.f2177e = str;
    }

    public void b(boolean z) {
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "allow_show_notify", Boolean.valueOf(z));
        }
        this.f2179g = z;
    }

    public void c(boolean z) {
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "allow_lp_when_screen_lock", Boolean.valueOf(z));
        }
        this.f2180h = z;
    }

    public void a(boolean z) {
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_paid", Boolean.valueOf(z));
        }
        this.f2175c = z;
    }

    public void d(boolean z) {
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_use_texture", Boolean.valueOf(z));
        }
        this.f2183k = z;
    }

    public boolean b(int i2) {
        if (!b.b()) {
            return this.f2182j.contains(Integer.valueOf(i2));
        }
        String b2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "network_state", (String) null);
        if (!TextUtils.isEmpty(b2)) {
            String[] split = b2.split(",");
            if (split.length > 0) {
                for (String str : split) {
                    if (!TextUtils.isEmpty(str) && String.valueOf(i2).equals(str)) {
                        return true;
                    }
                }
            }
        } else if (i2 == 4) {
            return true;
        }
        return false;
    }

    public void a(int i2) {
        if (b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "title_bar_theme", Integer.valueOf(i2));
        }
        this.f2178f = i2;
    }

    public void a(TTGlobalAppDownloadListener tTGlobalAppDownloadListener) {
        this.f2181i = tTGlobalAppDownloadListener;
    }

    public void a(TTDownloadEventLogger tTDownloadEventLogger) {
        this.n = tTDownloadEventLogger;
    }

    public void a(TTSecAbs tTSecAbs) {
        this.o = tTSecAbs;
    }

    public void a(int... iArr) {
        if (iArr != null) {
            try {
                this.f2182j.clear();
                for (int i2 : iArr) {
                    this.f2182j.add(Integer.valueOf(i2));
                }
                if (b.b() && !this.f2182j.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    for (Integer num : this.f2182j) {
                        sb.append(num);
                        sb.append(",");
                    }
                    com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "network_state", sb.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void a(Bitmap bitmap) {
        if (b.b()) {
            String a2 = f.a(bitmap);
            if (!TextUtils.isEmpty(a2)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "pause_icon", a2);
            }
        }
        this.l = bitmap;
    }

    public void a(String[] strArr) {
        if (b.b() && strArr != null && strArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    i2++;
                    if (i2 > 0) {
                        sb.append(",");
                    }
                    sb.append(str);
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "need_clear_task_reset", sb2);
            }
        }
        this.p = strArr;
    }
}
