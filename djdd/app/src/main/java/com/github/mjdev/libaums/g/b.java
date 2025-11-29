package com.github.mjdev.libaums.g;

import android.annotation.TargetApi;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import com.github.mjdev.libaums.ErrNo;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: JellyBeanMr2Communication.java */
@TargetApi(18)
/* loaded from: classes.dex */
class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private UsbDeviceConnection f5296a;

    /* renamed from: b  reason: collision with root package name */
    private UsbEndpoint f5297b;

    /* renamed from: c  reason: collision with root package name */
    private UsbEndpoint f5298c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        this.f5296a = usbDeviceConnection;
        this.f5297b = usbEndpoint;
        this.f5298c = usbEndpoint2;
    }

    /* renamed from: ًٌٍََََُُِِِّّّْْٟٟٕٕٕٖٕٖٚٛٞٞٗٙٞٛ٘ٝ٘ٓٗٚٔ  reason: not valid java name and contains not printable characters */
    private static int m4315(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-778170192);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍََُُُُّٟٜٞ٘ٝٞٙٗ٘ٗ٘ٝٗ٘ٙٓٙٚٞٛٛٝٛٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4316(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49274));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46824));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27471));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.g.c
    public int a(ByteBuffer byteBuffer) throws IOException {
        int bulkTransfer = this.f5296a.bulkTransfer(this.f5298c, byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining(), c.TRANSFER_TIMEOUT);
        if (bulkTransfer != -1) {
            byteBuffer.position(byteBuffer.position() + bulkTransfer);
            return bulkTransfer;
        }
        throw new IOException(m4316("쀹뚇欺ﾓ쀞뛈次ﾐ쀎뛈欽ﾚ쀛뚌歯ﾙ쀈뚇欢\uffdf쀞뚍欹ﾖ쀙뚍正\uffdf쀈뚍欼ﾊ쀖뚜歯ￂ쁇뛈止ￎ쁚뚍欽ﾍ쀔뚇歯").intern() + ErrNo.a() + m4316("쁚").intern() + ErrNo.b());
    }

    @Override // com.github.mjdev.libaums.g.c
    public int b(ByteBuffer byteBuffer) throws IOException {
        int bulkTransfer = this.f5296a.bulkTransfer(this.f5297b, byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining(), c.TRANSFER_TIMEOUT);
        if (bulkTransfer != -1) {
            byteBuffer.position(byteBuffer.position() + bulkTransfer);
            return bulkTransfer;
        }
        throw new IOException(m4316("쀹뚇欺ﾓ쀞뛈次ﾐ쀎뛈欸ﾍ쀓뚜欪\uffdf쀎뚇歯ﾛ쀟뚞欦ﾜ쀟뛄歯ﾍ쀟뚛欺ﾓ쀎뛈歲ￂ쁚뛅歾\uffdf쀟뚚欽ﾑ쀕뛈").intern() + ErrNo.a() + m4316("쁚").intern() + ErrNo.b());
    }
}
