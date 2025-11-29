package com.duoduo.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.duoduo.dj.App;
import com.duoduo.util.w;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.e.b.f.l;
import i.b.a.c;

/* loaded from: classes.dex */
public class NetworkStateUtil extends BroadcastReceiver {
    public static final int OPERATOR_CMCC = 1;
    public static final int OPERATOR_CT = 3;
    public static final int OPERATOR_CUCC = 2;
    public static final int OPERATOR_UNKNOWN = 0;
    public static final int TYPE_2G = 1;
    public static final int TYPE_3G = 2;
    public static final int TYPE_4G = 3;
    public static final int TYPE_UNKNOWN = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f4752a;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f4755d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile boolean f4756e;

    /* renamed from: f  reason: collision with root package name */
    private static volatile boolean f4757f;

    /* renamed from: g  reason: collision with root package name */
    private static volatile int f4758g;

    /* renamed from: h  reason: collision with root package name */
    private static volatile String f4759h;

    /* renamed from: i  reason: collision with root package name */
    private static volatile int f4760i;

    /* renamed from: b  reason: collision with root package name */
    private static final int[][] f4753b = {new int[]{0, 0}, new int[]{1, 2}, new int[]{1, 1}, new int[]{2, 2}, new int[]{1, 3}, new int[]{2, 3}, new int[]{2, 3}, new int[]{0, 0}, new int[]{2, 2}, new int[]{0, 0}, new int[]{0, 0}, new int[]{0, 0}, new int[]{2, 3}, new int[]{3, 0}, new int[]{0, 0}, new int[]{0, 0}};

    /* renamed from: c  reason: collision with root package name */
    private static NetworkStateUtil f4754c = new NetworkStateUtil();

    /* renamed from: j  reason: collision with root package name */
    private static volatile String f4761j = m3868("燿틫딾ﾚ").intern();

    /* renamed from: k  reason: collision with root package name */
    private static String f4762k = m3868("燿틡딤ﾈ燞틶딻ﾬ燅틥딤ﾚ燤티딹ﾓ").intern();

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f4763a;

        a(Context context) {
            this.f4763a = context;
        }

