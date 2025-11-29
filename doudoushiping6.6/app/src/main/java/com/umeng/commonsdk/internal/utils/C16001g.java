package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.framework.C15971b;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.internal.C15988d;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16138j;

/* renamed from: com.umeng.commonsdk.internal.utils.g */
/* loaded from: classes3.dex */
public class C16001g {

    /* renamed from: b */
    private static final String f49659b = "BaseStationUtils";

    /* renamed from: c */
    private static boolean f49660c;

    /* renamed from: d */
    private static Context f49661d;

    /* renamed from: a */
    PhoneStateListener f49662a;

    /* renamed from: e */
    private TelephonyManager f49663e;

    private C16001g(Context context) {
        this.f49662a = new PhoneStateListener() { // from class: com.umeng.commonsdk.internal.utils.g.1
            @Override // android.telephony.PhoneStateListener
            public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                String str;
                super.onSignalStrengthsChanged(signalStrength);
                C16138j.m23888c(C16001g.f49659b, "base station onSignalStrengthsChanged");
                try {
                    C16001g.this.f49663e = (TelephonyManager) C16001g.f49661d.getSystemService("phone");
                    String[] split = signalStrength.toString().split(ConstantUtils.PLACEHOLDER_STR_ONE);
                    String str2 = null;
                    if (C16001g.this.f49663e.getNetworkType() == 13) {
                        str = "" + Integer.parseInt(split[9]);
                    } else {
                        if (!(C16001g.this.f49663e.getNetworkType() == 8 || C16001g.this.f49663e.getNetworkType() == 10 || C16001g.this.f49663e.getNetworkType() == 9 || C16001g.this.f49663e.getNetworkType() == 3)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append((signalStrength.getGsmSignalStrength() * 2) - 113);
                            sb.append("");
                            str = sb.toString();
                        }
                        String e = C16001g.this.m24533e();
                        if (!TextUtils.isEmpty(e) && e.equals("中国移动")) {
                            str2 = "0";
                        } else if (!TextUtils.isEmpty(e) && e.equals("中国联通")) {
                            str2 = signalStrength.getCdmaDbm() + "";
                        } else if (!TextUtils.isEmpty(e) && e.equals("中国电信")) {
                            str2 = signalStrength.getEvdoDbm() + "";
                        }
                        str = str2;
                    }
                    C16138j.m23888c(C16001g.f49659b, "stationStrength is " + str);
                    if (!TextUtils.isEmpty(str)) {
                        C15971b.m24681a(C16001g.f49661d, C15987c.f49624h, C15988d.m24619a(C16001g.f49661d).m24620a(), str);
                    }
                    C16001g.this.m24535c();
                } catch (Exception e2) {
                    C16030ag.m24421a(C16001g.f49661d, e2);
                }
            }
        };
        if (context != null) {
            try {
                this.f49663e = (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.internal.utils.g$a */
    /* loaded from: classes5.dex */
    private static class C16003a {

        /* renamed from: a */
        private static final C16001g f49665a = new C16001g(C16001g.f49661d);

        private C16003a() {
        }
    }

    /* renamed from: a */
    public static C16001g m24540a(Context context) {
        if (f49661d == null && context != null) {
            f49661d = context.getApplicationContext();
        }
        return C16003a.f49665a;
    }

    /* renamed from: a */
    public synchronized boolean m24541a() {
        return f49660c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m24533e() {
        try {
            String simOperator = ((TelephonyManager) f49661d.getSystemService("phone")).getSimOperator();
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
        } catch (Throwable th) {
            C16030ag.m24421a(f49661d, th);
            return null;
        }
    }

    /* renamed from: b */
    public synchronized void m24537b() {
        C16138j.m23888c(f49659b, "base station registerListener");
        if (this.f49663e != null) {
            this.f49663e.listen(this.f49662a, 256);
        }
        f49660c = true;
    }

    /* renamed from: c */
    public synchronized void m24535c() {
        C16138j.m23888c(f49659b, "base station unRegisterListener");
        if (this.f49663e != null) {
            this.f49663e.listen(this.f49662a, 0);
        }
        f49660c = false;
    }
}
