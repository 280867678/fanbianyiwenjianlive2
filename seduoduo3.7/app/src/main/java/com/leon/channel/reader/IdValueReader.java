package com.leon.channel.reader;

import com.leon.channel.common.V2SchemeUtil;
import com.leon.channel.common.verify.ApkSignatureSchemeV2Verifier;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes2.dex */
public class IdValueReader {
    /* renamed from: a */
    public static ByteBuffer m8626a(File file, int i) {
        if (file != null && file.exists() && file.isFile()) {
            Map<Integer, ByteBuffer> a = m8627a(file);
            PrintStream printStream = System.out;
            printStream.println("getByteBufferValueById , destApk " + file.getAbsolutePath() + " IdValueMap = " + a);
            if (a != null) {
                return a.get(Integer.valueOf(i));
            }
        }
        return null;
    }

    /* renamed from: b */
    public static byte[] m8625b(File file, int i) {
        if (file != null && file.exists() && file.isFile()) {
            ByteBuffer a = m8626a(file, i);
            PrintStream printStream = System.out;
            printStream.println("getByteValueById , id = " + i + " , value = " + a);
            if (a != null) {
                return Arrays.copyOfRange(a.array(), a.arrayOffset() + a.position(), a.arrayOffset() + a.limit());
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m8624c(File file, int i) {
        byte[] b;
        if (file != null && file.exists() && file.isFile() && (b = m8625b(file, i)) != null) {
            try {
                if (b.length > 0) {
                    return new String(b, "UTF-8");
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Map<Integer, ByteBuffer> m8627a(File file) {
        if (file != null && file.exists() && file.isFile()) {
            try {
                return V2SchemeUtil.m8649a(V2SchemeUtil.m8650a(file));
            } catch (ApkSignatureSchemeV2Verifier.SignatureNotFoundException unused) {
                PrintStream printStream = System.out;
                printStream.println("APK : " + file.getAbsolutePath() + " not have apk signature block");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
