package com.flurry.sdk;

import com.flurry.sdk.C1050be;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gb */
/* loaded from: classes.dex */
public final class C1289gb {

    /* renamed from: a */
    public static final List<EnumC1395jo> f2940a;

    static {
        ArrayList arrayList = new ArrayList();
        f2940a = arrayList;
        arrayList.add(EnumC1395jo.SESSION_ID);
        f2940a.add(EnumC1395jo.SESSION_INFO);
        f2940a.add(EnumC1395jo.REPORTED_ID);
    }

    /* renamed from: a */
    public static C1050be.EnumC1052b m19379a(File file) {
        try {
            return m19378a(m19377b(file));
        } catch (IOException e) {
            C1150cy.m19601b("FileWriterUtils", "Invalid frame data file: " + file + " => " + e.toString());
            C1050be.EnumC1052b bVar = C1050be.EnumC1052b.IOEXCEPTION;
            bVar.f2390g = e.toString();
            return bVar;
        }
    }

    /* renamed from: b */
    public static byte[] m19377b(File file) throws IOException {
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

    /* renamed from: a */
    public static C1050be.EnumC1052b m19378a(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet();
        C1050be.EnumC1052b bVar = C1050be.EnumC1052b.SUCCEED;
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (bArr.length <= i) {
                    break;
                }
                if (bArr.length - i <= 0) {
                    bVar = C1050be.EnumC1052b.EOF;
                    bVar.f2390g = "EOF frame version";
                    break;
                }
                int i3 = i + 1;
                byte[] bArr2 = new byte[3];
                if (bArr.length - i3 < 3) {
                    bVar = C1050be.EnumC1052b.EOF;
                    bVar.f2390g = "EOF frame type";
                    break;
                }
                bArr2[0] = bArr[i3];
                bArr2[1] = bArr[i3 + 1];
                bArr2[2] = bArr[i3 + 2];
                int i4 = i3 + 3;
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr2, 0, bArr3, 1, 3);
                int i5 = ByteBuffer.wrap(bArr3).getInt();
                arrayList.add(EnumC1395jo.m19327a(i5));
                for (EnumC1395jo joVar : f2940a) {
                    if (i5 == joVar.f3155N) {
                        treeSet.add(joVar);
                    }
                }
                if (bArr.length - i4 < 8) {
                    bVar = C1050be.EnumC1052b.EOF;
                    bVar.f2390g = "EOF frame timestamp";
                    break;
                }
                int i6 = i4 + 8;
                if (bArr.length - i6 < 8) {
                    bVar = C1050be.EnumC1052b.EOF;
                    bVar.f2390g = "EOF frame relative timestamp";
                    break;
                }
                int i7 = i6 + 8;
                byte[] bArr4 = new byte[4];
                if (bArr.length - i7 < 4) {
                    bVar = C1050be.EnumC1052b.EOF;
                    bVar.f2390g = "EOF frame payload length";
                    break;
                }
                System.arraycopy(bArr, i7, bArr4, 0, 4);
                int i8 = i7 + 4;
                int i9 = ByteBuffer.wrap(bArr4).getInt();
                byte[] bArr5 = new byte[i9];
                if (bArr.length - i8 < i9) {
                    bVar = C1050be.EnumC1052b.EOF;
                    bVar.f2390g = "EOF frame payload";
                    break;
                }
                System.arraycopy(bArr, i8, bArr5, 0, i9);
                int i10 = i8 + i9;
                try {
                    new JSONObject(new String(bArr5));
                    if (bArr.length - i10 < 4) {
                        bVar = C1050be.EnumC1052b.EOF;
                        bVar.f2390g = "EOF frame checksum";
                        break;
                    }
                    i = i10 + 4;
                    i2++;
                } catch (JSONException e) {
                    C1150cy.m19601b("FileWriterUtils", "Invalid Frame Payload: " + EnumC1395jo.m19327a(i5));
                    C1050be.EnumC1052b bVar2 = C1050be.EnumC1052b.PAYLOAD_ERROR;
                    bVar2.f2390g = e.toString();
                    bVar = bVar2;
                }
            } catch (Exception | VirtualMachineError e2) {
                C1150cy.m19601b("FileWriterUtils", "Invalid Payload: " + e2.toString());
                C1050be.EnumC1052b bVar3 = C1050be.EnumC1052b.PAYLOAD_ERROR;
                bVar3.f2390g = e2.toString();
                bVar = bVar3;
            }
        }
        if (bVar == C1050be.EnumC1052b.SUCCEED && treeSet.size() < f2940a.size()) {
            bVar = C1050be.EnumC1052b.FRAME_MISSING;
        }
        bVar.f2391h = bArr.length;
        bVar.f2392i = i2;
        bVar.f2393j = arrayList;
        bVar.f2394k = treeSet;
        return bVar;
    }
}
