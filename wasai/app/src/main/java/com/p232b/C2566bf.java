package com.p232b;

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
/* renamed from: com.b.bf */
/* loaded from: classes.dex */
public final class C2566bf extends AbstractC2570bj {

    /* renamed from: a */
    private Context f12555a;

    /* renamed from: b */
    private String f12556b;

    /* renamed from: e */
    private AbstractC2558b f12557e;

    /* renamed from: f */
    private Object[] f12558f;

    public C2566bf(Context context, AbstractC2570bj bjVar, AbstractC2558b bVar, String str, Object... objArr) {
        super(bjVar);
        this.f12555a = context;
        this.f12556b = str;
        this.f12557e = bVar;
        this.f12558f = objArr;
    }

    /* renamed from: b */
    private String m12410b() {
        try {
            return String.format(C2653do.m11714c(this.f12556b), this.f12558f);
        } catch (Throwable th) {
            th.printStackTrace();
            C2664k.m11672b(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: a */
    protected final byte[] mo12406a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        String a = C2653do.m11720a(bArr);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        Context context = this.f12555a;
        String a2 = C2653do.m11720a(this.f12557e.m12425a(C2653do.m11724a(m12410b())));
        return C2653do.m11724a("{\"pinfo\":\"" + a2 + "\",\"els\":[" + a + "]}");
    }
}
