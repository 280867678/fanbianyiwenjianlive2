package com.jg.bh.e;

import android.location.Location;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.telephony.CellInfo;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.List;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

@QVMProtect
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f5416a = {15, 30, 43, 60, 93, 110, 119, 120, 121, 1, 3, 15, 3, 68, 30, 61, 17};

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f5417b = false;

    /* renamed from: c  reason: collision with root package name */
    private int f5418c = -1;

    /* renamed from: d  reason: collision with root package name */
    private Vector<JSONObject> f5419d = new Vector<>();

    /* renamed from: e  reason: collision with root package name */
    private Vector<JSONObject> f5420e = new Vector<>();

    /* renamed from: f  reason: collision with root package name */
    private Vector<JSONObject> f5421f = new Vector<>();

    /* renamed from: g  reason: collision with root package name */
    private Vector<JSONObject> f5422g = new Vector<>();

    public static native String a(List<ScanResult> list, List<CellInfo> list2);

    private static native JSONArray a(Vector<JSONObject> vector);

    private static native JSONObject a(WifiConfiguration wifiConfiguration);

    private static native JSONObject a(CellInfo cellInfo);

    private native JSONObject a(String str);

    public static native JSONObject a(String str, CellInfo cellInfo);

    private static native void a(JSONObject jSONObject, String str, JSONArray jSONArray);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ boolean a(c cVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ boolean a(c cVar, boolean z);

    private static native JSONObject b(Location location);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ void b(c cVar);

    private static native JSONObject c(List<ScanResult> list);

    private static native JSONObject d(List<CellInfo> list);

    /* renamed from: ًًًٌٌٍٍٍٍُُِّّّّّْْْٜٕٕٖٕٙٗٛٛٙٛٝٞٛ٘ٙٛٝٓٚ  reason: not valid java name and contains not printable characters */
    private static int m4447(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2011904899;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍٍٍٍََِّّّْْٕٟٕٖٜٜٟٟٓٚٞ٘ٛ٘ٚٛ٘ٓٓٚٝٚ  reason: not valid java name and contains not printable characters */
    private static String m4448(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22987));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34295));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28855));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public final native void a(Location location);

    public final native void a(WifiInfo wifiInfo);

    public final native void a(Object obj);

    public final native void a(List<ScanResult> list);

    public final native void b(List list);

    static {
        StubApp.interface11(11134);
    }

    public c() {
        new d(this).start();
    }
}
