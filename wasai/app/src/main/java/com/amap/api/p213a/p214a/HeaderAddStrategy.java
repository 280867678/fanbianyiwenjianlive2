package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.jq */
/* loaded from: classes.dex */
public class HeaderAddStrategy extends UpdateDataStrategy {

    /* renamed from: a */
    private Context f10368a;

    /* renamed from: b */
    private String f10369b;

    /* renamed from: e */
    private EncryptProcessor f10370e;

    /* renamed from: f */
    private Object[] f10371f;

    public HeaderAddStrategy(Context context, UpdateDataStrategy juVar, EncryptProcessor gqVar, String str, Object... objArr) {
        super(juVar);
        this.f10368a = context;
        this.f10369b = str;
        this.f10370e = gqVar;
        this.f10371f = objArr;
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: a */
    protected byte[] mo14329a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        String a = C2109gm.m14878a(bArr);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        String b = m14334b(this.f10368a);
        return C2109gm.m14882a("{\"pinfo\":\"" + b + "\",\"els\":[" + a + "]}");
    }

    /* renamed from: a */
    private String m14335a(Context context) {
        try {
            return String.format(C2109gm.m14871c(this.f10369b), this.f10371f);
        } catch (Throwable th) {
            th.printStackTrace();
            SDKLogHandler.m14807c(th, "ofm", "gpj");
            return "";
        }
    }

    /* renamed from: b */
    private String m14334b(Context context) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return C2109gm.m14878a(this.f10370e.m14855b(C2109gm.m14882a(m14335a(context))));
    }
}
