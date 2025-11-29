package com.leon.channel.common;

import java.io.DataInput;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public class V1SchemeUtil {

    /* loaded from: classes2.dex */
    public static class ChannelExistException extends Exception {
    }

    /* renamed from: a */
    public static String m8652a(File file) throws Exception {
        Throwable th;
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                byte[] bArr = new byte[ChannelConstants.f32519a.length];
                long length2 = length - ChannelConstants.f32519a.length;
                randomAccessFile.seek(length2);
                randomAccessFile.readFully(bArr);
                if (m8651a(bArr)) {
                    long j = length2 - 2;
                    randomAccessFile.seek(j);
                    int a = m8653a(randomAccessFile);
                    if (a > 0) {
                        randomAccessFile.seek(j - a);
                        byte[] bArr2 = new byte[a];
                        randomAccessFile.readFully(bArr2);
                        String str = new String(bArr2, "UTF-8");
                        randomAccessFile.close();
                        return str;
                    }
                    throw new Exception("zip channel info not found");
                }
                throw new Exception("zip v1 magic not found");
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
    public static short m8653a(DataInput dataInput) throws IOException {
        byte[] bArr = new byte[2];
        dataInput.readFully(bArr);
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getShort(0);
    }

    /* renamed from: a */
    public static boolean m8651a(byte[] bArr) {
        if (bArr.length != ChannelConstants.f32519a.length) {
            return false;
        }
        int i = 0;
        while (true) {
            byte[] bArr2 = ChannelConstants.f32519a;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }
}
