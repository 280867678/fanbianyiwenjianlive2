package cn.jiguang.p082ao;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import cn.jiguang.p083ap.C0955a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.util.List;

@SuppressLint({"MissingPermission"})
/* renamed from: cn.jiguang.ao.b */
/* loaded from: classes.dex */
class C0947b {

    /* renamed from: a */
    private Context f5278a;

    /* renamed from: b */
    private final TelephonyManager f5279b;

    /* renamed from: c */
    private C0955a f5280c;

    /* renamed from: cn.jiguang.ao.b$a */
    /* loaded from: classes.dex */
    private class C0949a extends PhoneStateListener {
        private C0949a() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            C0955a aVar;
            int networkId;
            try {
                super.onSignalStrengthsChanged(signalStrength);
                C0947b.this.f5280c.f5300f = signalStrength.getGsmSignalStrength();
                CellLocation cellLocation = C0947b.this.f5279b.getCellLocation();
                if (cellLocation != null) {
                    if (cellLocation instanceof GsmCellLocation) {
                        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                        C0947b.this.f5280c.f5299e = gsmCellLocation.getCid();
                        aVar = C0947b.this.f5280c;
                        networkId = gsmCellLocation.getLac();
                    } else {
                        if (cellLocation instanceof CdmaCellLocation) {
                            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                            C0947b.this.f5280c.f5299e = cdmaCellLocation.getBaseStationId();
                            aVar = C0947b.this.f5280c;
                            networkId = cdmaCellLocation.getNetworkId();
                        }
                        C0947b.this.f5279b.listen(this, 0);
                    }
                    aVar.f5298d = networkId;
                    C0947b.this.f5279b.listen(this, 0);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0947b(Context context) {
        this.f5278a = context;
        this.f5279b = (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0955a m20790a() {
        return this.f5280c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m20788b() {
        if (this.f5279b == null) {
            C0972a.m20675e("JLocationCell", "get telephonyManager failed");
            return;
        }
        this.f5280c = new C0955a();
        this.f5280c.f5295a = C1232d.m19087h(this.f5278a);
        String networkOperator = this.f5279b.getNetworkOperator();
        if (networkOperator.length() > 3) {
            this.f5280c.f5296b = Integer.parseInt(networkOperator.substring(0, 3));
            this.f5280c.f5297c = Integer.parseInt(networkOperator.substring(3));
        }
        this.f5280c.f5303i = this.f5279b.getNetworkOperatorName();
        this.f5280c.f5301g = C1232d.m19132a(this.f5279b.getNetworkType());
        this.f5280c.f5302h = C1232d.m19130a(this.f5278a, this.f5279b.getNetworkType());
        if (Build.VERSION.SDK_INT > 17) {
            List<CellInfo> allCellInfo = this.f5279b.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo != null) {
                        if (cellInfo instanceof CellInfoLte) {
                            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                            CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                            CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
                            this.f5280c.f5300f = cellSignalStrength.getDbm();
                            this.f5280c.f5299e = cellIdentity.getCi();
                            this.f5280c.f5298d = cellIdentity.getTac();
                            if (this.f5280c.f5299e < 268435455) {
                                return;
                            }
                        } else if (cellInfo instanceof CellInfoGsm) {
                            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                            CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                            CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                            this.f5280c.f5300f = cellSignalStrength2.getDbm();
                            this.f5280c.f5299e = cellIdentity2.getCid();
                            this.f5280c.f5298d = cellIdentity2.getLac();
                            if (this.f5280c.f5299e < 65535) {
                                return;
                            }
                        } else if (cellInfo instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            CellSignalStrengthCdma cellSignalStrength3 = cellInfoCdma.getCellSignalStrength();
                            CellIdentityCdma cellIdentity3 = cellInfoCdma.getCellIdentity();
                            this.f5280c.f5300f = cellSignalStrength3.getDbm();
                            this.f5280c.f5299e = cellIdentity3.getBasestationId();
                            this.f5280c.f5298d = cellIdentity3.getNetworkId();
                            if (this.f5280c.f5299e < 65535) {
                                return;
                            }
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                            CellSignalStrengthWcdma cellSignalStrength4 = cellInfoWcdma.getCellSignalStrength();
                            CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                            this.f5280c.f5300f = cellSignalStrength4.getDbm();
                            this.f5280c.f5299e = cellIdentity4.getCid();
                            this.f5280c.f5298d = cellIdentity4.getLac();
                            if (this.f5280c.f5299e < 268435455) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f5279b.listen(new C0949a(), 256);
    }
}
