package com.google.android.exoplayer2.util;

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
import android.telephony.CellSignalStrength;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.google.android.exoplayer2.util.C1527j9;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;
import java.util.concurrent.Executors;

/* renamed from: com.google.android.exoplayer2.util.k9 */
/* loaded from: classes6.dex */
public class C1563k9 extends C1820rg<C1527j9> {
    public static long OooOoo = 3600000;
    public boolean OooOOO;
    public boolean OooOOO0;
    public C1527j9.OooO00o OooOOOo;
    public C1964vg OooOo;
    public ConnectivityManager.NetworkCallback OooOoO;
    public BroadcastReceiver OooOoO0;
    public PhoneStateListener OooOoOO;
    public boolean OooOOOO = false;
    public String OooOOo0 = null;
    public String OooOOo = null;
    public String OooOOoo = null;
    public String OooOo00 = null;
    public String OooOo0 = null;
    public String OooOo0O = null;
    public int OooOo0o = -1;
    public AbstractC1893tg<C2001wg> OooOoo0 = new OooO00o();

    /* renamed from: com.google.android.exoplayer2.util.k9$OooO */
    /* loaded from: classes6.dex */
    public class OooO extends AbstractRunnableC1888tb {
        public final /* synthetic */ SignalStrength OooO0o;

