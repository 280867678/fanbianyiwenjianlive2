package com.tencent.liteav.network.p382a.p383a;

import com.tencent.liteav.network.p382a.C12852a;
import com.tencent.liteav.network.p382a.C12862e;
import com.tencent.liteav.network.p382a.p384b.C12858a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashSet;

/* renamed from: com.tencent.liteav.network.a.a.b */
/* loaded from: classes5.dex */
public final class C12855b {
    /* renamed from: a */
    public static byte[] m28178a(String str, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        C12858a aVar = new C12858a();
        aVar.m28170a(8);
        try {
            dataOutputStream.writeShort((short) i);
            dataOutputStream.writeShort((short) aVar.m28171a());
            dataOutputStream.writeShort(1);
            dataOutputStream.writeShort(0);
            dataOutputStream.writeShort(0);
            dataOutputStream.writeShort(0);
            dataOutputStream.flush();
            m28173b(byteArrayOutputStream, str);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    private static void m28179a(OutputStream outputStream, String str) throws IOException {
        for (String str2 : str.split("[.。．｡]")) {
            byte[] bytes = IDN.toASCII(str2).getBytes();
            outputStream.write(bytes.length);
            outputStream.write(bytes, 0, bytes.length);
        }
        outputStream.write(0);
    }

    /* renamed from: b */
    private static void m28173b(OutputStream outputStream, String str) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        m28179a(outputStream, str);
        dataOutputStream.writeShort(1);
        dataOutputStream.writeShort(1);
    }

    /* renamed from: a */
    public static C12862e[] m28177a(byte[] bArr, int i, String str) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        int readUnsignedShort = dataInputStream.readUnsignedShort();
        if (readUnsignedShort == i) {
            int readUnsignedShort2 = dataInputStream.readUnsignedShort();
            boolean z = true;
            boolean z2 = ((readUnsignedShort2 >> 8) & 1) == 1;
            if (((readUnsignedShort2 >> 7) & 1) != 1) {
                z = false;
            }
            if (!z || !z2) {
                throw new C12852a(str, "the dns server cant support recursion ");
            }
            int readUnsignedShort3 = dataInputStream.readUnsignedShort();
            int readUnsignedShort4 = dataInputStream.readUnsignedShort();
            dataInputStream.readUnsignedShort();
            dataInputStream.readUnsignedShort();
            m28180a(dataInputStream, bArr, readUnsignedShort3);
            return m28174b(dataInputStream, bArr, readUnsignedShort4);
        }
        throw new C12852a(str, "the answer id " + readUnsignedShort + " is not match " + i);
    }

    /* renamed from: a */
    private static String m28181a(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        int readUnsignedByte = dataInputStream.readUnsignedByte();
        if ((readUnsignedByte & 192) == 192) {
            int readUnsignedByte2 = ((readUnsignedByte & 63) << 8) + dataInputStream.readUnsignedByte();
            HashSet hashSet = new HashSet();
            hashSet.add(Integer.valueOf(readUnsignedByte2));
            return m28176a(bArr, readUnsignedByte2, hashSet);
        } else if (readUnsignedByte == 0) {
            return "";
        } else {
            byte[] bArr2 = new byte[readUnsignedByte];
            dataInputStream.readFully(bArr2);
            String unicode = IDN.toUnicode(new String(bArr2));
            String a = m28181a(dataInputStream, bArr);
            if (a.length() <= 0) {
                return unicode;
            }
            return unicode + "." + a;
        }
    }

    /* renamed from: a */
    private static String m28176a(byte[] bArr, int i, HashSet<Integer> hashSet) throws IOException {
        int i2 = bArr[i] & 255;
        if ((i2 & 192) == 192) {
            int i3 = ((i2 & 63) << 8) + (bArr[i + 1] & 255);
            if (!hashSet.contains(Integer.valueOf(i3))) {
                hashSet.add(Integer.valueOf(i3));
                return m28176a(bArr, i3, hashSet);
            }
            throw new C12852a("", "Cyclic offsets detected.");
        } else if (i2 == 0) {
            return "";
        } else {
            int i4 = i + 1;
            String str = new String(bArr, i4, i2);
            String a = m28176a(bArr, i4 + i2, hashSet);
            if (a.length() <= 0) {
                return str;
            }
            return str + "." + a;
        }
    }

    /* renamed from: a */
    private static void m28180a(DataInputStream dataInputStream, byte[] bArr, int i) throws IOException {
        while (true) {
            int i2 = i - 1;
            if (i > 0) {
                m28181a(dataInputStream, bArr);
                dataInputStream.readUnsignedShort();
                dataInputStream.readUnsignedShort();
                i = i2;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private static C12862e[] m28174b(DataInputStream dataInputStream, byte[] bArr, int i) throws IOException {
        C12862e[] eVarArr = new C12862e[i];
        int i2 = 0;
        while (true) {
            i--;
            if (i <= 0) {
                return eVarArr;
            }
            i2++;
            eVarArr[i2] = m28175b(dataInputStream, bArr);
        }
    }

    /* renamed from: b */
    private static C12862e m28175b(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        String str;
        m28181a(dataInputStream, bArr);
        int readUnsignedShort = dataInputStream.readUnsignedShort();
        dataInputStream.readUnsignedShort();
        long readUnsignedShort2 = (dataInputStream.readUnsignedShort() << 16) + dataInputStream.readUnsignedShort();
        int readUnsignedShort3 = dataInputStream.readUnsignedShort();
        if (readUnsignedShort == 1) {
            byte[] bArr2 = new byte[4];
            dataInputStream.readFully(bArr2);
            str = InetAddress.getByAddress(bArr2).getHostAddress();
        } else if (readUnsignedShort != 5) {
            str = null;
            for (int i = 0; i < readUnsignedShort3; i++) {
                dataInputStream.readByte();
            }
        } else {
            str = m28181a(dataInputStream, bArr);
        }
        if (str != null) {
            return new C12862e(str, readUnsignedShort, (int) readUnsignedShort2, System.currentTimeMillis() / 1000);
        }
        throw new UnknownHostException("no record");
    }
}
