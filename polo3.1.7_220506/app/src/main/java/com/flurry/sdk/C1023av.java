package com.flurry.sdk;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.telephony.CellSignalStrength;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.flurry.sdk.C1021au;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;

/* renamed from: com.flurry.sdk.av */
/* loaded from: classes.dex */
public class C1023av extends C1409m<C1021au> {
    public static long MINIMUM_REFRESH_INTERVAL = 3600000;

    /* renamed from: a */
    public boolean f2302a;

    /* renamed from: b */
    public boolean f2303b;

    /* renamed from: e */
    public C1021au.EnumC1022a f2305e;

    /* renamed from: m */
    public C1418q f2313m;

    /* renamed from: n */
    public BroadcastReceiver f2314n;

    /* renamed from: o */
    public ConnectivityManager.NetworkCallback f2315o;

    /* renamed from: p */
    public PhoneStateListener f2316p;

    /* renamed from: d */
    public boolean f2304d = false;

    /* renamed from: f */
    public String f2306f = null;

    /* renamed from: g */
    public String f2307g = null;

    /* renamed from: h */
    public String f2308h = null;

    /* renamed from: i */
    public String f2309i = null;

    /* renamed from: j */
    public String f2310j = null;

    /* renamed from: k */
    public String f2311k = null;

    /* renamed from: l */
    public int f2312l = -1;
    public AbstractC1416o<C1422r> mAppStateListener = new AbstractC1416o<C1422r>() { // from class: com.flurry.sdk.av.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1422r rVar) {
            if (rVar.f3214b == EnumC1417p.FOREGROUND) {
                C1023av.this.refresh();
            }
        }
    };

    public C1023av(C1418q qVar) {
        super("NetworkProvider");
        if (C1240fd.m19457c()) {
            m19832c();
            this.f2313m = qVar;
            this.f2313m.subscribe(this.mAppStateListener);
            return;
        }
        this.f2303b = true;
        this.f2305e = C1021au.EnumC1022a.NONE_OR_UNKNOWN;
    }

    public static String getCellularBand(int i) {
        switch (i) {
            case 1:
                return "2G - GPRS";
            case 2:
                return "2G - EDGE";
            case 3:
                return "3G - UMTS";
            case 4:
                return "2G - CDMA";
            case 5:
                return "3G - EVDO_0";
            case 6:
                return "3G - EVDO_A";
            case 7:
                return "2G - 1xRTT";
            case 8:
                return "3G - HSDPA";
            case 9:
                return "3G - HSUPA";
            case 10:
                return "3G - HSPA";
            case 11:
                return "2G - IDEN";
            case 12:
                return "3G - EVDO_B";
            case 13:
                return "4G - LTE";
            case 14:
                return "3G - EHRPD";
            case 15:
                return "3G - HSPAP";
            case 16:
                return "2G - GSM";
            case 17:
                return "3G - TD_SCDMA";
            case 18:
                return "4G - IWLAN";
            case 19:
            default:
                return "Unknown - ".concat(String.valueOf(i));
            case 20:
                return "5G - NR";
        }
    }

    @Override // com.flurry.sdk.C1409m
    public void destroy() {
        super.destroy();
        m19826f();
        C1418q qVar = this.f2313m;
        if (qVar != null) {
            qVar.unsubscribe(this.mAppStateListener);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void getCellularData(SignalStrength signalStrength) {
        TelephonyManager e = m19828e();
        String networkOperatorName = e.getNetworkOperatorName();
        String networkOperator = e.getNetworkOperator();
        String simOperator = e.getSimOperator();
        String simOperatorName = e.getSimOperatorName();
        String str = "";
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                CharSequence simCarrierIdName = e.getSimCarrierIdName();
                if (simCarrierIdName != null) {
                    str = simCarrierIdName.toString();
                }
            } catch (NoSuchMethodError unused) {
            }
        }
        int i = 0;
        try {
            if (Build.VERSION.SDK_INT < 24) {
                i = e.getNetworkType();
            } else if (C1240fd.m19456d()) {
                i = e.getDataNetworkType();
            } else if (Build.VERSION.SDK_INT < 29) {
                i = e.getNetworkType();
            }
        } catch (SecurityException unused2) {
        }
        String num = Integer.toString(i);
        int a = m19842a(signalStrength);
        if (!TextUtils.equals(this.f2306f, networkOperatorName) || !TextUtils.equals(this.f2307g, networkOperator) || !TextUtils.equals(this.f2308h, simOperator) || !TextUtils.equals(this.f2309i, str) || !TextUtils.equals(this.f2310j, simOperatorName) || !TextUtils.equals(this.f2311k, num) || this.f2312l != a) {
            C1150cy.m19609a(3, "NetworkProvider", "Cellular Name: " + networkOperatorName + ", Operator: " + networkOperator + ", Sim Operator: " + simOperator + ", Sim Id: " + str + ", Sim Name: " + simOperatorName + ", Band: " + num + ", Signal Strength: " + a);
            this.f2304d = true;
            this.f2306f = networkOperatorName;
            this.f2307g = networkOperator;
            this.f2308h = simOperator;
            this.f2309i = str;
            this.f2310j = simOperatorName;
            this.f2311k = num;
            this.f2312l = a;
        }
    }

    @RequiresApi(api = 21)
    public ConnectivityManager.NetworkCallback getNetworkCallback() {
        if (this.f2315o == null) {
            this.f2315o = new ConnectivityManager.NetworkCallback() { // from class: com.flurry.sdk.av.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(@NonNull Network network) {
                    C1023av.m19839a(C1023av.this, (SignalStrength) null);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(@NonNull Network network) {
                    C1023av.m19839a(C1023av.this, (SignalStrength) null);
                }
            };
        }
        return this.f2315o;
    }

    public BroadcastReceiver getNetworkChangeReceiver() {
        if (this.f2314n == null) {
            this.f2314n = new BroadcastReceiver() { // from class: com.flurry.sdk.av.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    C1023av.m19839a(C1023av.this, (SignalStrength) null);
                }
            };
        }
        return this.f2314n;
    }

    @SuppressLint({"MissingPermission"})
    public C1021au.EnumC1022a getNetworkType() {
        if (!C1240fd.m19457c()) {
            return C1021au.EnumC1022a.NONE_OR_UNKNOWN;
        }
        ConnectivityManager d = m19830d();
        if (d == null) {
            return C1021au.EnumC1022a.NONE_OR_UNKNOWN;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return getNetworkTypeM(d);
            }
            return getNetworkTypePreM(d);
        } catch (Throwable th) {
            C1150cy.m19609a(5, "NetworkProvider", "Failed to get Network type: " + th.toString());
            return C1021au.EnumC1022a.NONE_OR_UNKNOWN;
        }
    }

    @RequiresApi(api = 23)
    @SuppressLint({"MissingPermission"})
    public C1021au.EnumC1022a getNetworkTypeM(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return C1021au.EnumC1022a.NONE_OR_UNKNOWN;
        }
        if (networkCapabilities.hasTransport(1)) {
            return C1021au.EnumC1022a.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return C1021au.EnumC1022a.CELL;
        }
        return C1021au.EnumC1022a.NETWORK_AVAILABLE;
    }

    @SuppressLint({"MissingPermission"})
    public C1021au.EnumC1022a getNetworkTypePreM(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return C1021au.EnumC1022a.NONE_OR_UNKNOWN;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type == 1) {
                return C1021au.EnumC1022a.WIFI;
            }
            if (!(type == 2 || type == 3 || type == 4 || type == 5)) {
                if (type != 8) {
                    return C1021au.EnumC1022a.NETWORK_AVAILABLE;
                }
                return C1021au.EnumC1022a.NONE_OR_UNKNOWN;
            }
        }
        return C1021au.EnumC1022a.CELL;
    }

    public PhoneStateListener getPhoneStateListener() {
        if (this.f2316p == null) {
            try {
                if (Looper.myLooper() == null) {
                    Looper.prepare();
                    Looper.loop();
                }
                this.f2316p = new PhoneStateListener() { // from class: com.flurry.sdk.av.4

                    /* renamed from: b */
                    public long f2321b;

                    @Override // android.telephony.PhoneStateListener
                    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                        super.onSignalStrengthsChanged(signalStrength);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - this.f2321b > C1023av.MINIMUM_REFRESH_INTERVAL) {
                            this.f2321b = currentTimeMillis;
                            C1023av.m19839a(C1023av.this, signalStrength);
                        }
                    }
                };
            } catch (Throwable th) {
                C1150cy.m19609a(5, "NetworkProvider", "Failed to initialize PhoneStateListener: " + th.toString());
            }
        }
        return this.f2316p;
    }

    public boolean isNetworkEnabled() {
        return this.f2303b;
    }

    @Override // com.flurry.sdk.C1409m
    public void refresh() {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.av.8
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                boolean b = C1023av.this.m19835b();
                C1021au.EnumC1022a networkType = C1023av.this.getNetworkType();
                if (C1023av.this.f2303b != b || C1023av.this.f2305e != networkType || C1023av.this.f2304d) {
                    C1023av.this.f2303b = b;
                    C1023av.this.f2305e = networkType;
                    C1023av.this.f2304d = false;
                    C1023av avVar = C1023av.this;
                    avVar.notifyObservers(new C1021au(avVar.getNetworkType(), C1023av.this.f2303b, C1023av.this.f2306f, C1023av.this.f2307g, C1023av.this.f2308h, C1023av.this.f2309i, C1023av.this.f2310j, C1023av.this.f2311k, C1023av.this.f2312l));
                }
            }
        });
    }

    @Override // com.flurry.sdk.C1409m
    public void subscribe(AbstractC1416o<C1021au> oVar) {
        super.subscribe(oVar);
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.av.7
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1023av avVar = C1023av.this;
                avVar.f2303b = avVar.m19835b();
                C1023av avVar2 = C1023av.this;
                avVar2.f2305e = avVar2.getNetworkType();
                C1023av avVar3 = C1023av.this;
                avVar3.notifyObservers(new C1021au(avVar3.f2305e, C1023av.this.f2303b, C1023av.this.f2306f, C1023av.this.f2307g, C1023av.this.f2308h, C1023av.this.f2309i, C1023av.this.f2310j, C1023av.this.f2311k, C1023av.this.f2312l));
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: c */
    private synchronized void m19832c() {
        if (!this.f2302a) {
            this.f2303b = m19835b();
            this.f2305e = getNetworkType();
            if (Build.VERSION.SDK_INT >= 29) {
                runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.av.6
                    @Override // com.flurry.sdk.AbstractRunnableC1204eb
                    /* renamed from: a */
                    public final void mo19295a() throws Exception {
                        C1023av.m19830d().registerNetworkCallback(new NetworkRequest.Builder().build(), C1023av.this.getNetworkCallback());
                    }
                });
            } else {
                C1038b.m19815a().registerReceiver(getNetworkChangeReceiver(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            m19828e().listen(getPhoneStateListener(), 256);
            this.f2302a = true;
        }
    }

    /* renamed from: d */
    public static ConnectivityManager m19830d() {
        return (ConnectivityManager) C1038b.m19815a().getSystemService("connectivity");
    }

    /* renamed from: e */
    public static TelephonyManager m19828e() {
        return (TelephonyManager) C1038b.m19815a().getSystemService("phone");
    }

    /* renamed from: f */
    private synchronized void m19826f() {
        if (this.f2302a) {
            if (this.f2315o != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    m19830d().unregisterNetworkCallback(this.f2315o);
                }
                this.f2315o = null;
            }
            if (this.f2314n != null) {
                C1038b.m19815a().unregisterReceiver(this.f2314n);
                this.f2314n = null;
            }
            if (this.f2316p != null) {
                m19828e().listen(this.f2316p, 0);
                this.f2316p = null;
            }
            this.f2302a = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public boolean m19835b() {
        if (!C1240fd.m19457c()) {
            return true;
        }
        ConnectivityManager d = m19830d();
        if (d == null) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return getNetworkTypeM(d) != C1021au.EnumC1022a.NONE_OR_UNKNOWN;
            }
            NetworkInfo activeNetworkInfo = d.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable th) {
            C1150cy.m19609a(5, "NetworkProvider", "Failed to get Network status: " + th.toString());
            return false;
        }
    }

    /* renamed from: a */
    private int m19842a(SignalStrength signalStrength) {
        if (signalStrength == null) {
            return this.f2312l;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                for (CellSignalStrength cellSignalStrength : signalStrength.getCellSignalStrengths()) {
                    int dbm = cellSignalStrength.getDbm();
                    if (dbm != Integer.MAX_VALUE) {
                        return dbm;
                    }
                }
            } catch (NoSuchMethodError unused) {
            }
        }
        char c = 0;
        try {
            return ((Integer) signalStrength.getClass().getMethod("getDbm", new Class[0]).invoke(signalStrength, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            if (signalStrength.isGsm()) {
                int a = m19841a(signalStrength, "getLteDbm", "rsrp", 9);
                if (a != Integer.MAX_VALUE) {
                    return a;
                }
                int a2 = m19841a(signalStrength, "getTdScdmaDbm", "mTdscdma", 14);
                if (a2 <= -25 && a2 != Integer.MAX_VALUE) {
                    if (a2 >= -49) {
                        c = 4;
                    } else if (a2 >= -73) {
                        c = 3;
                    } else if (a2 >= -97) {
                        c = 2;
                    } else if (a2 >= -110) {
                        c = 1;
                    }
                }
                if (c != 0) {
                    return a2;
                }
                int a3 = m19841a(signalStrength, "getWcdmaDbm", "mWcdma", 17);
                if (a3 != Integer.MAX_VALUE) {
                    return a3;
                }
                int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                if ((gsmSignalStrength == 99 ? -1 : gsmSignalStrength) != -1) {
                    return (gsmSignalStrength * 2) - 113;
                }
                return -1;
            }
            int cdmaDbm = signalStrength.getCdmaDbm();
            int evdoDbm = signalStrength.getEvdoDbm();
            return (evdoDbm != -120 && (cdmaDbm == -120 || cdmaDbm >= evdoDbm)) ? evdoDbm : cdmaDbm;
        }
    }

    /* renamed from: a */
    public static int m19841a(SignalStrength signalStrength, String str, String str2, int i) {
        int i2;
        try {
            i2 = ((Integer) signalStrength.getClass().getMethod(str, new Class[0]).invoke(signalStrength, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            i2 = Integer.MAX_VALUE;
        }
        if (i2 == Integer.MAX_VALUE) {
            String signalStrength2 = signalStrength.toString();
            int indexOf = signalStrength2.indexOf(str2 + "=");
            if (indexOf != -1) {
                Scanner scanner = new Scanner(signalStrength2.substring(indexOf + str2.length() + 1));
                if (scanner.hasNextInt() && (i2 = scanner.nextInt()) == 99) {
                    i2 = Integer.MAX_VALUE;
                }
            }
        }
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        String[] split = signalStrength.toString().split(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (split.length <= i) {
            return i2;
        }
        try {
            int parseInt = Integer.parseInt(split[i]);
            if (parseInt == 99) {
                return Integer.MAX_VALUE;
            }
            return parseInt;
        } catch (NumberFormatException unused2) {
            return i2;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m19839a(C1023av avVar, final SignalStrength signalStrength) {
        avVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.av.5
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1023av.this.getCellularData(signalStrength);
                C1023av.this.refresh();
            }
        });
    }
}
