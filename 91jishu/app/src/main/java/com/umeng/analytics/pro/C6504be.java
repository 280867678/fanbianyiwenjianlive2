package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6520bo;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.umeng.analytics.pro.be */
/* loaded from: classes.dex */
public class C6504be {

    /* renamed from: a */
    private final ByteArrayOutputStream f26321a;

    /* renamed from: b */
    private final C6542cg f26322b;

    /* renamed from: c */
    private AbstractC6528bu f26323c;

    public C6504be() {
        this(new C6520bo.C6521a());
    }

    public C6504be(AbstractC6530bw abstractC6530bw) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f26321a = byteArrayOutputStream;
        C6542cg c6542cg = new C6542cg(byteArrayOutputStream);
        this.f26322b = c6542cg;
        this.f26323c = abstractC6530bw.mo3717a(c6542cg);
    }

    /* renamed from: a */
    public String m3832a(AbstractC6490av abstractC6490av, String str) {
        try {
            return new String(m3833a(abstractC6490av), str);
        } catch (UnsupportedEncodingException unused) {
            throw new C6501bb("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    /* renamed from: a */
    public byte[] m3833a(AbstractC6490av abstractC6490av) {
        this.f26321a.reset();
        abstractC6490av.write(this.f26323c);
        return this.f26321a.toByteArray();
    }

    /* renamed from: b */
    public String m3831b(AbstractC6490av abstractC6490av) {
        return new String(m3833a(abstractC6490av));
    }
}
