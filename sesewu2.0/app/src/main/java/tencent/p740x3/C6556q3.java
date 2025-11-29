package tencent.p740x3;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p740x3.C6537p0;

/* renamed from: tencent.x3.q3 */
/* loaded from: classes.dex */
public final class C6556q3 {

    /* renamed from: a */
    public static final List<EnumC6626v6> f24557a;

    static {
        ArrayList arrayList = new ArrayList();
        f24557a = arrayList;
        arrayList.add(EnumC6626v6.SESSION_ID);
        arrayList.add(EnumC6626v6.SESSION_INFO);
        arrayList.add(EnumC6626v6.REPORTED_ID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [tencent.x3.p0$b] */
    /* renamed from: a */
    public static C6537p0.EnumC6539b m1527a(File file) {
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            byte[] bArr2 = new byte[length];
            FileInputStream fileInputStream = new FileInputStream(file);
            int read = fileInputStream.read(bArr, 0, length);
            if (read < length) {
                int i = length - read;
                while (i > 0) {
                    int read2 = fileInputStream.read(bArr2, 0, i);
                    System.arraycopy(bArr2, 0, bArr, length - i, read2);
                    i -= read2;
                }
            }
            fileInputStream.close();
            file = m1526b(bArr);
            return file;
        } catch (IOException e) {
            C6483l1.m1574a(6, "FileWriterUtils", "Invalid frame data file: " + file + " => " + e.toString());
            C6537p0.EnumC6539b bVar = C6537p0.EnumC6539b.IOEXCEPTION;
            bVar.f24522g = e.toString();
            return bVar;
        }
    }

    /* renamed from: b */
    public static C6537p0.EnumC6539b m1526b(byte[] bArr) {
        C6537p0.EnumC6539b bVar = C6537p0.EnumC6539b.PAYLOAD_ERROR;
        C6537p0.EnumC6539b bVar2 = C6537p0.EnumC6539b.SUCCEED;
        C6537p0.EnumC6539b bVar3 = C6537p0.EnumC6539b.EOF;
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet();
        int i = 0;
        int i2 = 0;
        while (bArr.length > i) {
            try {
                if (bArr.length - i > 0) {
                    int i3 = i + 1;
                    byte[] bArr2 = new byte[3];
                    if (bArr.length - i3 >= 3) {
                        bArr2[0] = bArr[i3];
                        bArr2[1] = bArr[i3 + 1];
                        bArr2[2] = bArr[i3 + 2];
                        int i4 = i3 + 3;
                        byte[] bArr3 = new byte[4];
                        System.arraycopy(bArr2, 0, bArr3, 1, 3);
                        int i5 = ByteBuffer.wrap(bArr3).getInt();
                        arrayList.add(EnumC6626v6.m1507a(i5));
                        for (EnumC6626v6 v6Var : f24557a) {
                            if (i5 == v6Var.f24761N) {
                                treeSet.add(v6Var);
                            }
                        }
                        if (bArr.length - i4 >= 8) {
                            int i6 = i4 + 8;
                            if (bArr.length - i6 >= 8) {
                                int i7 = i6 + 8;
                                byte[] bArr4 = new byte[4];
                                if (bArr.length - i7 >= 4) {
                                    System.arraycopy(bArr, i7, bArr4, 0, 4);
                                    int i8 = i7 + 4;
                                    int i9 = ByteBuffer.wrap(bArr4).getInt();
                                    byte[] bArr5 = new byte[i9];
                                    if (bArr.length - i8 >= i9) {
                                        System.arraycopy(bArr, i8, bArr5, 0, i9);
                                        int i10 = i8 + i9;
                                        try {
                                            new JSONObject(new String(bArr5));
                                            if (bArr.length - i10 >= 4) {
                                                i = i10 + 4;
                                                i2++;
                                            } else {
                                                bVar3.f24522g = "EOF frame checksum";
                                            }
                                        } catch (JSONException e) {
                                            C6483l1.m1574a(6, "FileWriterUtils", "Invalid Frame Payload: " + EnumC6626v6.m1507a(i5));
                                            bVar.f24522g = e.toString();
                                        }
                                    } else {
                                        bVar3.f24522g = "EOF frame payload";
                                    }
                                } else {
                                    bVar3.f24522g = "EOF frame payload length";
                                }
                            } else {
                                bVar3.f24522g = "EOF frame relative timestamp";
                            }
                        } else {
                            bVar3.f24522g = "EOF frame timestamp";
                        }
                    } else {
                        bVar3.f24522g = "EOF frame type";
                    }
                } else {
                    bVar3.f24522g = "EOF frame version";
                }
                bVar = bVar3;
            } catch (Exception | VirtualMachineError e2) {
                C6483l1.m1574a(6, "FileWriterUtils", "Invalid Payload: " + e2.toString());
                bVar.f24522g = e2.toString();
            }
        }
        bVar = bVar2;
        if (bVar == bVar2 && treeSet.size() < f24557a.size()) {
            bVar = C6537p0.EnumC6539b.FRAME_MISSING;
        }
        bVar.f24523h = bArr.length;
        bVar.f24524i = i2;
        bVar.f24525j = arrayList;
        bVar.f24526k = treeSet;
        return bVar;
    }
}
