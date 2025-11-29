package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.lody.virtual.server.p371pm.installer.PackageHelper;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.statistics.common.ULog;

/* renamed from: com.umeng.commonsdk.internal.utils.b */
/* loaded from: classes2.dex */
public class BaseStationUtils {

    /* renamed from: a */
    public static boolean f34466a;

    /* renamed from: b */
    public static Context f34467b;

    /* renamed from: c */
    public TelephonyManager f34468c;

    /* renamed from: d */
    public PhoneStateListener f34469d;

    /* compiled from: BaseStationUtils.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.b$a */
    /* loaded from: classes2.dex */
    private static class C5015a {

        /* renamed from: a */
        public static final BaseStationUtils f34471a = new BaseStationUtils(BaseStationUtils.f34467b);
    }

    /* renamed from: c */
    public final String m6995c() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) f34467b.getSystemService("phone");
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

    public BaseStationUtils(Context context) {
        this.f34469d = new PhoneStateListener() { // from class: com.umeng.commonsdk.internal.utils.b.1
            @Override // android.telephony.PhoneStateListener
            public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                String str;
                super.onSignalStrengthsChanged(signalStrength);
                ULog.m6605a("BaseStationUtils", "base station onSignalStrengthsChanged");
                try {
                    BaseStationUtils.this.f34468c = (TelephonyManager) BaseStationUtils.f34467b.getSystemService("phone");
                    String[] split = signalStrength.toString().split(" ");
                    String str2 = null;
                    if (BaseStationUtils.this.f34468c != null && BaseStationUtils.this.f34468c.getNetworkType() == 13) {
                        str = "" + Integer.parseInt(split[9]);
                    } else if (BaseStationUtils.this.f34468c == null || !(BaseStationUtils.this.f34468c.getNetworkType() == 8 || BaseStationUtils.this.f34468c.getNetworkType() == 10 || BaseStationUtils.this.f34468c.getNetworkType() == 9 || BaseStationUtils.this.f34468c.getNetworkType() == 3)) {
                        str = ((signalStrength.getGsmSignalStrength() * 2) + PackageHelper.INSTALL_FAILED_NO_MATCHING_ABIS) + "";
                    } else {
                        String c = BaseStationUtils.this.m6995c();
                        if (!TextUtils.isEmpty(c) && c.equals("中国移动")) {
                            str2 = "0";
                        } else if (!TextUtils.isEmpty(c) && c.equals("中国联通")) {
                            str2 = signalStrength.getCdmaDbm() + "";
                        } else if (!TextUtils.isEmpty(c) && c.equals("中国电信")) {
                            str2 = signalStrength.getEvdoDbm() + "";
                        }
                        str = str2;
                    }
                    ULog.m6605a("BaseStationUtils", "stationStrength is " + str);
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            UMWorkDispatch.m7065a(BaseStationUtils.f34467b, 32772, UMInternalData.m7021a(BaseStationUtils.f34467b).m7022a(), str);
                        } catch (Throwable unused) {
                        }
                    }
                    BaseStationUtils.this.m7000a();
                } catch (Exception unused2) {
                }
            }
        };
        if (context != null) {
            try {
                this.f34468c = (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public synchronized void m7000a() {
        ULog.m6605a("BaseStationUtils", "base station unRegisterListener");
        try {
            if (this.f34468c != null) {
                this.f34468c.listen(this.f34469d, 0);
            }
            f34466a = false;
        } catch (Throwable unused) {
        }
    }
}
