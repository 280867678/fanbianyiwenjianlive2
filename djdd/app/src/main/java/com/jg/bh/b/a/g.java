package com.jg.bh.b.a;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
final class g implements LocationListener {

    /* renamed from: a  reason: collision with root package name */
    private Location f5396a = null;

    /* renamed from: b  reason: collision with root package name */
    private LocationListener f5397b;

    static {
        StubApp.interface11(11125);
    }

    /* renamed from: ًٌٌٍُُُُُُِِّّّٕٟٕٜٖٖٖٜٖٗٙٚٞ٘ٚٙٝٓٓٞٔٚٚ٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m4429(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1927872139;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍٍُُِِِّّّّْْْٜٕٜٕٖٜٚٔٝٛٛٝٛٗ٘ٛٓٔٝٝٝ  reason: not valid java name and contains not printable characters */
    private static String m4430(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56063));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47329));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9102));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.location.LocationListener
    public final native void onLocationChanged(Location location);

    @Override // android.location.LocationListener
    public final native void onProviderDisabled(String str);

    @Override // android.location.LocationListener
    public final native void onProviderEnabled(String str);

    @Override // android.location.LocationListener
    public final native void onStatusChanged(String str, int i2, Bundle bundle);

    public g(LocationListener locationListener) {
        this.f5397b = locationListener;
    }
}
