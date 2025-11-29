package com.bytedance.sdk.openadsdk.h;

import com.bytedance.sdk.openadsdk.h.g.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: RandomAccessFileWrapper.java */
/* loaded from: classes.dex */
class h {

    /* renamed from: a  reason: collision with root package name */
    private final RandomAccessFile f3316a;

    /* compiled from: RandomAccessFileWrapper.java */
    /* loaded from: classes.dex */
    static class a extends Exception {
        a(Throwable th) {
            super(th);
        }

        /* renamed from: ًٌٌٌٍٍٍٍَََُّٕٕٜٕٖٜٟٜٖٛٚ٘ٓ٘ٔٗٔٙٝ٘ٓٞ٘ٓٛٗٛ  reason: not valid java name and contains not printable characters */
        private static String m2251(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 347));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6859));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50016));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍَُِّْْٟٟٖٖٖٜٖٜٟٖٟٚٚٗٚٝ٘ٙ٘ٝٗٙٚٛٛٚٙٓٛ٘٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m2252(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1054143238;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(File file, String str) throws a {
        try {
            this.f3316a = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e2) {
            throw new a(e2);
        }
    }

    /* renamed from: ًًٌٌٌٍٍَََُُِِّّْٜٜٕٖٟٖٙٞٞٙٝٔٛٚٝٝٔٓ٘ٝٞٓٝ  reason: not valid java name and contains not printable characters */
    private static int m2249(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 700076497;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍََََُُُِِِّّّّْْٖٟٜٖٛٝ٘ٚٝٗٗٚٝٗٚٙٚ  reason: not valid java name and contains not printable characters */
    private static String m2250(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20575));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27532));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63777));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) throws a {
        try {
            this.f3316a.seek(j2);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, int i2, int i3) throws a {
        try {
            this.f3316a.write(bArr, i2, i3);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(byte[] bArr) throws a {
        try {
            return this.f3316a.read(bArr);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        d.a(this.f3316a);
    }
}