        public OooO(SignalStrength signalStrength) {
            this.OooO0o = signalStrength;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1563k9.this.Oooo0oo(this.OooO0o);
            C1563k9.this.Ooooo00();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C2001wg> {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C2001wg wgVar) {
            if (wgVar.OooO0O0 == EnumC1928ug.FOREGROUND) {
                C1563k9.this.Ooooo00();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends ConnectivityManager.NetworkCallback {
        public OooO0O0() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(@NonNull Network network) {
            C1563k9.OooOoO(C1563k9.this, null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            C1563k9.OooOoO(C1563k9.this, null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NonNull Network network) {
            C1563k9.OooOoO(C1563k9.this, null);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends BroadcastReceiver {
        public OooO0OO() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C1563k9.OooOoO(C1563k9.this, null);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooO0o */
    /* loaded from: classes6.dex */
    public class OooO0o extends PhoneStateListener {
        public long OooO00o;

        public OooO0o() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.OooO00o > C1563k9.OooOoo) {
                this.OooO00o = currentTimeMillis;
                C1563k9.OooOoO(C1563k9.this, signalStrength);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooOO0 */
    /* loaded from: classes6.dex */
    public class OooOO0 extends AbstractRunnableC1888tb {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C1563k9.Oooo0O0().registerNetworkCallback(new NetworkRequest.Builder().build(), C1563k9.this.Oooo());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooOO0O */
    /* loaded from: classes6.dex */
    public class OooOO0O extends AbstractRunnableC1888tb {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            Looper.prepare();
            C1563k9.Oooo0o0().listen(C1563k9.this.OoooOO0(), 256);
            Looper.loop();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooOOO */
    /* loaded from: classes6.dex */
    public class OooOOO extends AbstractRunnableC1888tb {
        public OooOOO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            boolean c = C1563k9.this.m960c();
            C1527j9.OooO00o OoooO0 = C1563k9.this.OoooO0();
            if (C1563k9.this.OooOOO != c || C1563k9.this.OooOOOo != OoooO0 || C1563k9.this.OooOOOO) {
                C1563k9.this.OooOOO = c;
                C1563k9.this.OooOOOo = OoooO0;
                C1563k9.this.OooOOOO = false;
                C1563k9 k9Var = C1563k9.this;
                k9Var.OooOOo(new C1527j9(k9Var.OoooO0(), C1563k9.this.OooOOO, C1563k9.this.OooOOo0, C1563k9.this.OooOOo, C1563k9.this.OooOOoo, C1563k9.this.OooOo00, C1563k9.this.OooOo0, C1563k9.this.OooOo0O, C1563k9.this.OooOo0o));
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k9$OooOOO0 */
    /* loaded from: classes6.dex */
    public class OooOOO0 extends AbstractRunnableC1888tb {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1563k9 k9Var = C1563k9.this;
            k9Var.OooOOO = k9Var.m960c();
            C1563k9 k9Var2 = C1563k9.this;
            k9Var2.OooOOOo = k9Var2.OoooO0();
            C1563k9 k9Var3 = C1563k9.this;
            k9Var3.OooOOo(new C1527j9(k9Var3.OooOOOo, C1563k9.this.OooOOO, C1563k9.this.OooOOo0, C1563k9.this.OooOOo, C1563k9.this.OooOOoo, C1563k9.this.OooOo00, C1563k9.this.OooOo0, C1563k9.this.OooOo0O, C1563k9.this.OooOo0o));
        }
    }

    public C1563k9(C1964vg vgVar) {
        super("NetworkProvider");
        if (C1281cc.OooO00o(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            Oooo0();
            this.OooOo = vgVar;
            vgVar.OooOo00(this.OooOoo0);
            return;
        }
        this.OooOOO = true;
        this.OooOOOo = C1527j9.OooO00o.NONE_OR_UNKNOWN;
    }

    public static int OooOo0o(SignalStrength signalStrength, String str, String str2, int i) {
        int i2;
        int i3 = Integer.MAX_VALUE;
        try {
            i2 = ((Integer) signalStrength.getClass().getMethod(str, new Class[0]).invoke(signalStrength, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            i2 = Integer.MAX_VALUE;
        }
        if (i2 == Integer.MAX_VALUE) {
            String signalStrength2 = signalStrength.toString();
            int indexOf = signalStrength2.indexOf(str2 + FlacStreamMetadata.SEPARATOR);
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
        String[] split = signalStrength.toString().split(" ");
        if (split.length <= i) {
            return i2;
        }
        try {
            int parseInt = Integer.parseInt(split[i]);
            if (parseInt != 99) {
                i3 = parseInt;
            }
            return i3;
        } catch (NumberFormatException unused2) {
            return i2;
        }
    }

    public static /* synthetic */ void OooOoO(C1563k9 k9Var, SignalStrength signalStrength) {
        k9Var.OooOO0O(new OooO(signalStrength));
    }

    public static ConnectivityManager Oooo0O0() {
        return (ConnectivityManager) C1742p9.OooO00o().getSystemService("connectivity");
    }

    public static TelephonyManager Oooo0o0() {
        return (TelephonyManager) C1742p9.OooO00o().getSystemService("phone");
    }

    @Override // com.google.android.exoplayer2.util.C1820rg
    public void OooOo00(AbstractC1893tg<C1527j9> tgVar) {
        super.OooOo00(tgVar);
        OooOO0O(new OooOOO0());
    }

    public final int OooOo0O(SignalStrength signalStrength) {
        if (signalStrength == null) {
            return this.OooOo0o;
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
                int OooOo0o = OooOo0o(signalStrength, "getLteDbm", "rsrp", 9);
                if (OooOo0o != Integer.MAX_VALUE) {
                    return OooOo0o;
                }
                int OooOo0o2 = OooOo0o(signalStrength, "getTdScdmaDbm", "mTdscdma", 14);
                if (OooOo0o2 <= -25 && OooOo0o2 != Integer.MAX_VALUE) {
                    if (OooOo0o2 >= -49) {
                        c = 4;
                    } else if (OooOo0o2 >= -73) {
                        c = 3;
                    } else if (OooOo0o2 >= -97) {
                        c = 2;
                    } else if (OooOo0o2 >= -110) {
                        c = 1;
                    }
                }
                if (c != 0) {
                    return OooOo0o2;
                }
                int OooOo0o3 = OooOo0o(signalStrength, "getWcdmaDbm", "mWcdma", 17);
                if (OooOo0o3 != Integer.MAX_VALUE) {
                    return OooOo0o3;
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

    @RequiresApi(api = 21)
    public ConnectivityManager.NetworkCallback Oooo() {
        if (this.OooOoO == null) {
            this.OooOoO = new OooO0O0();
        }
        return this.OooOoO;
    }

    @SuppressLint({"MissingPermission"})
    public final synchronized void Oooo0() {
        if (!this.OooOOO0) {
            this.OooOOO = m960c();
            this.OooOOOo = OoooO0();
            if (Build.VERSION.SDK_INT >= 29) {
                OooOO0O(new OooOO0());
            } else {
                C1742p9.OooO00o().registerReceiver(OoooO00(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            Executors.newSingleThreadExecutor().execute(new OooOO0O());
            this.OooOOO0 = true;
        }
    }

    @SuppressLint({"MissingPermission"})
    public void Oooo0oo(SignalStrength signalStrength) {
        TelephonyManager Oooo0o0 = Oooo0o0();
        String networkOperatorName = Oooo0o0.getNetworkOperatorName();
        String networkOperator = Oooo0o0.getNetworkOperator();
        String simOperator = Oooo0o0.getSimOperator();
        String simOperatorName = Oooo0o0.getSimOperatorName();
        String str = "";
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                CharSequence simCarrierIdName = Oooo0o0.getSimCarrierIdName();
                if (simCarrierIdName != null) {
                    str = simCarrierIdName.toString();
                }
            } catch (NoSuchMethodError unused) {
            }
        }
        int i = 0;
        try {
            if (Build.VERSION.SDK_INT < 24) {
                i = Oooo0o0.getNetworkType();
            } else if (C1281cc.OooO00o("android.permission.READ_PHONE_STATE")) {
                i = Oooo0o0.getDataNetworkType();
            } else if (Build.VERSION.SDK_INT < 29) {
                i = Oooo0o0.getNetworkType();
            }
        } catch (SecurityException unused2) {
        }
        String num = Integer.toString(i);
        int OooOo0O = OooOo0O(signalStrength);
        if (!TextUtils.equals(this.OooOOo0, networkOperatorName) || !TextUtils.equals(this.OooOOo, networkOperator) || !TextUtils.equals(this.OooOOoo, simOperator) || !TextUtils.equals(this.OooOo00, str) || !TextUtils.equals(this.OooOo0, simOperatorName) || !TextUtils.equals(this.OooOo0O, num) || this.OooOo0o != OooOo0O) {
            C1779qa.OooO0OO(3, "NetworkProvider", "Cellular Name: " + networkOperatorName + ", Operator: " + networkOperator + ", Sim Operator: " + simOperator + ", Sim Id: " + str + ", Sim Name: " + simOperatorName + ", Band: " + num + ", Signal Strength: " + OooOo0O);
            this.OooOOOO = true;
            this.OooOOo0 = networkOperatorName;
            this.OooOOo = networkOperator;
            this.OooOOoo = simOperator;
            this.OooOo00 = str;
            this.OooOo0 = simOperatorName;
            this.OooOo0O = num;
            this.OooOo0o = OooOo0O;
        }
    }

    @SuppressLint({"MissingPermission"})
    public C1527j9.OooO00o OoooO(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return C1527j9.OooO00o.NONE_OR_UNKNOWN;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type == 1) {
                return C1527j9.OooO00o.WIFI;
            }
            if (!(type == 2 || type == 3 || type == 4 || type == 5)) {
                if (type != 8) {
                    return C1527j9.OooO00o.NETWORK_AVAILABLE;
                }
                return C1527j9.OooO00o.NONE_OR_UNKNOWN;
            }
        }
        return C1527j9.OooO00o.CELL;
    }

    @SuppressLint({"MissingPermission"})
    public C1527j9.OooO00o OoooO0() {
        if (!C1281cc.OooO00o(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            return C1527j9.OooO00o.NONE_OR_UNKNOWN;
        }
        ConnectivityManager Oooo0O0 = Oooo0O0();
        if (Oooo0O0 == null) {
            return C1527j9.OooO00o.NONE_OR_UNKNOWN;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return OoooO0O(Oooo0O0);
            }
            return OoooO(Oooo0O0);
        } catch (Throwable th) {
            C1779qa.OooO0OO(5, "NetworkProvider", "Failed to get Network type: " + th.toString());
            return C1527j9.OooO00o.NONE_OR_UNKNOWN;
        }
    }

    public BroadcastReceiver OoooO00() {
        if (this.OooOoO0 == null) {
            this.OooOoO0 = new OooO0OO();
        }
        return this.OooOoO0;
    }

    @RequiresApi(api = 23)
    @SuppressLint({"MissingPermission"})
    public C1527j9.OooO00o OoooO0O(ConnectivityManager connectivityManager) {
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return C1527j9.OooO00o.NONE_OR_UNKNOWN;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return C1527j9.OooO00o.NONE_OR_UNKNOWN;
        }
        if (networkCapabilities.hasTransport(1)) {
            return C1527j9.OooO00o.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return C1527j9.OooO00o.CELL;
        }
        return C1527j9.OooO00o.NETWORK_AVAILABLE;
    }

    public PhoneStateListener OoooOO0() {
        if (this.OooOoOO == null) {
            this.OooOoOO = new OooO0o();
        }
        return this.OooOoOO;
    }

    public boolean OoooOOo() {
        return this.OooOOO;
    }

    public void Ooooo00() {
        OooOO0O(new OooOOO());
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: c */
    public final boolean m960c() {
        if (!C1281cc.OooO00o(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            return true;
        }
        ConnectivityManager Oooo0O0 = Oooo0O0();
        if (Oooo0O0 == null) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return OoooO0O(Oooo0O0) != C1527j9.OooO00o.NONE_OR_UNKNOWN;
            }
            NetworkInfo activeNetworkInfo = Oooo0O0.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable th) {
            C1779qa.OooO0OO(5, "NetworkProvider", "Failed to get Network status: " + th.toString());
            return false;
        }
    }
}
