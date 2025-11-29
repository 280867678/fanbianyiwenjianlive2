package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6862bo;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.umeng.analytics.pro.be */
/* loaded from: classes2.dex */
public class C6846be {

    /* renamed from: a */
    private final ByteArrayOutputStream f27079a;

    /* renamed from: b */
    private final C6884cg f27080b;

    /* renamed from: c */
    private AbstractC6870bu f27081c;

    public C6846be() {
        this(new C6862bo.C6863a());
    }

    public C6846be(AbstractC6872bw abstractC6872bw) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f27079a = byteArrayOutputStream;
        C6884cg c6884cg = new C6884cg(byteArrayOutputStream);
        this.f27080b = c6884cg;
        this.f27081c = abstractC6872bw.mo3846a(c6884cg);
    }

    /* renamed from: a */
    public String m3961a(AbstractC6832av abstractC6832av, String str) {
        try {
            return new String(m3962a(abstractC6832av), str);
        } catch (UnsupportedEncodingException unused) {
            throw new C6843bb("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    /* renamed from: a */
    public byte[] m3962a(AbstractC6832av abstractC6832av) {
        this.f27079a.reset();
        abstractC6832av.write(this.f27081c);
        return this.f27079a.toByteArray();
    }

    /* renamed from: b */
    public String m3960b(AbstractC6832av abstractC6832av) {
        return new String(m3962a(abstractC6832av));
    }
}
