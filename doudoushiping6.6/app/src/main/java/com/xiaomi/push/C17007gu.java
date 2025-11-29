package com.xiaomi.push;

import com.xiaomi.push.C17067ix;
import java.io.ByteArrayOutputStream;

/* renamed from: com.xiaomi.push.gu */
/* loaded from: classes3.dex */
public class C17007gu {

    /* renamed from: a */
    private final ByteArrayOutputStream f53523a;

    /* renamed from: b */
    private final C17020hd f53524b;

    /* renamed from: c */
    private AbstractC17015gz f53525c;

    public C17007gu() {
        this(new C17067ix.C17068a());
    }

    public C17007gu(AbstractC17075jd jdVar) {
        this.f53523a = new ByteArrayOutputStream();
        this.f53524b = new C17020hd(this.f53523a);
        this.f53525c = jdVar.mo19629a(this.f53524b);
    }

    /* renamed from: a */
    public byte[] m20319a(AbstractC17060iq iqVar) {
        this.f53523a.reset();
        iqVar.mo19719b(this.f53525c);
        return this.f53523a.toByteArray();
    }
}
