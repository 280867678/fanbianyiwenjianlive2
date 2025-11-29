package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* compiled from: LocationRequest.java */
/* renamed from: com.b.ci */
/* loaded from: classes.dex */
public final class C2603ci extends AbstractC2541ap {

    /* renamed from: f */
    Map<String, String> f12831f = null;

    /* renamed from: n */
    private String f12839n = "";

    /* renamed from: g */
    String f12832g = "";

    /* renamed from: h */
    byte[] f12833h = null;

    /* renamed from: i */
    byte[] f12834i = null;

    /* renamed from: j */
    boolean f12835j = false;

    /* renamed from: k */
    String f12836k = null;

    /* renamed from: l */
    Map<String, String> f12837l = null;

    /* renamed from: m */
    boolean f12838m = false;

    public C2603ci(Context context, C2651dn dnVar) {
        super(context, dnVar);
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: a */
    public final Map<String, String> mo11581a() {
        return this.f12831f;
    }

    /* renamed from: a */
    public final void m12171a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12839n = str;
        } else {
            this.f12839n = "";
        }
    }

    @Override // com.p232b.AbstractC2541ap, com.p232b.AbstractC2547as
    /* renamed from: b */
    public final Map<String, String> mo11580b() {
        return this.f12837l;
    }

    /* renamed from: b */
    public final void m12170b(byte[] bArr) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            if (bArr != null) {
                try {
                    byteArrayOutputStream2.write(m12465a(bArr));
                    byteArrayOutputStream2.write(bArr);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        th.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                return;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            }
            this.f12834i = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: c */
    public final String mo11579c() {
        return this.f12832g;
    }

    @Override // com.p232b.AbstractC2541ap
    /* renamed from: e */
    public final boolean mo12169e() {
        return this.f12835j;
    }

    @Override // com.p232b.AbstractC2541ap
    /* renamed from: f */
    public final String mo12168f() {
        return this.f12836k;
    }

    @Override // com.p232b.AbstractC2541ap
    /* renamed from: h */
    public final byte[] mo11841h() {
        return this.f12833h;
    }

    @Override // com.p232b.AbstractC2541ap
    /* renamed from: i */
    public final byte[] mo11840i() {
        return this.f12834i;
    }

    @Override // com.p232b.AbstractC2541ap
    /* renamed from: j */
    protected final boolean mo12167j() {
        return this.f12838m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p232b.AbstractC2547as
    /* renamed from: k */
    public final String mo12166k() {
        return this.f12839n;
    }
}
