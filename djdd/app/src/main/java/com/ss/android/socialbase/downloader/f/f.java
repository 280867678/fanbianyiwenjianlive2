package com.ss.android.socialbase.downloader.f;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.d.a;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: RandomAccessOutputStream.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private BufferedOutputStream f5975a;

    /* renamed from: b  reason: collision with root package name */
    private FileDescriptor f5976b;

    /* renamed from: c  reason: collision with root package name */
    private RandomAccessFile f5977c;

    public f(File file) throws a {
        try {
            this.f5977c = new RandomAccessFile(file, m5076("觌ᵶ").intern());
            this.f5976b = this.f5977c.getFD();
            this.f5975a = new BufferedOutputStream(new FileOutputStream(this.f5977c.getFD()));
        } catch (IOException e2) {
            throw new a(1039, e2);
        }
    }

    /* renamed from: ٌٍَََََُُُِِّّْْْْٜٜٕٖٕٓ٘ٞٚٛٓٙٛٙٓٓٗٚ٘ٝٛٔ  reason: not valid java name and contains not printable characters */
    private static String m5076(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35262));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7425));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20201));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍََِِّْٕٖٜٖٖٖٕٓ٘ٓٞٝٛٔٗٙ٘ٓٛٓٗٝٚٚ  reason: not valid java name and contains not printable characters */
    private static int m5077(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 47758893;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(byte[] bArr, int i2, int i3) throws IOException {
        this.f5975a.write(bArr, i2, i3);
    }

    public void b() throws IOException {
        RandomAccessFile randomAccessFile = this.f5977c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.f5975a.close();
    }

    public void a() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.f5975a;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        FileDescriptor fileDescriptor = this.f5976b;
        if (fileDescriptor != null) {
            fileDescriptor.sync();
        }
    }

    public void b(long j2) throws IOException {
        this.f5977c.setLength(j2);
    }

    public void a(long j2) throws IOException {
        this.f5977c.seek(j2);
    }
}
