package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6493bo;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.umeng.analytics.pro.be */
/* loaded from: classes.dex */
public class C6477be {

    /* renamed from: a */
    private final ByteArrayOutputStream f24160a;

    /* renamed from: b */
    private final C6515cg f24161b;

    /* renamed from: c */
    private AbstractC6501bu f24162c;

    public C6477be() {
        this(new C6493bo.C6494a());
    }

    public C6477be(AbstractC6503bw abstractC6503bw) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f24160a = byteArrayOutputStream;
        C6515cg c6515cg = new C6515cg(byteArrayOutputStream);
        this.f24161b = c6515cg;
        this.f24162c = abstractC6503bw.mo23723a(c6515cg);
    }

    /* renamed from: a */
    public String mo23647a(AbstractC6463av abstractC6463av, String str) {
        try {
            return new String(mo23648a(abstractC6463av), str);
        } catch (UnsupportedEncodingException unused) {
            throw new C6474bb("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    /* renamed from: a */
    public byte[] mo23648a(AbstractC6463av abstractC6463av) {
        this.f24160a.reset();
        abstractC6463av.write(this.f24162c);
        return this.f24160a.toByteArray();
    }

    /* renamed from: b */
    public String mo23649b(AbstractC6463av abstractC6463av) {
        return new String(mo23648a(abstractC6463av));
    }
}
