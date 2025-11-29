package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1921u9;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.cd */
/* loaded from: classes6.dex */
public final class C1282cd {
    public static final List<EnumC1430gg> OooO00o;

    static {
        ArrayList arrayList = new ArrayList();
        OooO00o = arrayList;
        arrayList.add(EnumC1430gg.SESSION_ID);
        OooO00o.add(EnumC1430gg.SESSION_INFO);
        OooO00o.add(EnumC1430gg.REPORTED_ID);
    }

    public static C1921u9.OooO0O0 OooO00o(File file) {
        try {
            return OooO0O0(OooO0OO(file));
        } catch (IOException e) {
            C1779qa.OooO("FileWriterUtils", "Invalid frame data file: " + file + " => " + e.toString());
            C1921u9.OooO0O0 oooO0O0 = C1921u9.OooO0O0.IOEXCEPTION;
            oooO0O0.OooO0Oo = e.toString();
            return oooO0O0;
        }
    }

    public static C1921u9.OooO0O0 OooO0O0(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet();
        C1921u9.OooO0O0 oooO0O0 = C1921u9.OooO0O0.SUCCEED;
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (bArr.length <= i) {
                    break;
                }
                if (bArr.length - i <= 0) {
                    oooO0O0 = C1921u9.OooO0O0.EOF;
                    oooO0O0.OooO0Oo = "EOF frame version";
                    break;
                }
                int i3 = i + 1;
                byte[] bArr2 = new byte[3];
                if (bArr.length - i3 < 3) {
                    oooO0O0 = C1921u9.OooO0O0.EOF;
                    oooO0O0.OooO0Oo = "EOF frame type";
                    break;
                }
                bArr2[0] = bArr[i3];
                bArr2[1] = bArr[i3 + 1];
                bArr2[2] = bArr[i3 + 2];
                int i4 = i3 + 3;
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr2, 0, bArr3, 1, 3);
                int i5 = ByteBuffer.wrap(bArr3).getInt();
                arrayList.add(EnumC1430gg.OooO00o(i5));
                for (EnumC1430gg ggVar : OooO00o) {
                    if (i5 == ggVar.OooO0Oo) {
                        treeSet.add(ggVar);
                    }
                }
                if (bArr.length - i4 < 8) {
                    oooO0O0 = C1921u9.OooO0O0.EOF;
                    oooO0O0.OooO0Oo = "EOF frame timestamp";
                    break;
                }
                int i6 = i4 + 8;
                if (bArr.length - i6 < 8) {
                    oooO0O0 = C1921u9.OooO0O0.EOF;
                    oooO0O0.OooO0Oo = "EOF frame relative timestamp";
                    break;
                }
                int i7 = i6 + 8;
                byte[] bArr4 = new byte[4];
                if (bArr.length - i7 < 4) {
                    oooO0O0 = C1921u9.OooO0O0.EOF;
                    oooO0O0.OooO0Oo = "EOF frame payload length";
                    break;
                }
                System.arraycopy(bArr, i7, bArr4, 0, 4);
                int i8 = i7 + 4;
                int i9 = ByteBuffer.wrap(bArr4).getInt();
                byte[] bArr5 = new byte[i9];
                if (bArr.length - i8 < i9) {
                    oooO0O0 = C1921u9.OooO0O0.EOF;
                    oooO0O0.OooO0Oo = "EOF frame payload";
                    break;
                }
                System.arraycopy(bArr, i8, bArr5, 0, i9);
                int i10 = i8 + i9;
                try {
                    new JSONObject(new String(bArr5));
                    if (bArr.length - i10 < 4) {
                        oooO0O0 = C1921u9.OooO0O0.EOF;
                        oooO0O0.OooO0Oo = "EOF frame checksum";
                        break;
                    }
                    i = i10 + 4;
                    i2++;
                } catch (JSONException e) {
                    C1779qa.OooO("FileWriterUtils", "Invalid Frame Payload: " + EnumC1430gg.OooO00o(i5));
                    C1921u9.OooO0O0 oooO0O02 = C1921u9.OooO0O0.PAYLOAD_ERROR;
                    oooO0O02.OooO0Oo = e.toString();
                    oooO0O0 = oooO0O02;
                }
            } catch (Exception | VirtualMachineError e2) {
                C1779qa.OooO("FileWriterUtils", "Invalid Payload: " + e2.toString());
                C1921u9.OooO0O0 oooO0O03 = C1921u9.OooO0O0.PAYLOAD_ERROR;
                oooO0O03.OooO0Oo = e2.toString();
                oooO0O0 = oooO0O03;
            }
        }
        if (oooO0O0 == C1921u9.OooO0O0.SUCCEED && treeSet.size() < OooO00o.size()) {
            oooO0O0 = C1921u9.OooO0O0.FRAME_MISSING;
        }
        oooO0O0.OooO0o0 = bArr.length;
        oooO0O0.OooO0o = i2;
        oooO0O0.OooO0oO = arrayList;
        oooO0O0.OooO0oo = treeSet;
        return oooO0O0;
    }

    public static byte[] OooO0OO(File file) throws IOException {
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read(bArr, 0, length);
            if (read < length) {
                int i = length - read;
                while (i > 0) {
                    int read2 = fileInputStream.read(bArr2, 0, i);
                    System.arraycopy(bArr2, 0, bArr, length - i, read2);
                    i -= read2;
                }
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }
}
