package p067e.p452u.p455b.p456a.p457a.p459b.p460a;

import com.flurry.android.Constants;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: Utils.java */
/* renamed from: e.u.b.a.a.b.a.d */
/* loaded from: classes2.dex */
public final class C6077d {
    /* renamed from: a */
    public static int m963a(long j) {
        int i = (int) j;
        if (i == j) {
            return i;
        }
        throw new ArithmeticException("integer overflow");
    }

    /* renamed from: b */
    public static long m959b(int i) {
        return i & 4294967295L;
    }

    /* renamed from: b */
    public static String m957b(ByteBuffer byteBuffer) throws UnsupportedEncodingException {
        int i = byteBuffer.get() & Constants.UNKNOWN;
        m964a(i, 255);
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new String(bArr, "UTF-8");
    }

    /* renamed from: c */
    public static String m956c(ByteBuffer byteBuffer) throws UnsupportedEncodingException {
        int i = byteBuffer.getShort() & ISelectionInterface.HELD_NOTHING;
        m964a(i, 32767);
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new String(bArr, "UTF-8");
    }

    /* renamed from: a */
    public static byte[] m960a(ByteBuffer byteBuffer) {
        int i = byteBuffer.getShort() & ISelectionInterface.HELD_NOTHING;
        m965a(i);
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: a */
    public static void m962a(DataOutputStream dataOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m964a(bytes.length, 255);
        dataOutputStream.writeByte(bytes.length);
        dataOutputStream.write(bytes);
    }

    /* renamed from: b */
    public static void m958b(DataOutputStream dataOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m964a(bytes.length, 32767);
        m961a(dataOutputStream, bytes);
    }

    /* renamed from: a */
    public static void m961a(DataOutputStream dataOutputStream, byte[] bArr) throws IOException {
        m965a(bArr.length);
        dataOutputStream.writeShort((short) bArr.length);
        dataOutputStream.write(bArr);
    }

    /* renamed from: a */
    public static void m965a(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Byte arrays may not be empty");
        } else if (i > 32767) {
            throw new IllegalArgumentException("Illegal byte array length: " + i);
        }
    }

    /* renamed from: a */
    public static void m964a(int i, int i2) {
        if (i == 0) {
            throw new IllegalArgumentException("Strings may not be empty");
        } else if (i > i2) {
            throw new IllegalArgumentException("Illegal string length: " + i);
        }
    }
}
