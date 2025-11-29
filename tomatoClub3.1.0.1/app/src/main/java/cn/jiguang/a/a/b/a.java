package cn.jiguang.a.a.b;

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
import android.telephony.NeighboringCellInfo;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import cn.jiguang.g.k;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {
    private TelephonyManager f;
    private Context g;
    private b i;
    private f j;
    private int a = -1;
    private int b = -1;
    private String c = "";
    private String d = "";
    private String e = "";
    private int h = 0;
    private JSONArray k = null;

    public a(Context context, f fVar) {
        this.f = null;
        this.g = null;
        this.g = context;
        try {
            this.f = (TelephonyManager) context.getSystemService("phone");
            this.j = fVar;
        } catch (Exception unused) {
        }
    }

    private static int a(String str) {
        try {
            if (str.length() <= 6) {
                return Integer.parseInt(str.substring(3, str.length()));
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    private JSONObject a(int i, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile_network_code", this.b);
            jSONObject.put("cell_id", i2);
            jSONObject.put("radio_type", this.c);
            jSONObject.put("signal_strength", i);
            jSONObject.put("mobile_country_code", this.a);
            jSONObject.put("carrier", this.e);
            jSONObject.put("location_area_code", i3);
            jSONObject.put("generation", this.d);
            jSONObject.put("itime", cn.jiguang.d.a.a.q());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject a(int i, int i2, int i3, int i4) {
        if (i2 < 268435455 && (i4 == 0 || i4 == 3)) {
            return a(i, i2, i3);
        }
        if (i2 >= 65535) {
            return null;
        }
        if (i4 == 1 || i4 == 2) {
            return a(i, i2, i3);
        }
        return null;
    }

    private void a(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (!jSONArray2.toString().contains(jSONObject.toString())) {
                    jSONArray2.put(jSONObject);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }
        }
        this.k = jSONArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean f() {
        CellLocation cellLocation;
        List<NeighboringCellInfo> neighboringCellInfo;
        JSONObject a;
        try {
            cellLocation = this.f.getCellLocation();
        } catch (Exception e) {
            e.printStackTrace();
            cellLocation = null;
        }
        if (cellLocation == null) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            a = a(this.h, gsmCellLocation.getCid(), gsmCellLocation.getLac());
        } else {
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                a = a(this.h, cdmaCellLocation.getBaseStationId(), cdmaCellLocation.getNetworkId());
            }
            neighboringCellInfo = this.f.getNeighboringCellInfo();
            if (neighboringCellInfo != null) {
                for (NeighboringCellInfo neighboringCellInfo2 : neighboringCellInfo) {
                    int rssi = (neighboringCellInfo2.getRssi() * 2) - 113;
                    int cid = neighboringCellInfo2.getCid();
                    int lac = neighboringCellInfo2.getLac();
                    if (cid < 65535) {
                        jSONArray.put(a(rssi, cid, lac));
                    }
                }
            }
            a(jSONArray);
            return true;
        }
        jSONArray.put(a);
        neighboringCellInfo = this.f.getNeighboringCellInfo();
        if (neighboringCellInfo != null) {
        }
        a(jSONArray);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #1 {all -> 0x0073, blocks: (B:7:0x000d, B:25:0x0046, B:27:0x0062), top: B:79:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        JSONObject a;
        int networkType;
        String str;
        String networkOperator;
        if (this.j == null) {
            e();
            return;
        }
        try {
            this.a = -1;
            this.b = -1;
            this.c = "";
            this.d = "";
            this.e = "";
            this.e = this.f.getNetworkOperatorName();
            networkType = this.f.getNetworkType();
        } catch (Throwable unused) {
        }
        if (!(networkType == 4 || networkType == 7 || networkType == 5 || networkType == 6 || networkType == 12 || networkType == 14)) {
            str = networkType == 13 ? "lte" : "gsm";
            this.c = str;
            this.d = k.a(this.g, this.f.getNetworkType());
            networkOperator = this.f.getNetworkOperator();
            if (networkOperator.length() > 3) {
                this.a = Integer.parseInt(networkOperator.substring(0, 3));
                this.b = a(networkOperator);
            }
            JSONArray jSONArray = new JSONArray();
            if (Build.VERSION.SDK_INT > 17) {
                List<CellInfo> list = null;
                try {
                    list = this.f.getAllCellInfo();
                } catch (Throwable unused2) {
                }
                if (list != null && list.size() > 0) {
                    for (CellInfo cellInfo : list) {
                        if (cellInfo != null) {
                            if (cellInfo instanceof CellInfoLte) {
                                CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                                if (Build.VERSION.SDK_INT > 17) {
                                    CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                                    CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
                                    a = a(cellSignalStrength.getDbm(), cellIdentity.getCi(), cellIdentity.getTac(), 0);
                                    if (a != null) {
                                        jSONArray.put(a);
                                    }
                                }
                            } else if (cellInfo instanceof CellInfoGsm) {
                                CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                                if (Build.VERSION.SDK_INT > 17) {
                                    CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                                    a = a(cellSignalStrength2.getDbm(), cellIdentity2.getCid(), cellIdentity2.getLac(), 1);
                                    if (a != null) {
                                        jSONArray.put(a);
                                    }
                                }
                            } else if (cellInfo instanceof CellInfoCdma) {
                                CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                                if (Build.VERSION.SDK_INT > 17) {
                                    CellSignalStrengthCdma cellSignalStrength3 = cellInfoCdma.getCellSignalStrength();
                                    CellIdentityCdma cellIdentity3 = cellInfoCdma.getCellIdentity();
                                    a = a(cellSignalStrength3.getDbm(), cellIdentity3.getBasestationId(), cellIdentity3.getNetworkId(), 2);
                                    if (a != null) {
                                        jSONArray.put(a);
                                    }
                                }
                            } else if (cellInfo instanceof CellInfoWcdma) {
                                CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                                if (Build.VERSION.SDK_INT > 17) {
                                    CellSignalStrengthWcdma cellSignalStrength4 = cellInfoWcdma.getCellSignalStrength();
                                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                                    a = a(cellSignalStrength4.getDbm(), cellIdentity4.getCid(), cellIdentity4.getLac(), 3);
                                    if (a != null) {
                                        jSONArray.put(a);
                                    }
                                }
                            }
                        }
                    }
                    a(jSONArray);
                    e();
                    return;
                }
            }
            if (!f()) {
                e();
                return;
            }
            try {
                this.i = new b(this);
                this.f.listen(this.i, 256);
                return;
            } catch (Exception unused3) {
                e();
                return;
            }
        }
        str = "cdma";
        this.c = str;
        this.d = k.a(this.g, this.f.getNetworkType());
        networkOperator = this.f.getNetworkOperator();
        if (networkOperator.length() > 3) {
        }
        JSONArray jSONArray2 = new JSONArray();
        if (Build.VERSION.SDK_INT > 17) {
        }
        if (!f()) {
        }
    }

    public final JSONArray b() {
        return this.k;
    }

    public final void c() {
        this.k = null;
    }

    public final void d() {
        try {
            if (this.f != null && this.i != null) {
                this.f.listen(this.i, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
