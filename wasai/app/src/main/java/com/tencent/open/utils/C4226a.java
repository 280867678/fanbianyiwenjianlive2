package com.tencent.open.utils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Properties;
import java.util.zip.ZipException;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.a */
/* loaded from: classes.dex */
public final class C4226a {

    /* renamed from: a */
    private static final C4246l f18980a = new C4246l(101010256);

    /* renamed from: b */
    private static final C4247m f18981b = new C4247m(38651);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.utils.a$a */
    /* loaded from: classes.dex */
    public static class C4228a {

        /* renamed from: a */
        Properties f18982a;

        /* renamed from: b */
        byte[] f18983b;

        private C4228a() {
            this.f18982a = new Properties();
        }

        /* renamed from: a */
        void m5516a(byte[] bArr) throws IOException {
            if (bArr != null) {
                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                int length = C4226a.f18981b.m5432a().length;
                byte[] bArr2 = new byte[length];
                wrap.get(bArr2);
                if (!C4226a.f18981b.equals(new C4247m(bArr2))) {
                    throw new ProtocolException("unknow protocl [" + Arrays.toString(bArr) + "]");
                } else if (bArr.length - length > 2) {
                    byte[] bArr3 = new byte[2];
                    wrap.get(bArr3);
                    int b = new C4247m(bArr3).m5431b();
                    if ((bArr.length - length) - 2 >= b) {
                        byte[] bArr4 = new byte[b];
                        wrap.get(bArr4);
                        this.f18982a.load(new ByteArrayInputStream(bArr4));
                        int length2 = ((bArr.length - length) - b) - 2;
                        if (length2 > 0) {
                            this.f18983b = new byte[length2];
                            wrap.get(this.f18983b);
                        }
                    }
                }
            }
        }

        public String toString() {
            return "ApkExternalInfo [p=" + this.f18982a + ", otherData=" + Arrays.toString(this.f18983b) + "]";
        }
    }

    /* renamed from: a */
    public static String m5518a(File file, String str) throws IOException {
        Throwable th;
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                byte[] a = m5517a(randomAccessFile);
                if (a == null) {
                    randomAccessFile.close();
                    return null;
                }
                C4228a aVar = new C4228a();
                aVar.m5516a(a);
                String property = aVar.f18982a.getProperty(str);
                randomAccessFile.close();
                return property;
            } catch (Throwable th2) {
                th = th2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* renamed from: a */
    public static String m5519a(File file) throws IOException {
        return m5518a(file, "channelNo");
    }

    /* renamed from: a */
    private static byte[] m5517a(RandomAccessFile randomAccessFile) throws IOException {
        boolean z;
        long length = randomAccessFile.length() - 22;
        randomAccessFile.seek(length);
        byte[] a = f18980a.m5434a();
        int read = randomAccessFile.read();
        while (true) {
            z = true;
            if (read != -1) {
                if (read == a[0] && randomAccessFile.read() == a[1] && randomAccessFile.read() == a[2] && randomAccessFile.read() == a[3]) {
                    break;
                }
                length--;
                randomAccessFile.seek(length);
                read = randomAccessFile.read();
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            randomAccessFile.seek(length + 16 + 4);
            byte[] bArr = new byte[2];
            randomAccessFile.readFully(bArr);
            int b = new C4247m(bArr).m5431b();
            if (b == 0) {
                return null;
            }
            byte[] bArr2 = new byte[b];
            randomAccessFile.read(bArr2);
            return bArr2;
        }
        throw new ZipException("archive is not a ZIP archive");
    }
}
