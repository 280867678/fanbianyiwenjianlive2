package com.github.mjdev.libaums.g;

import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: HoneyCombMr1Communication.java */
/* loaded from: classes.dex */
class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private UsbDeviceConnection f5293a;

    /* renamed from: b  reason: collision with root package name */
    private UsbEndpoint f5294b;

    /* renamed from: c  reason: collision with root package name */
    private UsbEndpoint f5295c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(UsbDeviceConnection usbDeviceConnection, UsbEndpoint usbEndpoint, UsbEndpoint usbEndpoint2) {
        this.f5293a = usbDeviceConnection;
        this.f5294b = usbEndpoint;
        this.f5295c = usbEndpoint2;
    }

    /* renamed from: ًًٌٌٌٌٌٌٍٍَََُُُُِِِِّّْْْٖٜٜٚٓٗٞٚٓٛٗٚٓٔ  reason: not valid java name and contains not printable characters */
    private static int m4313(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-431644257);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍَّّْٖٜٖٕٕٕٖٟٟٖٜٖٞٚٔٔٙ٘ٗٚ٘ٓٙٔٙٙٗٝٚٙ  reason: not valid java name and contains not printable characters */
    private static String m4314(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10961));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23630));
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
        int position = byteBuffer.position();
        if (position == 0) {
            int bulkTransfer = this.f5293a.bulkTransfer(this.f5295c, byteBuffer.array(), byteBuffer.remaining(), c.TRANSFER_TIMEOUT);
            if (bulkTransfer != -1) {
                byteBuffer.position(byteBuffer.position() + bulkTransfer);
                return bulkTransfer;
            }
            throw new IOException(m4314("⪒䣇尻ﾓ⪵䢈尼ﾚ⪰䣌屮ﾙ⪣䣇尣\uffdf⪥䣇屮ﾛ⪴䣞尧ﾜ⪴䢄屮ﾍ⪴䣛尻ﾓ⪥䢈屳ￂ⫱䢅屿").intern());
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        int bulkTransfer2 = this.f5293a.bulkTransfer(this.f5295c, bArr, byteBuffer.remaining(), c.TRANSFER_TIMEOUT);
        if (bulkTransfer2 != -1) {
            System.arraycopy(bArr, 0, byteBuffer.array(), position, bulkTransfer2);
            byteBuffer.position(byteBuffer.position() + bulkTransfer2);
            return bulkTransfer2;
        }
        throw new IOException(m4314("⪒䣇尻ﾓ⪵䢈尠ﾐ⪥䢈尼ﾚ⪰䣌屮ﾙ⪣䣇尣\uffdf⪵䣍尸ﾖ⪲䣍屢\uffdf⪣䣍尽ﾊ⪽䣜屮ￂ⫬䢈屣ￎ").intern());
    }

    @Override // com.github.mjdev.libaums.g.c
    public int b(ByteBuffer byteBuffer) throws IOException {
        int position = byteBuffer.position();
        String intern = m4314("⪒䣇尻ﾓ⪵䢈尠ﾐ⪥䢈尹ﾍ⪸䣜尫\uffdf⪥䣇屮ﾛ⪴䣞尧ﾜ⪴䢄屮ﾍ⪴䣛尻ﾓ⪥䢈屳ￂ⫱䢅屿").intern();
        if (position == 0) {
            int bulkTransfer = this.f5293a.bulkTransfer(this.f5294b, byteBuffer.array(), byteBuffer.remaining(), c.TRANSFER_TIMEOUT);
            if (bulkTransfer != -1) {
                byteBuffer.position(byteBuffer.position() + bulkTransfer);
                return bulkTransfer;
            }
            throw new IOException(intern);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        System.arraycopy(byteBuffer.array(), position, bArr, 0, byteBuffer.remaining());
        int bulkTransfer2 = this.f5293a.bulkTransfer(this.f5294b, bArr, byteBuffer.remaining(), c.TRANSFER_TIMEOUT);
        if (bulkTransfer2 != -1) {
            byteBuffer.position(byteBuffer.position() + bulkTransfer2);
            return bulkTransfer2;
        }
        throw new IOException(intern);
    }
}
