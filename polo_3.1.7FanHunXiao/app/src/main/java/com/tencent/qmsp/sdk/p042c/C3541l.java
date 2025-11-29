package com.tencent.qmsp.sdk.p042c;

import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.qmsp.sdk.p045f.C3573k;

/* renamed from: com.tencent.qmsp.sdk.c.l */
/* loaded from: classes2.dex */
public class C3541l {

    /* renamed from: a */
    public static final byte[] f10547a = {96, 110, -109, 82, 109, 2, 36, -77, 108, 59, -80, 10, 112, 122, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, -67};

    /* renamed from: a */
    public String m12204a(byte[] bArr) {
        return C3573k.m12111a(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m12205a(java.lang.String r4, byte[] r5, java.lang.String r6, int r7) {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            if (r6 != 0) goto L_0x000a
            byte[] r6 = com.tencent.qmsp.sdk.p042c.C3541l.f10547a     // Catch: all -> 0x003f, IOException -> 0x0041
            java.lang.String r6 = r3.m12204a(r6)     // Catch: all -> 0x003f, IOException -> 0x0041
        L_0x000a:
            com.tencent.qmsp.sdk.f.b r2 = new com.tencent.qmsp.sdk.f.b     // Catch: all -> 0x003f, IOException -> 0x0041
            r2.<init>()     // Catch: all -> 0x003f, IOException -> 0x0041
            byte[] r6 = r6.getBytes()     // Catch: all -> 0x003f, IOException -> 0x0041
            byte[] r5 = r2.m12128a(r5, r6)     // Catch: all -> 0x003f, IOException -> 0x0041
            if (r5 != 0) goto L_0x001a
            return r0
        L_0x001a:
            java.io.DataOutputStream r6 = new java.io.DataOutputStream     // Catch: all -> 0x003f, IOException -> 0x0041
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: all -> 0x003f, IOException -> 0x0041
            r2.<init>(r4)     // Catch: all -> 0x003f, IOException -> 0x0041
            r6.<init>(r2)     // Catch: all -> 0x003f, IOException -> 0x0041
            r4 = 305419896(0x12345678, float:5.6904566E-28)
            r6.writeInt(r4)     // Catch: IOException -> 0x003d, all -> 0x0051
            r6.writeInt(r7)     // Catch: IOException -> 0x003d, all -> 0x0051
            r4 = 1
            r6.writeInt(r4)     // Catch: IOException -> 0x003d, all -> 0x0051
            r6.write(r5)     // Catch: IOException -> 0x003d, all -> 0x0051
            r6.close()     // Catch: IOException -> 0x0038
            goto L_0x003c
        L_0x0038:
            r5 = move-exception
            r5.printStackTrace()
        L_0x003c:
            return r4
        L_0x003d:
            r4 = move-exception
            goto L_0x0043
        L_0x003f:
            r4 = move-exception
            goto L_0x0053
        L_0x0041:
            r4 = move-exception
            r6 = r1
        L_0x0043:
            r4.printStackTrace()     // Catch: all -> 0x0051
            if (r6 == 0) goto L_0x0050
            r6.close()     // Catch: IOException -> 0x004c
            goto L_0x0050
        L_0x004c:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0050:
            return r0
        L_0x0051:
            r4 = move-exception
            r1 = r6
        L_0x0053:
            if (r1 == 0) goto L_0x005d
            r1.close()     // Catch: IOException -> 0x0059
            goto L_0x005d
        L_0x0059:
            r5 = move-exception
            r5.printStackTrace()
        L_0x005d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3541l.m12205a(java.lang.String, byte[], java.lang.String, int):boolean");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m12206a(java.lang.String r6, java.lang.String r7, int r8) {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r6 = r0.exists()
            r1 = 0
            if (r6 != 0) goto L_0x000d
            return r1
        L_0x000d:
            java.io.DataInputStream r6 = new java.io.DataInputStream     // Catch: all -> 0x00a3, IOException -> 0x00a5
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x00a3, IOException -> 0x00a5
            r2.<init>(r0)     // Catch: all -> 0x00a3, IOException -> 0x00a5
            r6.<init>(r2)     // Catch: all -> 0x00a3, IOException -> 0x00a5
            int r0 = r6.available()     // Catch: IOException -> 0x00a1, all -> 0x00b6
            r2 = 12
            if (r0 <= r2) goto L_0x0098
            r3 = 102400(0x19000, float:1.43493E-40)
            if (r0 <= r3) goto L_0x0026
            goto L_0x0098
        L_0x0026:
            int r3 = r6.readInt()     // Catch: IOException -> 0x00a1, all -> 0x00b6
            r4 = 305419896(0x12345678, float:5.6904566E-28)
            if (r3 == r4) goto L_0x0038
            r6.close()     // Catch: IOException -> 0x0033
            goto L_0x0037
        L_0x0033:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0037:
            return r1
        L_0x0038:
            int r3 = r6.readInt()     // Catch: IOException -> 0x00a1, all -> 0x00b6
            if (r3 <= 0) goto L_0x008f
            if (r3 <= r8) goto L_0x0041
            goto L_0x008f
        L_0x0041:
            int r8 = r6.readInt()     // Catch: IOException -> 0x00a1, all -> 0x00b6
            r3 = 1
            if (r8 == r3) goto L_0x0051
            r6.close()     // Catch: IOException -> 0x004c
            goto L_0x0050
        L_0x004c:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0050:
            return r1
        L_0x0051:
            int r0 = r0 - r2
            byte[] r8 = new byte[r0]     // Catch: IOException -> 0x00a1, all -> 0x00b6
            int r0 = r8.length     // Catch: IOException -> 0x00a1, all -> 0x00b6
            int r2 = r6.read(r8)     // Catch: IOException -> 0x00a1, all -> 0x00b6
            if (r0 == r2) goto L_0x0064
            r6.close()     // Catch: IOException -> 0x005f
            goto L_0x0063
        L_0x005f:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0063:
            return r1
        L_0x0064:
            if (r7 != 0) goto L_0x006c
            byte[] r7 = com.tencent.qmsp.sdk.p042c.C3541l.f10547a     // Catch: IOException -> 0x00a1, all -> 0x00b6
            java.lang.String r7 = r5.m12204a(r7)     // Catch: IOException -> 0x00a1, all -> 0x00b6
        L_0x006c:
            com.tencent.qmsp.sdk.f.b r0 = new com.tencent.qmsp.sdk.f.b     // Catch: IOException -> 0x00a1, all -> 0x00b6
            r0.<init>()     // Catch: IOException -> 0x00a1, all -> 0x00b6
            r2 = 0
            int r3 = r8.length     // Catch: IOException -> 0x00a1, all -> 0x00b6
            byte[] r7 = r7.getBytes()     // Catch: IOException -> 0x00a1, all -> 0x00b6
            byte[] r7 = r0.m12129a(r8, r2, r3, r7)     // Catch: IOException -> 0x00a1, all -> 0x00b6
            if (r7 != 0) goto L_0x0086
            r6.close()     // Catch: IOException -> 0x0081
            goto L_0x0085
        L_0x0081:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0085:
            return r1
        L_0x0086:
            r6.close()     // Catch: IOException -> 0x008a
            goto L_0x008e
        L_0x008a:
            r6 = move-exception
            r6.printStackTrace()
        L_0x008e:
            return r7
        L_0x008f:
            r6.close()     // Catch: IOException -> 0x0093
            goto L_0x0097
        L_0x0093:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0097:
            return r1
        L_0x0098:
            r6.close()     // Catch: IOException -> 0x009c
            goto L_0x00a0
        L_0x009c:
            r6 = move-exception
            r6.printStackTrace()
        L_0x00a0:
            return r1
        L_0x00a1:
            r7 = move-exception
            goto L_0x00a8
        L_0x00a3:
            r6 = move-exception
            goto L_0x00b9
        L_0x00a5:
            r6 = move-exception
            r7 = r6
            r6 = r1
        L_0x00a8:
            r7.printStackTrace()     // Catch: all -> 0x00b6
            if (r6 == 0) goto L_0x00b5
            r6.close()     // Catch: IOException -> 0x00b1
            goto L_0x00b5
        L_0x00b1:
            r6 = move-exception
            r6.printStackTrace()
        L_0x00b5:
            return r1
        L_0x00b6:
            r7 = move-exception
            r1 = r6
            r6 = r7
        L_0x00b9:
            if (r1 == 0) goto L_0x00c3
            r1.close()     // Catch: IOException -> 0x00bf
            goto L_0x00c3
        L_0x00bf:
            r7 = move-exception
            r7.printStackTrace()
        L_0x00c3:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p042c.C3541l.m12206a(java.lang.String, java.lang.String, int):byte[]");
    }
}
