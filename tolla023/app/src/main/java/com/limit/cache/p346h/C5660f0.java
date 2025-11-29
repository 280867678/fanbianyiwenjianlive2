package com.limit.cache.p346h;

import com.arialyy.aria.core.download.M3U8Entity;
import com.arialyy.aria.core.processor.ITsMergeHandler;
import com.limit.cache.ApplicationC5437b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p426f.p429c0.C7448d;
import p426f.p429c0.C7464p;
import p426f.p430s.C7512l;
import p426f.p439w.C7563f;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.f0 */
/* loaded from: classes.dex */
public final class C5660f0 implements ITsMergeHandler {
    /* renamed from: a */
    private final byte[] m7675a(String str) {
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        char[] charArray = str.toCharArray();
        C7603l.m1981d(charArray, "(this as java.lang.String).toCharArray()");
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
                bArr[i2] = (byte) (((m7674b(charArray[i], i) << 4) | m7674b(charArray[i3], i3)) & 255);
                i2++;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return bArr;
    }

    /* renamed from: b */
    private final int m7674b(char c, int i) {
        int digit = Character.digit(c, 16);
        if (digit != -1) {
            return digit;
        }
        throw new Exception("Illegal hexadecimal character " + c + " at index " + i);
    }

    @Override // com.arialyy.aria.core.processor.ITsMergeHandler
    public boolean merge(M3U8Entity m3U8Entity, List<String> list) {
        int i;
        byte[] m2001a;
        boolean m2274A;
        byte[] bytes;
        byte[] m2001a2;
        C7603l.m1980e(m3U8Entity, "m3U8Entity");
        C7603l.m1980e(list, "tsPath");
        C1474g.f6864a.m21703b("TsMergeHandler", "合并TS....");
        try {
            String keyPath = m3U8Entity.getKeyPath();
            String iv = m3U8Entity.getIv();
            String filePath = m3U8Entity.getFilePath();
            m2001a = C7563f.m2001a(new File(keyPath));
            C7603l.m1981d(iv, "keyIv");
            m2274A = C7464p.m2274A(iv, "0x", false, 2, null);
            if (m2274A) {
                String substring = iv.substring(2);
                C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
                bytes = m7675a(substring);
            } else {
                bytes = iv.getBytes(C7448d.f29862a);
                C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
            }
            if (bytes.length != 16) {
                bytes = new byte[16];
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(m2001a, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bytes);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(filePath)));
            int i2 = 0;
            i = 0;
            for (Object obj : list) {
                try {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        C7512l.m2091p();
                    }
                    i++;
                    File file = new File((String) obj);
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    m2001a2 = C7563f.m2001a(file);
                    byte[] update = cipher.update(m2001a2);
                    if (update != null) {
                        bufferedOutputStream.write(update);
                    }
                    i2 = i3;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    C1474g.f6864a.m21703b("TsMergeHandler", C7603l.m1974k("合并错误Ts:", Integer.valueOf(i)));
                    C1467b0.m21713e(ApplicationC5437b.f23061h, "合并文件失败！,请重新下载");
                    return false;
                }
            }
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            return true;
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
    }
}
