package com.limit.cache.p340h;

import android.text.TextUtils;
import com.arialyy.aria.core.download.M3U8Entity;
import com.arialyy.aria.core.processor.ITsMergeHandler;
import com.limit.cache.ApplicationC5344b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p424c0.C7106d;
import p421f.p424c0.C7122p;
import p421f.p425s.C7170l;
import p421f.p434w.C7221f;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.a0 */
/* loaded from: classes.dex */
public final class C5521a0 implements ITsMergeHandler {
    /* renamed from: a */
    private final byte[] m7003a(String str) {
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        char[] charArray = str.toCharArray();
        C7261l.m1864d(charArray, "(this as java.lang.String).toCharArray()");
        int length = charArray.length;
        if ((length & 1) != 0) {
            try {
                throw new Exception("Odd number of characters.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        byte[] bArr = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            try {
                int i3 = i + 1;
                i = i3 + 1;
                bArr[i2] = (byte) (((m7002b(charArray[i], i) << 4) | m7002b(charArray[i3], i3)) & 255);
                i2++;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return bArr;
    }

    /* renamed from: b */
    private final int m7002b(char c, int i) {
        int digit = Character.digit(c, 16);
        if (digit != -1) {
            return digit;
        }
        throw new Exception("Illegal hexadecimal character " + c + " at index " + i);
    }

    @Override // com.arialyy.aria.core.processor.ITsMergeHandler
    public boolean merge(M3U8Entity m3U8Entity, List<String> list) {
        File file;
        BufferedOutputStream bufferedOutputStream;
        String keyPath;
        String iv;
        byte[] m1884a;
        byte[] m1884a2;
        boolean m2132z;
        byte[] bytes;
        byte[] m1884a3;
        C7261l.m1863e(m3U8Entity, "m3U8Entity");
        C7261l.m1863e(list, "tsPath");
        C1459g.C1460a c1460a = C1459g.f6860a;
        c1460a.m20682b("TsMergeHandler", "合并TS....");
        try {
            file = new File(m3U8Entity.getFilePath());
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            keyPath = m3U8Entity.getKeyPath();
            iv = m3U8Entity.getIv();
            c1460a.m20682b("TsMergeHandler", C7261l.m1857k("keyPath：", keyPath));
            c1460a.m20682b("TsMergeHandler", C7261l.m1857k("keyIv：", iv));
        } catch (Exception e) {
            e = e;
            file = null;
        }
        try {
            if (!TextUtils.isEmpty(keyPath)) {
                m1884a2 = C7221f.m1884a(new File(keyPath));
                SecretKeySpec secretKeySpec = !(m1884a2.length == 0) ? new SecretKeySpec(m1884a2, "AES") : null;
                if (TextUtils.isEmpty(iv)) {
                    iv = "";
                }
                C7261l.m1864d(iv, "keyIv");
                m2132z = C7122p.m2132z(iv, "0x", false, 2, null);
                if (m2132z) {
                    C7261l.m1864d(iv, "keyIv");
                    String substring = iv.substring(2);
                    C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
                    bytes = m7003a(substring);
                } else {
                    C7261l.m1864d(iv, "keyIv");
                    bytes = iv.getBytes(C7106d.f29104a);
                    C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
                }
                if (bytes.length != 16) {
                    bytes = new byte[16];
                }
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bytes);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                int i = 0;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        C7170l.m1972o();
                    }
                    int i4 = i2 + 1;
                    File file2 = new File((String) obj);
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    m1884a3 = C7221f.m1884a(file2);
                    byte[] update = cipher.update(m1884a3);
                    if (update != null) {
                        bufferedOutputStream.write(update);
                    }
                    i = i3;
                    i2 = i4;
                }
                bufferedOutputStream.flush();
                file = i2;
            } else {
                int i5 = 0;
                int i6 = 0;
                for (Object obj2 : list) {
                    int i7 = i5 + 1;
                    if (i5 < 0) {
                        C7170l.m1972o();
                    }
                    int i8 = i6 + 1;
                    m1884a = C7221f.m1884a(new File((String) obj2));
                    if (m1884a != null) {
                        bufferedOutputStream.write(m1884a);
                    }
                    i5 = i7;
                    i6 = i8;
                }
                bufferedOutputStream.flush();
                file = i6;
            }
            bufferedOutputStream.close();
            return true;
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            C1459g.C1460a c1460a2 = C1459g.f6860a;
            int i9 = file == 1 ? 1 : 0;
            int i10 = file == 1 ? 1 : 0;
            c1460a2.m20682b("TsMergeHandler", C7261l.m1857k("合并错误Ts:", Integer.valueOf(i9)));
            C1483z.m20581e(ApplicationC5344b.f22811h, "合并文件失败！,请重新下载");
            return false;
        }
    }
}
