package com.flurry.sdk;

import com.flurry.sdk.be;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gb {

    /* renamed from: a  reason: collision with root package name */
    public static final List<jo> f2126a;

    static {
        ArrayList arrayList = new ArrayList();
        f2126a = arrayList;
        arrayList.add(jo.SESSION_ID);
        f2126a.add(jo.SESSION_INFO);
        f2126a.add(jo.REPORTED_ID);
    }

    public static be.b a(File file) {
        try {
            return a(b(file));
        } catch (IOException e2) {
            cy.b("FileWriterUtils", "Invalid frame data file: " + file + " => " + e2.toString());
            be.b bVar = be.b.IOEXCEPTION;
            bVar.f1621g = e2.toString();
            return bVar;
        }
    }

    public static byte[] b(File file) throws IOException {
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read(bArr, 0, length);
            if (read < length) {
                int i2 = length - read;
                while (i2 > 0) {
                    int read2 = fileInputStream.read(bArr2, 0, i2);
                    System.arraycopy(bArr2, 0, bArr, length - i2, read2);
                    i2 -= read2;
                }
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    public static be.b a(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet();
        be.b bVar = be.b.SUCCEED;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                if (bArr.length <= i2) {
                    break;
                }
                if (bArr.length - i2 <= 0) {
                    bVar = be.b.EOF;
                    bVar.f1621g = "EOF frame version";
                    break;
                }
                int i4 = i2 + 1;
                byte[] bArr2 = new byte[3];
                if (bArr.length - i4 < 3) {
                    bVar = be.b.EOF;
                    bVar.f1621g = "EOF frame type";
                    break;
                }
                bArr2[0] = bArr[i4];
                bArr2[1] = bArr[i4 + 1];
                bArr2[2] = bArr[i4 + 2];
                int i5 = i4 + 3;
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr2, 0, bArr3, 1, 3);
                int i6 = ByteBuffer.wrap(bArr3).getInt();
                arrayList.add(jo.a(i6));
                for (jo joVar : f2126a) {
                    if (i6 == joVar.N) {
                        treeSet.add(joVar);
                    }
                }
                if (bArr.length - i5 < 8) {
                    bVar = be.b.EOF;
                    bVar.f1621g = "EOF frame timestamp";
                    break;
                }
                int i7 = i5 + 8;
                if (bArr.length - i7 < 8) {
                    bVar = be.b.EOF;
                    bVar.f1621g = "EOF frame relative timestamp";
                    break;
                }
                int i8 = i7 + 8;
                byte[] bArr4 = new byte[4];
                if (bArr.length - i8 < 4) {
                    bVar = be.b.EOF;
                    bVar.f1621g = "EOF frame payload length";
                    break;
                }
                System.arraycopy(bArr, i8, bArr4, 0, 4);
                int i9 = i8 + 4;
                int i10 = ByteBuffer.wrap(bArr4).getInt();
                byte[] bArr5 = new byte[i10];
                if (bArr.length - i9 < i10) {
                    bVar = be.b.EOF;
                    bVar.f1621g = "EOF frame payload";
                    break;
                }
                System.arraycopy(bArr, i9, bArr5, 0, i10);
                int i11 = i9 + i10;
                try {
                    new JSONObject(new String(bArr5));
                    if (bArr.length - i11 < 4) {
                        bVar = be.b.EOF;
                        bVar.f1621g = "EOF frame checksum";
                        break;
                    }
                    i2 = i11 + 4;
                    i3++;
                } catch (JSONException e2) {
                    cy.b("FileWriterUtils", "Invalid Frame Payload: " + jo.a(i6));
                    be.b bVar2 = be.b.PAYLOAD_ERROR;
                    bVar2.f1621g = e2.toString();
                    bVar = bVar2;
                }
            } catch (Exception | VirtualMachineError e3) {
                cy.b("FileWriterUtils", "Invalid Payload: " + e3.toString());
                be.b bVar3 = be.b.PAYLOAD_ERROR;
                bVar3.f1621g = e3.toString();
                bVar = bVar3;
            }
        }
        if (bVar == be.b.SUCCEED && treeSet.size() < f2126a.size()) {
            bVar = be.b.FRAME_MISSING;
        }
        bVar.f1622h = bArr.length;
        bVar.f1623i = i3;
        bVar.j = arrayList;
        bVar.k = treeSet;
        return bVar;
    }
}
