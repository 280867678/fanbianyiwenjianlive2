package com.taobao.sophix.p384e;

import com.umeng.analytics.pro.C6879cb;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* renamed from: com.taobao.sophix.e.f */
/* loaded from: classes.dex */
public class C6751f {

    /* renamed from: a */
    private static final char[] f26487a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static String m4740a(File file) {
        FileChannel fileChannel;
        MessageDigest messageDigest;
        FileInputStream fileInputStream;
        if (file == null || !file.exists() || !file.canRead() || file.length() == 0) {
            return "";
        }
        FileChannel fileChannel2 = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
        } catch (Exception e) {
            e = e;
            fileChannel = null;
        } catch (Throwable th) {
            th = th;
            fileChannel = null;
        }
        try {
            fileChannel2 = fileInputStream.getChannel();
            ByteBuffer allocate = ByteBuffer.allocate(102400);
            while (true) {
                int read = fileChannel2.read(allocate);
                if (read == -1) {
                    String m4739a = m4739a(messageDigest.digest());
                    C6747c.m4764a(fileInputStream);
                    C6747c.m4764a(fileChannel2);
                    return m4739a;
                }
                messageDigest.update(allocate.array(), 0, read);
                allocate.position(0);
            }
        } catch (Exception e2) {
            e = e2;
            fileChannel = fileChannel2;
            fileChannel2 = fileInputStream;
            try {
                C6749e.m4745b("Md5Util", "getFileMD5", e, new Object[0]);
                C6747c.m4764a(fileChannel2);
                C6747c.m4764a(fileChannel);
                return "";
            } catch (Throwable th2) {
                th = th2;
                C6747c.m4764a(fileChannel2);
                C6747c.m4764a(fileChannel);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileChannel = fileChannel2;
            fileChannel2 = fileInputStream;
            C6747c.m4764a(fileChannel2);
            C6747c.m4764a(fileChannel);
            throw th;
        }
    }

    /* renamed from: a */
    private static String m4739a(byte[] bArr) {
        char[] cArr = new char[32];
        int i = 0;
        for (int i2 = 0; i2 < 16; i2++) {
            byte b = bArr[i2];
            int i3 = i + 1;
            char[] cArr2 = f26487a;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[b & C6879cb.f27188m];
        }
        return new String(cArr);
    }
}
