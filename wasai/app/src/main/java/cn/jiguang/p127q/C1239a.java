package cn.jiguang.p127q;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import cn.jiguang.p128r.C1240a;
import cn.jiguang.p128r.C1241b;
import java.util.Arrays;

@TargetApi(18)
/* renamed from: cn.jiguang.q.a */
/* loaded from: classes.dex */
public class C1239a {

    /* renamed from: a */
    private int f6293a;

    /* renamed from: b */
    private int f6294b;

    /* renamed from: c */
    private String f6295c;

    /* renamed from: d */
    private String f6296d;

    /* renamed from: e */
    private int f6297e;

    /* renamed from: f */
    private int f6298f;

    /* renamed from: g */
    private String[] f6299g;

    /* renamed from: h */
    private int f6300h;

    /* renamed from: i */
    private int f6301i;

    /* renamed from: m */
    private String[] f6305m;

    /* renamed from: j */
    private String f6302j = "";

    /* renamed from: k */
    private String f6303k = "";

    /* renamed from: l */
    private String f6304l = "";

    /* renamed from: n */
    private int f6306n = 0;

    /* renamed from: o */
    private int f6307o = 0;

    /* renamed from: p */
    private int f6308p = 0;

    /* renamed from: q */
    private int f6309q = 0;

    public C1239a() {
    }

    public C1239a(BluetoothDevice bluetoothDevice, int i) {
        if (bluetoothDevice != null) {
            this.f6293a = bluetoothDevice.getType();
            this.f6295c = bluetoothDevice.getAddress();
            this.f6296d = TextUtils.isEmpty(bluetoothDevice.getName()) ? "" : bluetoothDevice.getName();
            this.f6297e = bluetoothDevice.getBondState();
            this.f6294b = C1240a.m19046a(bluetoothDevice);
            this.f6299g = C1241b.m19043a(bluetoothDevice.getUuids());
        }
        this.f6298f = i;
    }

    /* renamed from: a */
    public int m19064a() {
        return this.f6293a;
    }

    /* renamed from: b */
    public int m19063b() {
        return this.f6294b;
    }

    /* renamed from: c */
    public String m19062c() {
        return this.f6295c;
    }

    /* renamed from: d */
    public String m19061d() {
        return this.f6296d;
    }

    /* renamed from: e */
    public int m19060e() {
        return this.f6297e;
    }

    /* renamed from: f */
    public int m19059f() {
        return this.f6298f;
    }

    /* renamed from: g */
    public String[] m19058g() {
        return this.f6299g;
    }

    /* renamed from: h */
    public int m19057h() {
        return this.f6300h;
    }

    /* renamed from: i */
    public int m19056i() {
        return this.f6301i;
    }

    /* renamed from: j */
    public String m19055j() {
        return this.f6302j;
    }

    /* renamed from: k */
    public String m19054k() {
        return this.f6303k;
    }

    /* renamed from: l */
    public String m19053l() {
        return this.f6304l;
    }

    /* renamed from: m */
    public String[] m19052m() {
        return this.f6305m;
    }

    /* renamed from: n */
    public int m19051n() {
        return this.f6306n;
    }

    /* renamed from: o */
    public int m19050o() {
        return this.f6307o;
    }

    /* renamed from: p */
    public int m19049p() {
        return this.f6308p;
    }

    /* renamed from: q */
    public int m19048q() {
        return this.f6309q;
    }

    public String toString() {
        return "JBluetoothInfo{type=" + this.f6293a + ", bluetoothClass=" + this.f6294b + ", address='" + this.f6295c + "', name='" + this.f6296d + "', state=" + this.f6297e + ", rssi=" + this.f6298f + ", uuids=" + Arrays.toString(this.f6299g) + ", advertiseFlag=" + this.f6300h + ", advertisingSid=" + this.f6301i + ", deviceName='" + this.f6302j + "', manufacturer_ids=" + this.f6303k + ", serviceData='" + this.f6304l + "', serviceUuids=" + Arrays.toString(this.f6305m) + ", txPower=" + this.f6306n + ", txPowerLevel=" + this.f6307o + ", primaryPhy=" + this.f6308p + ", secondaryPhy=" + this.f6309q + '}';
    }
}
