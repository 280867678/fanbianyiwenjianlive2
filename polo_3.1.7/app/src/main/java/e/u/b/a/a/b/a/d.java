package e.u.b.a.a.b.a;

import com.flurry.android.Constants;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public final class d {
    public static int a(long j) {
        int i2 = (int) j;
        if (i2 == j) {
            return i2;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static long b(int i2) {
        return i2 & 4294967295L;
    }

    public static String b(ByteBuffer byteBuffer) throws UnsupportedEncodingException {
        int i2 = byteBuffer.get() & Constants.UNKNOWN;
        a(i2, 255);
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return new String(bArr, "UTF-8");
    }

    public static String c(ByteBuffer byteBuffer) throws UnsupportedEncodingException {
        int i2 = byteBuffer.getShort() & ISelectionInterface.HELD_NOTHING;
        a(i2, 32767);
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return new String(bArr, "UTF-8");
    }

    public static byte[] a(ByteBuffer byteBuffer) {
        int i2 = byteBuffer.getShort() & ISelectionInterface.HELD_NOTHING;
        a(i2);
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static void a(DataOutputStream dataOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        a(bytes.length, 255);
        dataOutputStream.writeByte(bytes.length);
        dataOutputStream.write(bytes);
    }

    public static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        a(bytes.length, 32767);
        a(dataOutputStream, bytes);
    }

    public static void a(DataOutputStream dataOutputStream, byte[] bArr) throws IOException {
        a(bArr.length);
        dataOutputStream.writeShort((short) bArr.length);
        dataOutputStream.write(bArr);
    }

    public static void a(int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("Byte arrays may not be empty");
        } else if (i2 > 32767) {
            throw new IllegalArgumentException("Illegal byte array length: " + i2);
        }
    }

    public static void a(int i2, int i3) {
        if (i2 == 0) {
            throw new IllegalArgumentException("Strings may not be empty");
        } else if (i2 > i3) {
            throw new IllegalArgumentException("Illegal string length: " + i2);
        }
    }
}
