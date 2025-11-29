package com.github.mjdev.libaums;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.util.Log;
import com.github.mjdev.libaums.d.a;
import com.github.mjdev.libaums.f.b;
import com.github.mjdev.libaums.g.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: UsbMassStorageDevice.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: k  reason: collision with root package name */
    private static final String f5135k = "c";
    private static final int l = 6;
    private static final int m = 80;

    /* renamed from: a  reason: collision with root package name */
    private UsbManager f5136a;

    /* renamed from: b  reason: collision with root package name */
    private UsbDeviceConnection f5137b;

    /* renamed from: c  reason: collision with root package name */
    private UsbDevice f5138c;

    /* renamed from: d  reason: collision with root package name */
    private UsbInterface f5139d;

    /* renamed from: e  reason: collision with root package name */
    private UsbEndpoint f5140e;

    /* renamed from: f  reason: collision with root package name */
    private UsbEndpoint f5141f;

    /* renamed from: g  reason: collision with root package name */
    private a f5142g;

    /* renamed from: h  reason: collision with root package name */
    private b f5143h;

    /* renamed from: i  reason: collision with root package name */
    private List<com.github.mjdev.libaums.f.a> f5144i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private boolean f5145j = false;

    private c(UsbManager usbManager, UsbDevice usbDevice, UsbInterface usbInterface, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        this.f5136a = usbManager;
        this.f5138c = usbDevice;
        this.f5139d = usbInterface;
        this.f5140e = usbEndpoint;
        this.f5141f = usbEndpoint2;
    }

    public static c[] a(Context context) {
        UsbManager usbManager = (UsbManager) context.getSystemService(m4214("횵䂐珑").intern());
        ArrayList arrayList = new ArrayList();
        for (UsbDevice usbDevice : usbManager.getDeviceList().values()) {
            Log.i(f5135k, m4214("횦䂌珆ﾑ횤䃃珆ﾌ횢䃃珗ﾚ횶䂊珐ﾚ훺䃃").intern() + usbDevice);
            int interfaceCount = usbDevice.getInterfaceCount();
            for (int i2 = 0; i2 < interfaceCount; i2++) {
                UsbInterface usbInterface = usbDevice.getInterface(i2);
                Log.i(f5135k, m4214("횦䂌珆ﾑ횤䃃珆ﾌ횢䃃珚ﾑ횴䂆珁ﾙ횡䂀珖ￅ훠").intern() + usbInterface);
                if (usbInterface.getInterfaceClass() == 8 && usbInterface.getInterfaceSubclass() == 6 && usbInterface.getInterfaceProtocol() == 80) {
                    int endpointCount = usbInterface.getEndpointCount();
                    if (endpointCount != 2) {
                        Log.w(f5135k, m4214("횩䂍珇ﾚ횦䂂珐ﾚ훠䂆珝ﾛ횰䂌珚ﾑ횴䃃珐ﾐ횵䂍珇\uffdf훡䃞玓ￍ").intern());
                    }
                    UsbEndpoint usbEndpoint = null;
                    UsbEndpoint usbEndpoint2 = null;
                    for (int i3 = 0; i3 < endpointCount; i3++) {
                        UsbEndpoint endpoint = usbInterface.getEndpoint(i3);
                        Log.i(f5135k, m4214("횦䂌珆ﾑ횤䃃珆ﾌ횢䃃珖ﾑ횤䂓珜ﾖ횮䂗玉\uffdf").intern() + endpoint);
                        if (endpoint.getType() == 2) {
                            if (endpoint.getDirection() == 0) {
                                usbEndpoint2 = endpoint;
                            } else {
                                usbEndpoint = endpoint;
                            }
                        }
                    }
                    if (usbEndpoint2 == null || usbEndpoint == null) {
                        Log.e(f5135k, m4214("횎䂌珇\uffdf횡䂏珟\uffdf횮䂆珖ﾛ횥䂇玓ﾚ횮䂇珃ﾐ횩䂍珇ﾌ훠䂅珜ﾊ횮䂇玒").intern());
                    } else {
                        arrayList.add(new c(usbManager, usbDevice, usbInterface, usbEndpoint, usbEndpoint2));
                    }
                } else {
                    Log.i(f5135k, m4214("횤䂆珅ﾖ횣䂆玓ﾖ횮䂗珖ﾍ횦䂂珐ﾚ훠䂍珜ﾋ훠䂐珆ﾖ횴䂂珑ﾓ횥䃂").intern());
                }
            }
        }
        return (c[]) arrayList.toArray(new c[0]);
    }

    private void f() throws IOException {
        for (com.github.mjdev.libaums.f.c cVar : this.f5143h.a()) {
            com.github.mjdev.libaums.f.a a2 = com.github.mjdev.libaums.f.a.a(cVar, this.f5142g);
            if (a2 != null) {
                this.f5144i.add(a2);
            }
        }
    }

    private void g() throws IOException {
        Log.d(f5135k, m4214("횳䂆珇ﾊ횰䃃珗ﾚ횶䂊珐ﾚ").intern());
        this.f5137b = this.f5136a.openDevice(this.f5138c);
        UsbDeviceConnection usbDeviceConnection = this.f5137b;
        if (usbDeviceConnection == null) {
            throw new IOException(m4214("횤䂆珅ﾖ횣䂆珰ﾐ횮䂍珖ﾜ횴䂊珜ﾑ훠䂊珀\uffdf횮䂖珟ﾓ훡").intern());
        } else if (usbDeviceConnection.claimInterface(this.f5139d, true)) {
            com.github.mjdev.libaums.g.c a2 = d.a(this.f5137b, this.f5141f, this.f5140e);
            byte[] bArr = new byte[1];
            this.f5137b.controlTransfer(161, 254, 0, this.f5139d.getId(), bArr, 1, com.github.mjdev.libaums.g.c.TRANSFER_TIMEOUT);
            String str = f5135k;
            Log.i(str, m4214("획䂢珫\uffdf회䂶珽\uffdf").intern() + ((int) bArr[0]));
            this.f5142g = com.github.mjdev.libaums.d.b.a(a2);
            this.f5142g.init();
            this.f5143h = com.github.mjdev.libaums.f.d.a(this.f5142g);
            f();
        } else {
            throw new IOException(m4214("횣䂌珆ﾓ횤䃃珝ﾐ횴䃃珐ﾓ횡䂊珞\uffdf횩䂍珇ﾚ횲䂅珒ﾜ횥䃂").intern());
        }
    }

    /* renamed from: ًًًًٌٍٍٍٍُُّّْٕٕٖٕٜٛ٘ٗٗٙٚٛ٘ٝٚٔٔٝ٘ٚٗٓ٘ٓٛٚ  reason: not valid java name and contains not printable characters */
    private static int m4213(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-873570506);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍَََُِِِّْٟٕٜٟٖٜٖٖٜٟ٘ٛٚٗٝٞٝ٘٘ٝٔٗٞٝٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4214(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54976));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16611));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29619));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public a b() {
        return this.f5142g;
    }

    public List<com.github.mjdev.libaums.f.a> c() {
        return this.f5144i;
    }

    public UsbDevice d() {
        return this.f5138c;
    }

    public void e() throws IOException {
        if (this.f5136a.hasPermission(this.f5138c)) {
            g();
            this.f5145j = true;
            return;
        }
        throw new IllegalStateException(m4214("획䂊珀ﾌ횩䂍珔\uffdf횰䂆珁ﾒ횩䂐珀ﾖ횯䂍玓ﾋ횯䃃珒ﾜ횣䂆珀ﾌ훠䂖珀ﾝ훠䂇珖ﾉ횩䂀珖ￅ훠").intern() + this.f5138c);
    }

    public void a() {
        Log.d(f5135k, m4214("횣䂏珜ﾌ횥䃃珗ﾚ횶䂊珐ﾚ").intern());
        UsbDeviceConnection usbDeviceConnection = this.f5137b;
        if (usbDeviceConnection != null) {
            if (!usbDeviceConnection.releaseInterface(this.f5139d)) {
                Log.e(f5135k, m4214("횣䂌珆ﾓ횤䃃珝ﾐ횴䃃珁ﾚ횬䂆珒ﾌ횥䃃珚ﾑ횴䂆珁ﾙ횡䂀珖\uffde").intern());
            }
            this.f5137b.close();
            this.f5145j = false;
        }
    }
}
