package com.kuaishou.weapon.p0;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Process;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.receiver.WeaponRECE;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class WeaponHI {
    public static String cookieData = "";
    public static String encryENV = "";
    public static String hostVersionName = "";
    public static int ii = 0;
    public static List<Integer> isList = null;
    public static Context mContext = null;
    public static IWeaponInitParams mParams = null;
    public static String sChannel = "";
    public static String sKDeviceId = "";
    public static String sKSAppkey = "";
    public static String sKSSdkver = "";
    public static String sKSSecKey = "";
    public static String sUserId = "";
    public static String skProductName = "";

    /* renamed from: com.kuaishou.weapon.p0.WeaponHI$ʻ */
    /* loaded from: classes6.dex */
    public static class RunnableC0058 implements Runnable {

        /* renamed from: ʻ */
        public final /* synthetic */ boolean f0;

        public RunnableC0058(boolean z) {
            this.f0 = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = WeaponHI.mContext;
            if (context != null) {
                C0145 m1703 = C0145.m1703(context);
                boolean z = this.f0;
                if (!z) {
                    m1703.m1715("a1_p_s_p_s_c_b", Boolean.valueOf(z));
                } else if (m1703.m1722("a1_p_s_p_s_c_b")) {
                } else {
                    m1703.m1715("a1_p_s_p_s_c_b", Boolean.valueOf(this.f0));
                    try {
                        if (C0145.m1703(WeaponHI.mContext).m1716(C0145.f278, 1) != 1) {
                            return;
                        }
                        C0139.m1695(WeaponHI.mContext).m1696(103);
                        C0141.m1698(WeaponHI.mContext).m1699(103);
                        C0137.m1692(WeaponHI.mContext).m1693(103, 0);
                        C0133.m1686(WeaponHI.mContext).m1687(103);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* renamed from: com.kuaishou.weapon.p0.WeaponHI$ʼ */
    /* loaded from: classes6.dex */
    public static class RunnableC0059 implements Runnable {

        /* renamed from: ʻ */
        public final /* synthetic */ IWeaponInitParams f1;

        public RunnableC0059(IWeaponInitParams iWeaponInitParams) {
            this.f1 = iWeaponInitParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String m1506 = C0079.m1506(Process.myPid());
                if (!TextUtils.isEmpty(m1506) && m1506.contains(":")) {
                    return;
                }
                if (!TextUtils.isEmpty(m1506) && !m1506.equals(WeaponHI.mContext.getPackageName())) {
                    return;
                }
                WeaponHI.mParams = this.f1;
                WeaponHI.sKSAppkey = this.f1.getAppKey();
                WeaponHI.sKSSecKey = this.f1.getSecKey();
                WeaponHI.sKSSdkver = "5.0.0";
                WeaponHI.hostVersionName = C0204.m2205(WeaponHI.mContext);
                WeaponHI.sKDeviceId = this.f1.getDeviceId();
                WeaponHI.skProductName = this.f1.getProductName();
                WeaponHI.sUserId = this.f1.getUserId();
                WeaponHI.sChannel = this.f1.getChannel();
                WeaponHI.cookieData = C0204.m2195(WeaponHI.mContext);
                try {
                    C0145 m1703 = C0145.m1703(WeaponHI.mContext);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C0171.f403, C0104.m1565());
                    jSONObject.put(C0171.f424, C0104.m1563(WeaponHI.mContext));
                    jSONObject.put("a", C0204.m2205(WeaponHI.mContext));
                    jSONObject.put("p", C0204.m2206(WeaponHI.mContext));
                    jSONObject.put("s", "5.0.0");
                    jSONObject.put(C0171.f410, TextUtils.isEmpty(m1703.m1735(C0145.f298)) ? 1 : 0);
                    WeaponHI.encryENV = new C0068(WeaponHI.mContext).m1464(jSONObject.toString());
                    String m1735 = m1703.m1735(C0145.f322);
                    if (!TextUtils.isEmpty(m1735)) {
                        WeaponHI.isList = Arrays.asList(m1735.split("\\|"));
                        WeaponHI.ii = m1703.m1716(C0145.f324, 5);
                    }
                } catch (Throwable unused) {
                }
                WeaponHI.init(WeaponHI.sKSAppkey, WeaponHI.sKSSecKey, this.f1.getPrivacySwitch());
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: com.kuaishou.weapon.p0.WeaponHI$ʽ */
    /* loaded from: classes6.dex */
    public static class RunnableC0060 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                C0163 m1806 = C0163.m1806(WeaponHI.mContext);
                if (m1806 == null) {
                    return;
                }
                m1806.m1810();
            } catch (Exception unused) {
            }
        }
    }

    public static void iD() {
        try {
            iP(mContext);
            WeaponRECE weaponRECE = new WeaponRECE();
            Application application = null;
            Context context = mContext;
            if (context instanceof Application) {
                application = (Application) context;
            }
            if (application != null) {
                IntentFilter intentFilter = new IntentFilter(C0074.f35);
                intentFilter.addDataScheme("env");
                application.registerReceiver(weaponRECE, intentFilter);
            }
        } catch (Throwable unused) {
        }
        try {
            C0139.m1695(mContext).m1696(100);
            C0131.m1683(mContext).m1684(100);
            C0141.m1698(mContext).m1699(100);
            C0137.m1692(mContext).m1693(100, 0);
            C0133.m1686(mContext).m1687(100);
            C0135.m1689(mContext).m1690();
            C0143.m1701(mContext).m1702();
        } catch (Exception unused2) {
        }
    }

    public static void iP(Context context) {
        try {
            C0145 m1703 = C0145.m1703(context);
            long m1724 = m1703.m1724();
            long currentTimeMillis = (System.currentTimeMillis() - m1724) - (m1703.m1716(C0145.f300, 12) * C0215.f623);
            if (m1724 >= 1 && currentTimeMillis <= 0) {
                return;
            }
            C0129.m1680().m1681(new RunnableC0127(context));
        } catch (Throwable unused) {
        }
    }

    public static void init(Context context, IWeaponInitParams iWeaponInitParams) {
        try {
            mContext = context.getApplicationContext();
            C0129.m1680().m1681(new RunnableC0059(iWeaponInitParams));
        } catch (Throwable unused) {
        }
    }

    public static void init(String str, String str2, boolean z) {
        try {
            C0145.m1703(mContext).m1715("a1_p_s_p_s", Boolean.valueOf(z));
            C0129.m1680();
            C0081.m1519(mContext);
            C0080.m1510(mContext);
        } catch (Exception unused) {
        }
        C0129.m1680().m1681(new RunnableC0060());
    }

    public static void setPS(boolean z) {
        try {
            C0129.m1680().m1681(new RunnableC0058(z));
        } catch (Exception unused) {
        }
    }
}