        /* renamed from: ًًًٌٌٌٍََُِِِِّّْٖٟٟٖٕٟٖ٘٘ٛٞٗ٘ٙٞٚٛٙٛٞٓٞٔ  reason: not valid java name and contains not printable characters */
        private static String m3869(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1482));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44356));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29191));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍََُُُّّّٟٕٟٗٙٚٛٗٞٔٛٔٚٓٝٙٔٝٓٙٓ٘ٚٙٝٛ  reason: not valid java name and contains not printable characters */
        private static int m3870(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1445901714;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duoduo.util.v0.a.c(NetworkStateUtil.f4762k, m3869("ք괡牳ﾈ֥괶牬\uffdf֙괰牦ﾋ֯굤牄ﾗ֫괪牠ﾚ֮").intern());
            boolean z = NetworkStateUtil.f4756e;
            boolean z2 = NetworkStateUtil.f4757f;
            NetworkStateUtil.a(this.f4763a);
            if (z != NetworkStateUtil.f4756e || z2 != NetworkStateUtil.f4757f) {
                c.e().c(new l(NetworkStateUtil.f4756e, NetworkStateUtil.f4757f));
            }
        }
    }

    static {
        String intern = m3868("燤틊딛ﾱ燾틓딞").intern();
        f4752a = new String[]{intern, m3868("熃틃").intern(), m3868("熂틃").intern(), m3868("熅틃").intern()};
        f4759h = intern;
    }

    public static String d() {
        return f4761j;
    }

    public static int e() {
        return f4758g;
    }

    public static String f() {
        return f4759h;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.app.Application, com.duoduo.dj.App] */
    public static String g() {
        try {
            String subscriberId = ((TelephonyManager) App.d().getSystemService(m3868("燁틬딿ﾑ燔").intern())).getSubscriberId();
            if (k0.e(subscriberId)) {
                return m3868("᚛ꕡ").intern();
            }
            if (!subscriberId.startsWith(m3868("熅튲땠ￏ熁").intern()) && !subscriberId.startsWith(m3868("熅튲땠ￏ熃").intern()) && !subscriberId.startsWith(m3868("熅튲땠ￏ熆").intern())) {
                if (!subscriberId.startsWith(m3868("熅튲땠ￏ熀").intern()) && !subscriberId.startsWith(m3868("熅튲땠ￏ熇").intern())) {
                    return (subscriberId.startsWith(m3868("熅튲땠ￏ熂").intern()) || subscriberId.startsWith(m3868("熅튲땠ￏ熄").intern()) || subscriberId.startsWith(m3868("熅튲땠ￏ熈").intern()) || subscriberId.startsWith(m3868("熅튲땠ￎ熀").intern())) ? m3868("㾜葹쁥뀞").intern() : subscriberId;
                }
                return m3868("㾜葹㔄濥").intern();
            }
            return m3868("㾜葹첫굗").intern();
        } catch (Exception e2) {
            e2.printStackTrace();
            return m3868("燤틪딻ﾑ燞틳딾").intern();
        }
    }

    public static int h() {
        return f4760i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.app.Application, com.duoduo.dj.App] */
    public static void i() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m3868("燐틪딴ﾍ燞틭딴\uffd1營틡딤\uffd1燒틫딾ﾑ熟틇딟ﾱ燿틁딓ﾫ燸틒딙ﾫ燨틛딓ﾷ燰틊딗ﾺ").intern());
        try {
            StubApp.getOrigApplicationContext(App.d().getApplicationContext()).registerReceiver(f4754c, intentFilter);
            f4755d = true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a(StubApp.getOrigApplicationContext(App.d().getApplicationContext()));
    }

    public static boolean j() {
        return l() && e() == 2;
    }

    public static boolean k() {
        return l() && e() == 3;
    }

    public static boolean l() {
        return f4756e;
    }

    public static boolean m() {
        return l() && !o();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static boolean n() {
        a(StubApp.getOrigApplicationContext(App.d().getApplicationContext()));
        return f4756e;
    }

    public static boolean o() {
        return l() && f4757f;
    }

    public static boolean p() {
        return o() || j();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Application, com.duoduo.dj.App] */
    public static void q() {
        if (f4755d) {
            try {
                StubApp.getOrigApplicationContext(App.d().getApplicationContext()).unregisterReceiver(f4754c);
            } catch (Exception unused) {
            }
            f4755d = false;
        }
    }

    /* renamed from: ًًًًٍٍُُُِِْْْٕٟٖٕٕٟٜٓٙٚٗٞٔٓٓٛٞٗٝٛٓٛٔ٘ٙ٘  reason: not valid java name and contains not printable characters */
    private static int m3867(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 476234761;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍَََََُُِّْٟٖٕٜٖٕٔٛٚ٘ٚٔٚٝٔٛ٘ٔٙٙٛٗٓ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m3868(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29105));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53892));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46416));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        w.a(w.b.NORMAL, new a(context));
    }

    public static void a(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(m3868("燒틫딾ﾑ燔틧딤ﾖ燇틭딤ﾆ").intern());
        if (connectivityManager != null) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z = false;
            boolean z2 = true;
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                z2 = false;
            } else {
                f4761j = activeNetworkInfo.getTypeName();
                if (activeNetworkInfo.getType() == 1) {
                    f4759h = m3868("燦틍딖ﾶ").intern();
                    z = true;
                } else if (activeNetworkInfo.getType() == 0) {
                    int subtype = activeNetworkInfo.getSubtype();
                    if (subtype < f4753b.length) {
                        f4761j = activeNetworkInfo.getExtraInfo();
                        int[][] iArr = f4753b;
                        f4758g = iArr[subtype][0];
                        f4760i = iArr[subtype][1];
                        f4759h = f4752a[f4758g];
                    } else {
                        f4758g = 2;
                        f4759h = m3868("熂틃").intern();
                    }
                } else {
                    f4759h = m3868("燤틊딛ﾱ燾틓딞").intern();
                }
            }
            f4756e = z2;
            f4757f = z;
        }
    }
}
