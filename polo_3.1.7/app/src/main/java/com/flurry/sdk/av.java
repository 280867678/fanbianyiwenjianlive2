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
import com.flurry.sdk.au;
import com.slzhibo.library.utils.ConstantUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;

/* loaded from: classes.dex */
public class av extends m<au> {
    public static long MINIMUM_REFRESH_INTERVAL = 3600000;

    /* renamed from: a  reason: collision with root package name */
    public boolean f1541a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1542b;

    /* renamed from: e  reason: collision with root package name */
    public au.a f1544e;
    public q m;
    public BroadcastReceiver n;
    public ConnectivityManager.NetworkCallback o;
    public PhoneStateListener p;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1543d = false;

    /* renamed from: f  reason: collision with root package name */
    public String f1545f = null;

    /* renamed from: g  reason: collision with root package name */
    public String f1546g = null;

    /* renamed from: h  reason: collision with root package name */
    public String f1547h = null;

    /* renamed from: i  reason: collision with root package name */
    public String f1548i = null;
    public String j = null;
    public String k = null;
    public int l = -1;
    public o<r> mAppStateListener = new o<r>() { // from class: com.flurry.sdk.av.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(r rVar) {
            if (rVar.f2346b == p.FOREGROUND) {
                av.this.refresh();
            }
        }
    };

    public av(q qVar) {
        super("NetworkProvider");
        if (fd.c()) {
            c();
            this.m = qVar;
            this.m.subscribe(this.mAppStateListener);
            return;
        }
        this.f1542b = true;
        this.f1544e = au.a.NONE_OR_UNKNOWN;
    }

    public static String getCellularBand(int i2) {
        switch (i2) {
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
                return "Unknown - ".concat(String.valueOf(i2));
            case 20:
                return "5G - NR";
        }
    }

    @Override // com.flurry.sdk.m
    public void destroy() {
        super.destroy();
        f();
        q qVar = this.m;
        if (qVar != null) {
            qVar.unsubscribe(this.mAppStateListener);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void getCellularData(SignalStrength signalStrength) {
        TelephonyManager e2 = e();
        String networkOperatorName = e2.getNetworkOperatorName();
        String networkOperator = e2.getNetworkOperator();
        String simOperator = e2.getSimOperator();
        String simOperatorName = e2.getSimOperatorName();
        String str = "";
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                CharSequence simCarrierIdName = e2.getSimCarrierIdName();
                if (simCarrierIdName != null) {
                    str = simCarrierIdName.toString();
                }
            } catch (NoSuchMethodError unused) {
            }
        }
        int i2 = 0;
        try {
            if (Build.VERSION.SDK_INT < 24) {
                i2 = e2.getNetworkType();
            } else if (fd.d()) {
                i2 = e2.getDataNetworkType();
            } else if (Build.VERSION.SDK_INT < 29) {
                i2 = e2.getNetworkType();
            }
        } catch (SecurityException unused2) {
        }
        String num = Integer.toString(i2);
        int a2 = a(signalStrength);
        if (!TextUtils.equals(this.f1545f, networkOperatorName) || !TextUtils.equals(this.f1546g, networkOperator) || !TextUtils.equals(this.f1547h, simOperator) || !TextUtils.equals(this.f1548i, str) || !TextUtils.equals(this.j, simOperatorName) || !TextUtils.equals(this.k, num) || this.l != a2) {
            cy.a(3, "NetworkProvider", "Cellular Name: " + networkOperatorName + ", Operator: " + networkOperator + ", Sim Operator: " + simOperator + ", Sim Id: " + str + ", Sim Name: " + simOperatorName + ", Band: " + num + ", Signal Strength: " + a2);
            this.f1543d = true;
            this.f1545f = networkOperatorName;
            this.f1546g = networkOperator;
            this.f1547h = simOperator;
            this.f1548i = str;
            this.j = simOperatorName;
            this.k = num;
            this.l = a2;
        }
    }

    @RequiresApi(api = 21)
    public ConnectivityManager.NetworkCallback getNetworkCallback() {
        if (this.o == null) {
            this.o = new ConnectivityManager.NetworkCallback() { // from class: com.flurry.sdk.av.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(@NonNull Network network) {
                    av.a(av.this, (SignalStrength) null);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(@NonNull Network network) {
                    av.a(av.this, (SignalStrength) null);
                }
            };
        }
        return this.o;
    }

    public BroadcastReceiver getNetworkChangeReceiver() {
        if (this.n == null) {
            this.n = new BroadcastReceiver() { // from class: com.flurry.sdk.av.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    av.a(av.this, (SignalStrength) null);
                }
            };
        }
        return this.n;
    }

    @SuppressLint({"MissingPermission"})
    public au.a getNetworkType() {
        if (!fd.c()) {
            return au.a.NONE_OR_UNKNOWN;
        }
        ConnectivityManager d2 = d();
        if (d2 == null) {
            return au.a.NONE_OR_UNKNOWN;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return getNetworkTypeM(d2);
            }
            return getNetworkTypePreM(d2);
        } catch (Throwable th) {
            cy.a(5, "NetworkProvider", "Failed to get Network type: " + th.toString());
            return au.a.NONE_OR_UNKNOWN;
        }
    }

    @RequiresApi(api = 23)
    @SuppressLint({"MissingPermission"})
    public au.a getNetworkTypeM(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return au.a.NONE_OR_UNKNOWN;
        }
        if (networkCapabilities.hasTransport(1)) {
            return au.a.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return au.a.CELL;
        }
        return au.a.NETWORK_AVAILABLE;
    }

    @SuppressLint({"MissingPermission"})
    public au.a getNetworkTypePreM(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return au.a.NONE_OR_UNKNOWN;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type == 1) {
                return au.a.WIFI;
            }
            if (!(type == 2 || type == 3 || type == 4 || type == 5)) {
                if (type != 8) {
                    return au.a.NETWORK_AVAILABLE;
                }
                return au.a.NONE_OR_UNKNOWN;
            }
        }
        return au.a.CELL;
    }

    public PhoneStateListener getPhoneStateListener() {
        if (this.p == null) {
            try {
                if (Looper.myLooper() == null) {
                    Looper.prepare();
                    Looper.loop();
                }
                this.p = new PhoneStateListener() { // from class: com.flurry.sdk.av.4

                    /* renamed from: b  reason: collision with root package name */
                    public long f1553b;

                    @Override // android.telephony.PhoneStateListener
                    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                        super.onSignalStrengthsChanged(signalStrength);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - this.f1553b > av.MINIMUM_REFRESH_INTERVAL) {
                            this.f1553b = currentTimeMillis;
                            av.a(av.this, signalStrength);
                        }
                    }
                };
            } catch (Throwable th) {
                cy.a(5, "NetworkProvider", "Failed to initialize PhoneStateListener: " + th.toString());
            }
        }
        return this.p;
    }

    public boolean isNetworkEnabled() {
        return this.f1542b;
    }

    @Override // com.flurry.sdk.m
    public void refresh() {
        runAsync(new eb() { // from class: com.flurry.sdk.av.8
            @Override // com.flurry.sdk.eb
            public final void a() {
                boolean b2 = av.this.b();
                au.a networkType = av.this.getNetworkType();
                if (av.this.f1542b != b2 || av.this.f1544e != networkType || av.this.f1543d) {
                    av.this.f1542b = b2;
                    av.this.f1544e = networkType;
                    av.this.f1543d = false;
                    av avVar = av.this;
                    avVar.notifyObservers(new au(avVar.getNetworkType(), av.this.f1542b, av.this.f1545f, av.this.f1546g, av.this.f1547h, av.this.f1548i, av.this.j, av.this.k, av.this.l));
                }
            }
        });
    }

    @Override // com.flurry.sdk.m
    public void subscribe(o<au> oVar) {
        super.subscribe(oVar);
        runAsync(new eb() { // from class: com.flurry.sdk.av.7
            @Override // com.flurry.sdk.eb
            public final void a() {
                av avVar = av.this;
                avVar.f1542b = avVar.b();
                av avVar2 = av.this;
                avVar2.f1544e = avVar2.getNetworkType();
                av avVar3 = av.this;
                avVar3.notifyObservers(new au(avVar3.f1544e, av.this.f1542b, av.this.f1545f, av.this.f1546g, av.this.f1547h, av.this.f1548i, av.this.j, av.this.k, av.this.l));
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    private synchronized void c() {
        if (!this.f1541a) {
            this.f1542b = b();
            this.f1544e = getNetworkType();
            if (Build.VERSION.SDK_INT >= 29) {
                runAsync(new eb() { // from class: com.flurry.sdk.av.6
                    @Override // com.flurry.sdk.eb
                    public final void a() throws Exception {
                        av.d().registerNetworkCallback(new NetworkRequest.Builder().build(), av.this.getNetworkCallback());
                    }
                });
            } else {
                b.a().registerReceiver(getNetworkChangeReceiver(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            e().listen(getPhoneStateListener(), 256);
            this.f1541a = true;
        }
    }

    public static ConnectivityManager d() {
        return (ConnectivityManager) b.a().getSystemService("connectivity");
    }

    public static TelephonyManager e() {
        return (TelephonyManager) b.a().getSystemService("phone");
    }

    private synchronized void f() {
        if (this.f1541a) {
            if (this.o != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    d().unregisterNetworkCallback(this.o);
                }
                this.o = null;
            }
            if (this.n != null) {
                b.a().unregisterReceiver(this.n);
                this.n = null;
            }
            if (this.p != null) {
                e().listen(this.p, 0);
                this.p = null;
            }
            this.f1541a = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public boolean b() {
        if (!fd.c()) {
            return true;
        }
        ConnectivityManager d2 = d();
        if (d2 == null) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return getNetworkTypeM(d2) != au.a.NONE_OR_UNKNOWN;
            }
            NetworkInfo activeNetworkInfo = d2.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable th) {
            cy.a(5, "NetworkProvider", "Failed to get Network status: " + th.toString());
            return false;
        }
    }

    private int a(SignalStrength signalStrength) {
        if (signalStrength == null) {
            return this.l;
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
        char c2 = 0;
        try {
            return ((Integer) signalStrength.getClass().getMethod("getDbm", new Class[0]).invoke(signalStrength, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            if (signalStrength.isGsm()) {
                int a2 = a(signalStrength, "getLteDbm", "rsrp", 9);
                if (a2 != Integer.MAX_VALUE) {
                    return a2;
                }
                int a3 = a(signalStrength, "getTdScdmaDbm", "mTdscdma", 14);
                if (a3 <= -25 && a3 != Integer.MAX_VALUE) {
                    if (a3 >= -49) {
                        c2 = 4;
                    } else if (a3 >= -73) {
                        c2 = 3;
                    } else if (a3 >= -97) {
                        c2 = 2;
                    } else if (a3 >= -110) {
                        c2 = 1;
                    }
                }
                if (c2 != 0) {
                    return a3;
                }
                int a4 = a(signalStrength, "getWcdmaDbm", "mWcdma", 17);
                if (a4 != Integer.MAX_VALUE) {
                    return a4;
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

    public static int a(SignalStrength signalStrength, String str, String str2, int i2) {
        int i3;
        try {
            i3 = ((Integer) signalStrength.getClass().getMethod(str, new Class[0]).invoke(signalStrength, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            i3 = Integer.MAX_VALUE;
        }
        if (i3 == Integer.MAX_VALUE) {
            String signalStrength2 = signalStrength.toString();
            int indexOf = signalStrength2.indexOf(str2 + "=");
            if (indexOf != -1) {
                Scanner scanner = new Scanner(signalStrength2.substring(indexOf + str2.length() + 1));
                if (scanner.hasNextInt() && (i3 = scanner.nextInt()) == 99) {
                    i3 = Integer.MAX_VALUE;
                }
            }
        }
        if (i3 != Integer.MAX_VALUE) {
            return i3;
        }
        String[] split = signalStrength.toString().split(ConstantUtils.PLACEHOLDER_STR_ONE);
        if (split.length <= i2) {
            return i3;
        }
        try {
            int parseInt = Integer.parseInt(split[i2]);
            if (parseInt == 99) {
                return Integer.MAX_VALUE;
            }
            return parseInt;
        } catch (NumberFormatException unused2) {
            return i3;
        }
    }

    public static /* synthetic */ void a(av avVar, final SignalStrength signalStrength) {
        avVar.runAsync(new eb() { // from class: com.flurry.sdk.av.5
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                av.this.getCellularData(signalStrength);
                av.this.refresh();
            }
        });
    }
}
