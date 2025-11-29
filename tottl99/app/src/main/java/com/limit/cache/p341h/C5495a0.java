package com.limit.cache.p341h;

import android.text.TextUtils;
import com.arialyy.aria.core.download.M3U8Entity;
import com.arialyy.aria.core.processor.ITsMergeHandler;
import com.limit.cache.ApplicationC5319b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p426c0.C7079d;
import p423f.p426c0.C7095p;
import p423f.p427s.C7143l;
import p423f.p436w.C7194f;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.a0 */
/* loaded from: classes.dex */
public final class C5495a0 implements ITsMergeHandler {
    /* renamed from: a */
    private final byte[] m24435a(String str) {
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        char[] charArray = str.toCharArray();
        C7234l.m30616d(charArray, "(this as java.lang.String).toCharArray()");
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
                bArr[i2] = (byte) (((m24436b(charArray[i], i) << 4) | m24436b(charArray[i3], i3)) & 255);
                i2++;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return bArr;
    }

    /* renamed from: b */
    private final int m24436b(char c, int i) {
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
        byte[] m30591a;
        byte[] m30591a2;
        boolean m30328z;
        byte[] bytes;
        byte[] m30591a3;
        C7234l.m30617e(m3U8Entity, "m3U8Entity");
        C7234l.m30617e(list, "tsPath");
        C1441g.C1442a c1442a = C1441g.f6854a;
        c1442a.mo6766b("TsMergeHandler", "合并TS....");
        try {
            file = new File(m3U8Entity.getFilePath());
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            keyPath = m3U8Entity.getKeyPath();
            iv = m3U8Entity.getIv();
            c1442a.mo6766b("TsMergeHandler", C7234l.m30623k("keyPath：", keyPath));
            c1442a.mo6766b("TsMergeHandler", C7234l.m30623k("keyIv：", iv));
        } catch (Exception e) {
            e = e;
            file = null;
        }
        try {
            if (!TextUtils.isEmpty(keyPath)) {
                m30591a2 = C7194f.m30591a(new File(keyPath));
                SecretKeySpec secretKeySpec = !(m30591a2.length == 0) ? new SecretKeySpec(m30591a2, "AES") : null;
                if (TextUtils.isEmpty(iv)) {
                    iv = "";
                }
                C7234l.m30616d(iv, "keyIv");
                m30328z = C7095p.m30328z(iv, "0x", false, 2, null);
                if (m30328z) {
                    C7234l.m30616d(iv, "keyIv");
                    String substring = iv.substring(2);
                    C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
                    bytes = m24435a(substring);
                } else {
                    C7234l.m30616d(iv, "keyIv");
                    bytes = iv.getBytes(C7079d.f26255a);
                    C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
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
                        C7143l.m30494o();
                    }
                    int i4 = i2 + 1;
                    File file2 = new File((String) obj);
                    cipher.init(2, secretKeySpec, ivParameterSpec);
                    m30591a3 = C7194f.m30591a(file2);
                    byte[] update = cipher.update(m30591a3);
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
                        C7143l.m30494o();
                    }
                    int i8 = i6 + 1;
                    m30591a = C7194f.m30591a(new File((String) obj2));
                    if (m30591a != null) {
                        bufferedOutputStream.write(m30591a);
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
            C1441g.C1442a c1442a2 = C1441g.f6854a;
            int i9 = file == 1 ? 1 : 0;
            int i10 = file == 1 ? 1 : 0;
            c1442a2.mo6766b("TsMergeHandler", C7234l.m30623k("合并错误Ts:", Integer.valueOf(i9)));
            C1465z.m7463e(ApplicationC5319b.f20658h, "合并文件失败！,请重新下载");
            return false;
        }
    }
}
