package com.amap.api.p215b.p216a;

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

/* compiled from: HeaderAddStrategy.java */
/* renamed from: com.amap.api.b.a.bz */
/* loaded from: classes.dex */
public class C2307bz extends AbstractC2312cd {

    /* renamed from: a */
    private Context f11203a;

    /* renamed from: b */
    private String f11204b;

    /* renamed from: e */
    private AbstractC2372v f11205e;

    /* renamed from: f */
    private Object[] f11206f;

    public C2307bz(Context context, AbstractC2312cd cdVar, AbstractC2372v vVar, String str, Object... objArr) {
        super(cdVar);
        this.f11203a = context;
        this.f11204b = str;
        this.f11205e = vVar;
        this.f11206f = objArr;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: a */
    protected byte[] mo13339a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        String a = C2369s.m13081a(bArr);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        String b = m13348b(this.f11203a);
        return C2369s.m13085a("{\"pinfo\":\"" + b + "\",\"els\":[" + a + "]}");
    }

    /* renamed from: a */
    private String m13349a(Context context) {
        try {
            return String.format(C2369s.m13075c(this.f11204b), this.f11206f);
        } catch (Throwable th) {
            th.printStackTrace();
            C2226ae.m13664c(th, "ofm", "gpj");
            return "";
        }
    }

    /* renamed from: b */
    private String m13348b(Context context) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return C2369s.m13081a(this.f11205e.m13064b(C2369s.m13085a(m13349a(context))));
    }
}
