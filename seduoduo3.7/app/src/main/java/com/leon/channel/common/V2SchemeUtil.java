package com.leon.channel.common;

import com.leon.channel.common.verify.ApkSignatureSchemeV2Verifier;
import com.leon.channel.common.verify.ZipUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class V2SchemeUtil {
    /* renamed from: a */
    public static Map<Integer, ByteBuffer> m8649a(ByteBuffer byteBuffer) throws ApkSignatureSchemeV2Verifier.SignatureNotFoundException {
        ApkSignatureSchemeV2Verifier.m8646a(byteBuffer);
        ByteBuffer a = ApkSignatureSchemeV2Verifier.m8644a(byteBuffer, 8, byteBuffer.capacity() - 24);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        while (a.hasRemaining()) {
            i++;
            if (a.remaining() >= 8) {
                long j = a.getLong();
                if (j < 4 || j > 2147483647L) {
                    throw new ApkSignatureSchemeV2Verifier.SignatureNotFoundException("APK Signing Block entry #" + i + " size out of range: " + j);
                }
                int i2 = (int) j;
                int position = a.position() + i2;
                if (i2 <= a.remaining()) {
                    int i3 = a.getInt();
                    linkedHashMap.put(Integer.valueOf(i3), ApkSignatureSchemeV2Verifier.m8645a(a, i2 - 4));
                    if (i3 == 1896449818) {
                        System.out.println("find V2 signature block Id : 1896449818");
                    }
                    a.position(position);
                } else {
                    throw new ApkSignatureSchemeV2Verifier.SignatureNotFoundException("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + a.remaining());
                }
            } else {
                throw new ApkSignatureSchemeV2Verifier.SignatureNotFoundException("Insufficient data to read size of APK Signing Block entry #" + i);
            }
        }
        if (!linkedHashMap.isEmpty()) {
            return linkedHashMap;
        }
        throw new ApkSignatureSchemeV2Verifier.SignatureNotFoundException("not have Id-Value Pair in APK Signing Block entry #" + i);
    }

    /* renamed from: a */
    public static ByteBuffer m8650a(File file) throws ApkSignatureSchemeV2Verifier.SignatureNotFoundException, IOException {
        Throwable th;
        RandomAccessFile randomAccessFile;
        if (file == null || !file.exists() || !file.isFile()) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                Pair<ByteBuffer, Long> a = ApkSignatureSchemeV2Verifier.m8648a(randomAccessFile);
                ByteBuffer a2 = a.m8656a();
                long longValue = a.m8654b().longValue();
                if (!ZipUtils.m8640a(randomAccessFile, longValue)) {
                    ByteBuffer a3 = ApkSignatureSchemeV2Verifier.m8647a(randomAccessFile, ApkSignatureSchemeV2Verifier.m8643a(a2, longValue)).m8656a();
                    randomAccessFile.close();
                    return a3;
                }
                throw new ApkSignatureSchemeV2Verifier.SignatureNotFoundException("ZIP64 APK not supported");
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
}
