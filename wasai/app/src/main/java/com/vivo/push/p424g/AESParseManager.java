package com.vivo.push.p424g;

import android.content.Context;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.vivo.push.g.f */
/* loaded from: classes2.dex */
public class AESParseManager {

    /* renamed from: c */
    private static volatile AESParseManager f19223c;

    /* renamed from: a */
    private byte[] f19224a;

    /* renamed from: b */
    private byte[] f19225b;

    private AESParseManager(Context context) {
        SharePreferenceManager.m5224b().m5225a(ContextDelegate.m5205a(context));
        SharePreferenceManager b = SharePreferenceManager.m5224b();
        this.f19224a = b.m5223c();
        this.f19225b = b.m5221d();
    }

    /* renamed from: a */
    public static AESParseManager m5188a(Context context) {
        if (f19223c == null) {
            synchronized (AESParseManager.class) {
                if (f19223c == null) {
                    f19223c = new AESParseManager(context.getApplicationContext());
                }
            }
        }
        return f19223c;
    }

    /* renamed from: a */
    public final String m5187a(String str) throws Exception {
        String a = CryptographicTool.m5168a(m5189a());
        String a2 = CryptographicTool.m5168a(m5186b());
        byte[] bytes = str.getBytes("utf-8");
        SecretKeySpec secretKeySpec = new SecretKeySpec(a2.getBytes("utf-8"), "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(1, secretKeySpec, new IvParameterSpec(a.getBytes("utf-8")));
        return Base64.encodeToString(instance.doFinal(bytes), 2);
    }

    /* renamed from: b */
    public final String m5185b(String str) throws Exception {
        return new String(CryptographicTool.m5169a(CryptographicTool.m5168a(m5189a()), CryptographicTool.m5168a(m5186b()), Base64.decode(str, 2)), "utf-8");
    }

    /* renamed from: a */
    private byte[] m5189a() {
        byte[] bArr = this.f19224a;
        return (bArr == null || bArr.length <= 0) ? SharePreferenceManager.m5224b().m5223c() : bArr;
    }

    /* renamed from: b */
    private byte[] m5186b() {
        byte[] bArr = this.f19225b;
        return (bArr == null || bArr.length <= 0) ? SharePreferenceManager.m5224b().m5221d() : bArr;
    }
}
