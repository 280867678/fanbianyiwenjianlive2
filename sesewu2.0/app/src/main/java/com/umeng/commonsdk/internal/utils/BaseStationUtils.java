package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.statistics.common.ULog;

/* renamed from: com.umeng.commonsdk.internal.utils.b */
/* loaded from: classes.dex */
public class BaseStationUtils {

    /* renamed from: b */
    private static final String f4106b = "BaseStationUtils";

    /* renamed from: c */
    private static boolean f4107c = false;

    /* renamed from: d */
    private static Context f4108d;

    /* renamed from: a */
    public PhoneStateListener f4109a;

    /* renamed from: e */
    private TelephonyManager f4110e;

    /* compiled from: BaseStationUtils.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.b$a */
    /* loaded from: classes.dex */
    public static class C0680a {

        /* renamed from: a */
        private static final BaseStationUtils f4112a = new BaseStationUtils(BaseStationUtils.f4108d);

        private C0680a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m10861e() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) f4108d.getSystemService("phone");
            if (telephonyManager == null) {
                return null;
            }
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                return null;
            }
            if (!simOperator.equals("46000") && !simOperator.equals("46002")) {
                if (simOperator.equals("46001")) {
                    return "中国联通";
                }
                if (simOperator.equals("46003")) {
                    return "中国电信";
                }
                return null;
            }
            return "中国移动";
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public synchronized void m10863c() {
        ULog.m10331e(f4106b, "base station unRegisterListener");
        try {
            TelephonyManager telephonyManager = this.f4110e;
            if (telephonyManager != null) {
                telephonyManager.listen(this.f4109a, 0);
            }
            f4107c = false;
        } catch (Throwable unused) {
        }
    }

    private BaseStationUtils(Context context) {
        this.f4109a = new PhoneStateListener() { // from class: com.umeng.commonsdk.internal.utils.b.1
            @Override // android.telephony.PhoneStateListener
            public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                String str;
                super.onSignalStrengthsChanged(signalStrength);
                ULog.m10331e(BaseStationUtils.f4106b, "base station onSignalStrengthsChanged");
                try {
                    BaseStationUtils.this.f4110e = (TelephonyManager) BaseStationUtils.f4108d.getSystemService("phone");
                    String[] split = signalStrength.toString().split(" ");
                    String str2 = null;
                    if (BaseStationUtils.this.f4110e != null && BaseStationUtils.this.f4110e.getNetworkType() == 13) {
                        str = "" + Integer.parseInt(split[9]);
                    } else if (BaseStationUtils.this.f4110e == null || !(BaseStationUtils.this.f4110e.getNetworkType() == 8 || BaseStationUtils.this.f4110e.getNetworkType() == 10 || BaseStationUtils.this.f4110e.getNetworkType() == 9 || BaseStationUtils.this.f4110e.getNetworkType() == 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append((signalStrength.getGsmSignalStrength() * 2) - 113);
                        sb.append("");
                        str = sb.toString();
                    } else {
                        String e = BaseStationUtils.this.m10861e();
                        if (!TextUtils.isEmpty(e) && e.equals("中国移动")) {
                            str2 = "0";
                        } else if (!TextUtils.isEmpty(e) && e.equals("中国联通")) {
                            str2 = signalStrength.getCdmaDbm() + "";
                        } else if (!TextUtils.isEmpty(e) && e.equals("中国电信")) {
                            str2 = signalStrength.getEvdoDbm() + "";
                        }
                        str = str2;
                    }
                    ULog.m10331e(BaseStationUtils.f4106b, "stationStrength is " + str);
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            UMWorkDispatch.sendEvent(BaseStationUtils.f4108d, UMInternalConfig.f4069h, UMInternalData.m10932a(BaseStationUtils.f4108d).m10933a(), str);
                        } catch (Throwable unused) {
                        }
                    }
                    BaseStationUtils.this.m10863c();
                } catch (Exception unused2) {
                }
            }
        };
        if (context != null) {
            try {
                this.f4110e = (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public synchronized void m10865b() {
        ULog.m10331e(f4106b, "base station registerListener");
        try {
            TelephonyManager telephonyManager = this.f4110e;
            if (telephonyManager != null) {
                telephonyManager.listen(this.f4109a, 256);
            }
            f4107c = true;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static BaseStationUtils m10868a(Context context) {
        if (f4108d == null && context != null) {
            f4108d = context.getApplicationContext();
        }
        return C0680a.f4112a;
    }

    /* renamed from: a */
    public synchronized boolean m10869a() {
        return f4107c;
    }
}
