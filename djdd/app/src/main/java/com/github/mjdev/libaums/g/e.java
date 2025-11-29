package com.github.mjdev.libaums.g;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbRequest;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: UsbRequestCommunication.java */
/* loaded from: classes.dex */
class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private UsbDeviceConnection f5302a;

    /* renamed from: b  reason: collision with root package name */
    private UsbRequest f5303b;

    /* renamed from: c  reason: collision with root package name */
    private UsbRequest f5304c;

    /* renamed from: d  reason: collision with root package name */
    private ByteBuffer f5305d = ByteBuffer.allocate(131072);

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        this.f5302a = usbDeviceConnection;
        UsbRequest usbRequest = new UsbRequest();
        usbRequest.initialize(usbDeviceConnection, usbEndpoint);
        this.f5303b = usbRequest;
        UsbRequest usbRequest2 = new UsbRequest();
        usbRequest2.initialize(usbDeviceConnection, usbEndpoint2);
        this.f5304c = usbRequest2;
    }

    /* renamed from: ًٌٌٍٍَُُِّّْْْْٕٜٜٖٛٞٞٗٗٚٗٝٝٙٝٙ٘ٓٛٔٔٞٓٙٛ  reason: not valid java name and contains not printable characters */
    private static int m4323(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1485183557;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍُِّْْْْٜٟٜٟٜٕٜٜٕٖٖٗٛ٘ٝٛ٘ٓ٘ٞٙٓٞٝٙٚ٘  reason: not valid java name and contains not printable characters */
    private static String m4324(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24475));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32385));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21007));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.g.c
    public synchronized int a(ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        this.f5305d.clear();
        this.f5305d.limit(remaining);
        if (this.f5304c.queue(this.f5305d, remaining)) {
            UsbRequest requestWait = this.f5302a.requestWait();
            if (requestWait == this.f5304c) {
                this.f5305d.flip();
                byteBuffer.put(this.f5305d);
            } else {
                throw new IOException(m4324("忩绤剾ﾊ忾绲剻ﾨ忺绨剻\uffdf忽绠剦ﾓ忾绥刮\uffdf忉绤剾ﾊ忾绲剻ￅ徻").intern() + requestWait);
            }
        } else {
            throw new IOException(m4324("忞绳剽ﾐ忩纡剾ﾊ忾维剪ﾖ念绦刯ﾍ忾绰剺ﾚ忨绵刡").intern());
        }
        return this.f5305d.limit();
    }

    @Override // com.github.mjdev.libaums.g.c
    public synchronized int b(ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        int position = byteBuffer.position();
        this.f5305d.clear();
        this.f5305d.put(byteBuffer);
        if (this.f5303b.queue(this.f5305d, remaining)) {
            UsbRequest requestWait = this.f5302a.requestWait();
            if (requestWait == this.f5303b) {
                byteBuffer.position(position + this.f5305d.position());
            } else {
                throw new IOException(m4324("忩绤剾ﾊ忾绲剻ﾨ忺绨剻\uffdf忽绠剦ﾓ忾绥刮\uffdf忉绤剾ﾊ忾绲剻ￅ徻").intern() + requestWait);
            }
        } else {
            throw new IOException(m4324("忞绳剽ﾐ忩纡剾ﾊ忾维剪ﾖ念绦刯ﾍ忾绰剺ﾚ忨绵刡").intern());
        }
        return this.f5305d.position();
    }
}
