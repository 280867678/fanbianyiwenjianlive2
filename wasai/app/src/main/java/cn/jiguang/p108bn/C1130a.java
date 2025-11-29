package cn.jiguang.p108bn;

import android.content.Context;
import android.os.Build;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p119i.C1199a;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.imsdk.BaseConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.jiguang.bn.a */
/* loaded from: classes.dex */
public class C1130a {

    /* renamed from: t */
    private static volatile C1130a f5934t;

    /* renamed from: u */
    private static final Object f5935u = new Object();

    /* renamed from: v */
    private static String f5936v;

    /* renamed from: a */
    public String f5937a;

    /* renamed from: b */
    public String f5938b;

    /* renamed from: c */
    public String f5939c;

    /* renamed from: d */
    public String f5940d;

    /* renamed from: e */
    public String f5941e;

    /* renamed from: f */
    public String f5942f;

    /* renamed from: g */
    public int f5943g;

    /* renamed from: h */
    public String f5944h;

    /* renamed from: i */
    public String f5945i;

    /* renamed from: j */
    public String f5946j;

    /* renamed from: k */
    public String f5947k;

    /* renamed from: l */
    public String f5948l;

    /* renamed from: m */
    public String f5949m;

    /* renamed from: n */
    public String f5950n;

    /* renamed from: o */
    public String f5951o;

    /* renamed from: p */
    public String f5952p;

    /* renamed from: q */
    public String f5953q;

    /* renamed from: r */
    public String f5954r;

    /* renamed from: s */
    private transient AtomicBoolean f5955s = new AtomicBoolean(false);

    private C1130a(Context context) {
        m19825b(context);
    }

    /* renamed from: a */
    public static C1130a m19827a(Context context) {
        if (f5934t == null) {
            synchronized (f5935u) {
                if (f5934t == null) {
                    f5934t = new C1130a(context);
                }
            }
        }
        return f5934t;
    }

    /* renamed from: a */
    private String m19826a(String str) {
        if (str != null) {
            return str.trim();
        }
        return null;
    }

    /* renamed from: b */
    private void m19825b(Context context) {
        if (!this.f5955s.get() && context != null) {
            this.f5938b = m19826a(Build.VERSION.RELEASE) + "," + Build.VERSION.SDK_INT;
            if (C1199a.m19304a().m19303a(2009)) {
                this.f5939c = m19826a(Build.MODEL);
            }
            if (C1199a.m19304a().m19303a(2001)) {
                this.f5940d = C1180a.m19490b(context, "gsm.version.baseband", "baseband");
            }
            if (C1199a.m19304a().m19303a(2008)) {
                this.f5948l = m19826a(Build.MANUFACTURER);
            }
            if (C1199a.m19304a().m19303a(2002)) {
                this.f5950n = m19826a(Build.BRAND);
            }
            if (C1199a.m19304a().m19303a(GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP)) {
                this.f5944h = C1180a.m19482f(context);
            }
            if (C1199a.m19304a().m19303a(2000)) {
                this.f5945i = C1180a.m19476i(context);
            }
            this.f5946j = " ";
            if (!JConstants.isAndroidQ(context, false, "won't get serial") && C1199a.m19304a().m19303a(GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE)) {
                this.f5946j = Build.SERIAL;
            }
            this.f5941e = m19826a(Build.DEVICE);
            this.f5947k = m19826a(Build.PRODUCT);
            this.f5949m = m19826a(Build.FINGERPRINT);
            this.f5937a = m19824c(context);
            this.f5942f = C1170a.m19586g(context);
            this.f5943g = C1180a.m19484e(context) ? 1 : 0;
            this.f5951o = C1180a.m19481f(context, "");
            Object a = C1102e.m19972a(context, "get_imei", null);
            if (a instanceof String) {
                this.f5952p = (String) a;
            }
            this.f5953q = Build.VERSION.SDK_INT + "";
            this.f5954r = context.getApplicationInfo().targetSdkVersion + "";
            this.f5955s.set(true);
        }
    }

    /* renamed from: c */
    private static String m19824c(Context context) {
        if (f5936v == null) {
            try {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                if (str.length() > 30) {
                    str = str.substring(0, 30);
                }
                f5936v = str;
            } catch (Throwable unused) {
                C1037c.m20342d(BaseConstants.DEVICE_INFO, "NO versionName defined in manifest.");
            }
        }
        String str2 = f5936v;
        return str2 == null ? "" : str2;
    }
}
