package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.C16026ae;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.umeng.commonsdk.proguard.ba */
/* loaded from: classes3.dex */
public class C16057ba {

    /* renamed from: a */
    private final ByteArrayOutputStream f49917a;

    /* renamed from: b */
    private final C16081t f49918b;

    /* renamed from: c */
    private AbstractC16062g f49919c;

    public C16057ba() {
        this(new C16026ae.C16027a());
    }

    public C16057ba(AbstractC16039am amVar) {
        this.f49917a = new ByteArrayOutputStream();
        this.f49918b = new C16081t(this.f49917a);
        this.f49919c = amVar.mo24389a(this.f49918b);
    }

    /* renamed from: a */
    public byte[] m24342a(AbstractC16073l lVar) throws C16079r {
        this.f49917a.reset();
        lVar.write(this.f49919c);
        return this.f49917a.toByteArray();
    }

    /* renamed from: a */
    public String m24341a(AbstractC16073l lVar, String str) throws C16079r {
        try {
            return new String(m24342a(lVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new C16079r("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    /* renamed from: b */
    public String m24340b(AbstractC16073l lVar) throws C16079r {
        return new String(m24342a(lVar));
    }
}
